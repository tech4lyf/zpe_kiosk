import 'dart:async';
import 'dart:typed_data';

import 'package:fluttertoast/fluttertoast.dart';
import 'package:usb_serial/transaction.dart';
import 'package:usb_serial/usb_serial.dart';

class EmbeddedHelper{

  final Function(String) callback;

  UsbPort? _port;
  String _status = "Idle";
  StreamSubscription<String>? _subscription;
  Transaction<String>? _transaction;
  UsbDevice? _device;
  late UsbDevice _devtoCon;
  bool isConnected=false;

  String _feedback = "";
  String _buffer = "";

  EmbeddedHelper({required this.callback}){
    try {
      _getPorts();
    }
    catch(ex){
      print("EMBERROR:${ex}");
    }
  } // Buffer for incoming data


  Future<void> connect() async {
    try {
      _getPorts();
    }
    catch(ex)
    {
      print("EMBERROR::${ex}");
    }

  }

  Future<void> sendCmd(String cmd) async {
    print("ISCON::$isConnected");
    if(isConnected){
      print("Sending Command::${cmd}");
      _sendData(cmd);
    }
    else{
      print("Connect Device first");
    }


  }

  void close(){
    _port!.close();
    _port = null;
  }
  void _getPorts() async {
    List<UsbDevice> devices = await UsbSerial.listDevices();
    if (!devices.contains(_device)) {
      // _connectTo(null);
    }
    // print(devices);
    // print(devices[0].manufacturerName);

    for (UsbDevice device in devices) {
      if (device.manufacturerName!.contains("Silicon")) {
        _devtoCon = device;
      }
      else if(device.manufacturerName!.contains("Arduino")){
        _devtoCon = device;
      }
    }
    try{
      _connectTo (_devtoCon);
      print("CONN::${_devtoCon}");
    }
    catch(ex){
      toast("Board not Connected");
    }


  }

  Future<bool> _connectTo(device) async {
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
      toast("Disconnected");
      return true;
    }

    _port = await device.create();
    if (await (_port!.open()) != true) {
      _status = "Failed to open port";
      toast("${_status}:: ${_port}");
      return false;
    }
    _device = device;

    await _port!.setDTR(true);
    await _port!.setRTS(true);
    await _port!.setPortParameters(
        9600, UsbPort.DATABITS_8, UsbPort.STOPBITS_2, UsbPort.PARITY_NONE);

    _port!.inputStream!.listen((Uint8List data) {

      _buffer += String.fromCharCodes(data);
      int index;
      while ((index = _buffer.indexOf('#')) != -1) {
        String message = _buffer.substring(0, index).trim();
        _buffer = _buffer.substring(index + 1);
        _feedback += message + "#";
        sendFeedBack(_feedback);
        _feedback="";
      }
    });


    _status = "Connected";

    print("STATUS:$_status");
    // sendCmd();

    isConnected=true;
    print("ISCONCH::$isConnected");
    toast(_status);
    return true;
  }

  void sendFeedBack(String fb){
    print("FEEDBACK1::$fb");
    callback(fb);
  }

  Future<void> _sendData(String data) async {
    if (_port == null) {

      _status = "Port not connected";
      print(_status);

      return;
    }
    await _port!.write(Uint8List.fromList(data.codeUnits));

    _status = "Data sent";
    print(_status);

  }


  void _sendCmd(String cmd) {
    try {
      // Delay execution for 2 seconds (equivalent to Thread.sleep(2000) in Java)
      Future.delayed(Duration(seconds: 2), () async {

        // Use 'inp' as needed

        String data = "Hi";
        print(data.codeUnits);
        await _port!.write(Uint8List.fromList(cmd.codeUnits));

      });
    } catch (e) {
      print('Error: $e');
    }
  }



  void toast(String msg) {
    Fluttertoast.showToast(
        msg: msg,
        toastLength: Toast.LENGTH_LONG,
        timeInSecForIosWeb: 1);
  }
}