import 'dart:async';
import 'dart:typed_data';

import 'package:disptest/dialog.dart';
import 'package:flutter/cupertino.dart';
import 'package:flutter/material.dart';
import 'package:flutter/services.dart';
import 'package:usb_serial/transaction.dart';
import 'package:usb_serial/usb_serial.dart';

void main() => runApp(MyApp());

class MyApp extends StatefulWidget {
  @override
  _MyAppState createState() => _MyAppState();
}

class _MyAppState extends State<MyApp> {
  UsbPort? _port;
  String _status = "Idle";
  List<Widget> _ports = [];
  List<Widget> _serialData = [];

  String _feedback = "";
  String _buffer = "";

  StreamSubscription<String>? _subscription;
  Transaction<String>? _transaction;
  UsbDevice? _device;

  TextEditingController _amCon=TextEditingController();

  TextEditingController _textController = TextEditingController();


  String getErrorFromCode(String code) {
    switch (code) {
      case "30":
        return "Good";
      case "31":
        return "Normal stop";
      case "32":
        return "Pickup error";
      case "33":
        return "JAM at CHK 1,2 Sensor";
      case "34":
        return "Overflow bill";
      case "35":
        return "JAM at EXIT Sensor or EJT Sensor";
      case "36":
        return "JAM at DIV Sensor";
      case "37":
        return "Undefined command";
      case "38":
        return "Upper Bill- End";
      case "3A":
        return "Counting Error (between CHK3,4 Sensor and DIV Sensor)";
      case "3B":
        return "Note request error";
      case "3C":
        return "Counting Error (between DIV Sensor and EJT Sensor)";
      case "3D":
        return "Counting Error (between EJT Sensor and EXIT Sensor)";
      case "3F":
        return "Reject Tray is not recognized";
      case "40":
        return "Lower Bill- End";
      case "41":
        return "Motor Stop";
      case "42":
        return "JAM at Div Sensor";
      case "43":
        return "Timeout (From DIV Sensor to EJT Sensor)";
      case "44":
        return "Over Reject";
      case "45":
        return "Upper cassette is not recognized";
      case "46":
        return "Lower cassette is not recognized";
      case "47":
        return "Dispensing timeout";
      case "48":
        return "JAM at EJT Sensor";
      case "49":
        return "Diverter solenoid or SOL Sensor error";
      case "4A":
        return "SOL Sensor error";
      case "4C":
        return "JAM at CHK3,4 Sensor";
      case "4E":
        return "Purge error (Jam at Div Sensor)";
      default:
        return "Unknown code";
    }
  }


  Future<bool> _connectTo(device) async {
    _serialData.clear();

    if (_subscription != null) {
      _subscription!.cancel();
      _subscription = null;
    }

    if (_transaction != null) {
      _transaction!.dispose();
      _transaction = null;
    }

    if (_port != null) {
      _port!.close();
      _port = null;
    }

    if (device == null) {
      _device = null;
      setState(() {
        _status = "Disconnected";
      });
      return true;
    }

    _port = await device.create();
    if (await (_port!.open()) != true) {
      setState(() {
        _status = "Failed to open port";
      });
      return false;
    }
    _device = device;

    String _hexResp="";

    await _port!.setDTR(true);
    await _port!.setRTS(true);
    await _port!.setPortParameters(9600, UsbPort.DATABITS_8, UsbPort.STOPBITS_1, UsbPort.PARITY_NONE);

    _transaction = Transaction.stringTerminated(_port!.inputStream as Stream<Uint8List>, Uint8List.fromList([13, 10]));

    _port!.inputStream!.listen((Uint8List data) {
      print("START LISTENING");
      _buffer += String.fromCharCodes(data);
      print("${_buffer}");
      print("OUTHEX::${bytesToHex(data)}");
      _hexResp=_hexResp+""+bytesToHex(data);
      print("LEN::${_hexResp.length}");

      if(_hexResp.length==170) {
        print("HHEX::$_hexResp");
        print("LEN::${_hexResp.length}");
        print("H0:${_hexResp.substring(0,2)}");
        print("H1:${_hexResp.substring(2,44)}");
        print("H2:${_hexResp.substring(44,86)}");
        print("H3:${_hexResp.substring(86,128)}");
        print("H4:${_hexResp.substring(128,170)}");
        print("CODE:${_hexResp.substring(26,28)}");
        String code=_hexResp.substring(26,28);

        print(getErrorFromCode(code));
        _hexResp="";
        if(code!=31){
          dialog(msg: getErrorFromCode(code), isError: true, context: context);
        }


        // dialog(getErrorFromCode(code))
      }

      int index;
      while ((index = _buffer.indexOf('#')) != -1) {
        String message = _buffer.substring(0, index).trim();
        _buffer = _buffer.substring(index + 1);
        _feedback += message + "#";
        _feedback="";
      }

    });

      _subscription = _transaction!.stream.listen((String line) {
      print("START LISTENING");
      setState(() {
        _serialData.add(Text(line));
        print("OP::$line");
        if (_serialData.length > 20) {
          _serialData.removeAt(0);
        }
      });
    });

    setState(() {
      _status = "Connected";
    });
    return true;
  }

  var platform = MethodChannel('myChannel');

  Future<void> callNativeMethod() async {
    try {
      await platform.invokeMethod('nativeMethod');
    } on PlatformException catch (e) {
      print("Error: ${e.message}");
    }
  }

  void _getPorts() async {
    _ports = [];
    List<UsbDevice> devices = await UsbSerial.listDevices();
    if (!devices.contains(_device)) {
      _connectTo(null);
    }
    print(devices);

    devices.forEach((device) {
      _ports.add(ListTile(
          leading: Icon(Icons.usb),
          title: Text(device.productName??"Unknown"),
          subtitle: Text(device.manufacturerName!),
          trailing: ElevatedButton(
            child: Text(_device == device ? "Disconnect" : "Connect"),
            onPressed: () {
              _connectTo(_device == device ? null : device).then((res) {
                _getPorts();
              });
            },
          )));
    });

    setState(() {
      print(_ports);
    });
  }

  @override
  void initState() {
    super.initState();

    UsbSerial.usbEventStream!.listen((UsbEvent event) {
      _getPorts();
    });

    _getPorts();
  }

  @override
  void dispose() {
    super.dispose();
    _connectTo(null);
  }

  @override
  Widget build(BuildContext context) {

    String err="";
    return MaterialApp(
        home: Scaffold(
          appBar: AppBar(
            title: const Text('USB Serial Plugin example app'),
          ),
          body: Center(
              child: Column(children: <Widget>[
                Text(_ports.length > 0 ? "Available Serial Ports" : "No serial devices available", style: Theme.of(context).textTheme.titleLarge),
                ..._ports,
                Text('Status: $_status\n'),
                Text('info: ${_port.toString()}\n'),
                // ListTile(
                //   title: TextField(
                //     controller: _textController,
                //     decoration: InputDecoration(
                //       border: OutlineInputBorder(),
                //       labelText: 'Text To Send',
                //     ),
                //   ),
                //   trailing: ElevatedButton(
                //     child: Text("Send"),
                //     onPressed: _port == null
                //         ? null
                //         : () async {
                //       if (_port == null) {
                //         return;
                //       }
                //       String data = _textController.text + "\r\n";
                //       await _port!.write(Uint8List.fromList(data.codeUnits));
                //       _textController.text = "";
                //     },
                //   ),
                // ),

                TextField(
                  keyboardType: TextInputType.number,
                  controller: _amCon,
                ),


                ElevatedButton(onPressed: () async {

                  String mode = "your_mode"; // Replace 'your_mode' with your desired value
                  String damt = _amCon.text; // Replace 'your_damt' with your desired value

                  print('Dispensing $mode');

                  try {
                    // Delay execution for 2 seconds (equivalent to Thread.sleep(2000) in Java)
                    Future.delayed(Duration(seconds: 2), () async {
                      int amt1 = int.parse(damt);
                      int _low_amtx=0;
                      int _up_amtx=0;
                      if((amt1%500)>0){
                        print("HERE");
                        _low_amtx=amt1%500;
                        _up_amtx=amt1-_low_amtx;
                      }
                      else{
                        print("THERE");
                       _up_amtx=amt1-500;
                       _low_amtx=500;

                      }

                      print("UPAMT::$_up_amtx");
                      print("LOWAMT::$_low_amtx");

                      int upp_denomination = 500;
                      int low_denomination = 100;

                      int num2 = _up_amtx ~/ upp_denomination;
                      int upcount1 = num2 ~/ 10;
                      int upcount2 = num2 % 10;

                      // int num3 = _low_amtx % upp_denomination ~/ low_denomination;
                      int num3 = _low_amtx  ~/ low_denomination;

                      print('NUM2: $num2');
                      print('NUM3: $num3');

                      int lowcount1 = num3 ~/ 10;
                      int lowcount2 = num3 % 10;

                      int checksum = 48 + upcount1 ^ 48 + upcount2 ^ 48 + lowcount1 ^ 48 + lowcount2 ^ 3;

                      print('UC1: $upcount1');
                      print('UC2: $upcount2');
                      print('LC1: $lowcount1');
                      print('LC2: $lowcount2');

                      List<int> inp = [
                        4,
                        80,
                        2,
                        86,
                        48 + upcount1,
                        48 + upcount2,
                        48 + lowcount1,
                        48 + lowcount2,
                        3,
                        checksum
                      ];
                      print("INPUT::${inp}");
                      print("INHEX::${bytesToHex(inp)}");
                      await _port!.write(Uint8List.fromList(inp));
                      print(Uint8List.fromList(inp));
                      // Perform actions with the 'inp' byte array
                      // ...
                    });
                  } catch (e) {
                    print('Error: $e');
                  }



                }, child: Text("Dispense")),
                ElevatedButton(onPressed: () async {

                  try {
                    List<int> inp = [48]; // Data to send
                    await Future.delayed(Duration(milliseconds: 50));
                    print('Sending data: $inp');
                    await _port!.write(Uint8List.fromList(inp));
                    await Future.delayed(Duration(milliseconds: 50));
                    print('Sending data: $inp');
                    await _port!.write(Uint8List.fromList(inp));
                    inp = [2]; // Change the data to send
                    await Future.delayed(Duration(milliseconds: 50));
                    print('Sending data: $inp');
                    await _port!.write(Uint8List.fromList(inp));
                  } catch (e) {
                    print('Error: $e');
                    setState(() {
                      err=e.toString();
                    });
                  }


                }, child: Text("Accept")),

                ElevatedButton(onPressed: (){

                  callNativeMethod();

                }, child: Text("Test")),
                Text("Result Data", style: Theme.of(context).textTheme.titleLarge),
               ..._serialData,
                Text("EX::$err", style: Theme.of(context).textTheme.titleLarge),

                ..._serialData,

              ])),
        ));
  }

  String bytesToHex(List<int> bytes) {
    return bytes.map((byte) {
      // Convert each byte to a two-character hexadecimal string.
      return byte.toRadixString(16).padLeft(2, '0');
    }).join('');
  }

  int countDigit(int n) {
    int count = 0;
    while (n != 0) {
      n = (n ~/ 10).toInt(); // Using integer division in Dart
      count++;
    }
    return count;
  }

  int calcChecksum(List<int> data) {
    int num1 = 0;
    for (int num2 in data) {
      num1 += num2;
    }
    return num1 & 0xFF; // To ensure the result stays within the byte range (0-255)
  }


}