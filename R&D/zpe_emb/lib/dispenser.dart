import 'dart:async';
import 'dart:convert';
import 'dart:io';
import 'dart:typed_data';


import 'package:fluttertoast/fluttertoast.dart';
import 'package:usb_serial/transaction.dart';
import 'package:usb_serial/usb_serial.dart';



class DispenseHelper {
String amt="";
  UsbPort? _port;
  String _status = "Idle";
  StreamSubscription<String>? _subscription;
  Transaction<String>? _transaction;
  UsbDevice? _device;

// late EmbeddedHelper embed;



int upperDenomination = 500;
int lowerDenomination = 100;
int numberOfUpperNotes = 0;
int numberOfLowerNotes = 0;
int updateUC=0;
int updateLC=0;
int minVal = 0;
int total = 0;


  Future<void> dispense(String _amt) async {
    _connectToServer();
    // embed=EmbeddedHelper(callback: (String fb) {
    //   print("FEEDBACK::$fb");
    // });
    print("DISPENSING");

    amt = _amt;

    _getPorts();
  }

Socket? _socket;
final StreamController<String> _streamController = StreamController<String>();
late Stream<String> _stream;
List<String> _messages = [];

void _connectToServer() async {
  try {
    //Raspberry IP
    // _socket = await Socket.connect('192.168.0.92', 12345);
    _socket = await Socket.connect('192.168.0.103', 12345);
    _socket!.listen((List<int> event) {
      String message = utf8.decode(event);
      _streamController.add(message);
    });
    _stream = _streamController.stream;
  } catch (e) {
    print('Error: $e');
  }
}

void _sendMessage(String data) {
  if (_socket != null) {
    String message = data;
    _socket!.write(message);
  }
}




  late UsbDevice _devtoCon;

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

    _transaction = Transaction.stringTerminated(
        _port!.inputStream as Stream<Uint8List>, Uint8List.fromList([13, 10]));

    _subscription = _transaction!.stream.listen((String line) {


    });


    _status = "Connected";
    print("STATUS:$_status");
    sendCmd();


    toast(_status);
    return true;
  }

  void _getPorts() async {
    List<UsbDevice> devices = await UsbSerial.listDevices();
    if (!devices.contains(_device)) {
      // _connectTo(null);
    }
    print(devices);
    print(devices[0].manufacturerName);

    for (UsbDevice device in devices) {
      if (device.manufacturerName!.contains("Prolific")) {
        _devtoCon = device;
      }
      else if(device.manufacturerName!.contains("Arduino")){
        _devtoCon = device;
      }
    }
    _connectTo(_devtoCon);
    print("CONN::${_devtoCon}");
  }

  void sendCmd() {
    try {
      // Delay execution for 2 seconds (equivalent to Thread.sleep(2000) in Java)
      Future.delayed(Duration(seconds: 2), () async {
        String damt = amt; // Assuming damt is a String representing an amount
        int amt1 = int.parse(damt);

        int upp_denomination = upperDenomination;
        int low_denomination = lowerDenomination;

        int num2 = amt1 ~/ upp_denomination;
        int upcount1 = num2 ~/ 10;
        int upcount2 = num2 % 10;
        int num3 = amt1 % upp_denomination ~/ low_denomination;
        Map<String,dynamic> _data={"cmd":"count","data":"${num2+num3}"};
        String _msg=jsonEncode(_data);
        _sendMessage(_msg);



        print("NUM2: $num2");
        print("NUM3: $num3");
        updateUC=numberOfUpperNotes-num2;
        updateLC=numberOfLowerNotes-num3;
        print("UUC:$updateUC||ULC:$updateLC");

        int lowcount1 = num3 ~/ 10;
        int lowcount2 = num3 % 10;


//   int checksum =
//       (48 + upcount1) ^
//       (48 + upcount2) ^
//       (48 + lowcount1) ^
//       (48 + lowcount2) ^
//       3;
//   int upcount1 = 1;
//   int upcount2 = 2;
//   int lowcount1 = 3;
//   int lowcount2 = 4;

        int checksum = 48 + upcount1 ^ 48 + upcount2 ^ 48 + lowcount1 ^ 48 +
            lowcount2 ^ 3;

        print(checksum); // Use the calculated checksum value

        Uint8List inp = Uint8List.fromList([
          4,
          80,
          2,
          86,
          (48 + upcount1),
          (48 + upcount2),
          (48 + lowcount1),
          (48 + lowcount2),
          3,
          checksum
        ]);

        print(inp);
        // Use 'inp' as needed

        String data = "Hi";
        print(data.codeUnits);
        await _port!.write(Uint8List.fromList(inp));

        _socket?.destroy();
        _streamController.close();
      });
    } catch (e) {
      print('Error: $e');
    }
  }
}

void toast(String msg) {
  Fluttertoast.showToast(
      msg: msg,
      toastLength: Toast.LENGTH_LONG,
      timeInSecForIosWeb: 1);
}

// if(amt<500)
// {
//   disp(hund)
// }
// else if(amt>500)
// {
//   //3700
//   a=amt%500;
//   b=amt-a;
//
// }