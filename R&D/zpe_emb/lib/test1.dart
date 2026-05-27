import 'dart:typed_data';

import 'package:flutter/material.dart';
import 'package:usb_serial/usb_serial.dart';


void main() => runApp(MyApp());

class MyApp extends StatefulWidget {
  @override
  _MyAppState createState() => _MyAppState();
}

class _MyAppState extends State<MyApp> {

  String feedback="";
  UsbDevice? _device;
  UsbPort? _port;
  TextEditingController _controller = TextEditingController();
  String _status = "Disconnected";
  String _feedback = "";
  String _buffer = ""; // Buffer for incoming data


  @override
  void initState() {
    super.initState();
    UsbSerial.usbEventStream!.listen((UsbEvent event) {
      _getPorts();
    });
  }

  Future<void> _getPorts() async {
    List<UsbDevice> devices = await UsbSerial.listDevices();

    if (devices.isNotEmpty) {
      _device = devices[0];
      _connectTo(_device!);
    } else {
      setState(() {
        _status = "No device found";
      });
    }
  }

  Future<void> _connectTo(UsbDevice device) async {
    _port = await device.create();
    if (!(await _port!.open())) {
      setState(() {
        _status = "Failed to open port";
      });
      return;
    }

    await _port!.setDTR(true);
    await _port!.setRTS(true);
    await _port!.setPortParameters(
        9600, UsbPort.DATABITS_8, UsbPort.STOPBITS_1, UsbPort.PARITY_NONE);

    _port!.inputStream!.listen((Uint8List data) {

      _buffer += String.fromCharCodes(data);
      int index;
      while ((index = _buffer.indexOf('#')) != -1) {
        String message = _buffer.substring(0, index).trim();
        _buffer = _buffer.substring(index + 1);
        setState(() {
          _feedback += message + "#";
        });
      }
    });


    setState(() {
      _status = "Connected to ${device.productName}";
    });
  }

  Future<void> _sendData(String data) async {
    if (_port == null) {
      setState(() {
        _status = "Port not connected";
      });
      return;
    }
    await _port!.write(Uint8List.fromList(data.codeUnits));
    setState(() {
      _status = "Data sent";
    });
  }

  @override
  void dispose() {
    _port?.close();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      home: Scaffold(
        appBar: AppBar(
          title: Text('USB Serial Communication'),
        ),
        body: Padding(
          padding: EdgeInsets.all(16.0),
          child: Column(
            children: [
              TextField(
                controller: _controller,
                decoration: InputDecoration(labelText: 'Enter data to send'),
              ),
              SizedBox(height: 10),
              ElevatedButton(
                onPressed: () {
                  _sendData(_controller.text);
                },
                child: Text('Send Data'),
              ),
              SizedBox(height: 10),
              Text('Status: $_status'),
              SizedBox(height: 10),
              Text('Feedback: $_feedback'),
            ],
          ),
        ),
      ),
    );
  }
}
