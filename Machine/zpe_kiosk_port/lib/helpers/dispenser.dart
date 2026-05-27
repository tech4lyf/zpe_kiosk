import 'dart:async';
import 'dart:convert';
import 'dart:io';
import 'dart:typed_data';

import 'package:flutter/services.dart';
import 'package:shared_preferences/shared_preferences.dart';
import 'package:usb_serial/transaction.dart';
import 'package:usb_serial/usb_serial.dart';
import 'package:zpe_kiosk/helpers/EmbeddedHelper.dart';
import 'package:zpe_kiosk/helpers/toast.dart';

class DispenseHelper {
  final Function(String) callback;
  String amt="";
  UsbPort? _port;
  String _status = "Idle";
  StreamSubscription<String>? _subscription;
  Transaction<String>? _transaction;
  UsbDevice? _device;

  String _buffer = "";

  static const platform = const MethodChannel('com.tech4lyf.zpe_kiosk');


// late EmbeddedHelper embed;



  int upperDenomination = 500;
  int lowerDenomination = 100;
  int numberOfUpperNotes = 0;
  int numberOfLowerNotes = 0;
  int updateUC=0;
  int updateLC=0;
  int minVal = 0;
  int total = 0;

  DispenseHelper({required this.callback});


  // Future<void> dispense(String _amt) async {
  //   _connectToServer();
  //   // embed=EmbeddedHelper(callback: (String fb) {
  //   //   print("FEEDBACK::$fb");
  //   // });
  //   print("DISPENSING");
  //
  //   amt = _amt;
  //   getSP().then((value) => setSP());
  //   try {
  //     _getPorts();
  //   }
  //   catch(ex)
  //   {
  //     print("DISPERROR::${ex}");
  //   }
  // }

  Future<String> dispense(String _amt)async {

    amt = _amt;
    getSP().then((value) => setSP());
    try {
      final String result = await platform.invokeMethod('dispense',{'amt': amt});
      print("DISPRESP::$result");
      return result;

    }
    catch(ex)
    {
      print("DISPERROR::${ex}");
      return "";

    }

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

  Future<void> getSP()
  async {
    SharedPreferences prefs = await SharedPreferences.getInstance();
    numberOfUpperNotes = prefs.getInt('numberOfUpperNotes') ?? 0; // Provide a default value if key is not present
    numberOfLowerNotes = prefs.getInt('numberOfLowerNotes') ?? 0; // Provide a default value if key is not present
    upperDenomination = prefs.getInt('upperDen') ?? 0; // Provide a default value if key is not present
    lowerDenomination = prefs.getInt('lowerDen') ?? 0; // Provide a default value if key is not present
    minVal = prefs.getInt('minVal') ?? 0; // Provide a default value if key is not present

    print("-------BEFORE DISPENSING-------");

    print("UD:$upperDenomination::LD:$lowerDenomination");
    print("NoU:$numberOfUpperNotes::NoL:$numberOfLowerNotes");

    total=prefs.getInt('total')!;
    total=total-int.parse(amt);

    print("UC:$numberOfUpperNotes||LC:$numberOfLowerNotes");
  }

  Future<void> setSP()
  async {
    SharedPreferences prefs = await SharedPreferences.getInstance();
    prefs.setInt('total', total!); // Provide a default value if key is not present
    prefs.setInt('numberOfUpperNotes', updateUC!); // Provide a default value if key is not present
    prefs.setInt('numberOfLowerNotes', updateLC!); // Provide a default value if key is not present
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
    String _hexResp="";

    await _port!.setDTR(true);
    await _port!.setRTS(true);
    await _port!.setPortParameters(
        9600, UsbPort.DATABITS_8, UsbPort.STOPBITS_2, UsbPort.PARITY_NONE);
    _transaction = Transaction.stringTerminated(
        _port!.inputStream as Stream<Uint8List>, Uint8List.fromList([13, 10]));

    // _subscription = _transaction!.stream.listen((String line) {
    //
    //
    // });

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
        sendFeedBack(code);

        // dialog(getErrorFromCode(code))
      }

      int index;
      while ((index = _buffer.indexOf('#')) != -1) {
        String message = _buffer.substring(0, index).trim();
        _buffer = _buffer.substring(index + 1);

      }

    });

    _status = "Connected";
    print("STATUS:$_status");
    sendCmd();

    toast(_status);
    return true;
  }

  void sendFeedBack(String fb){
    print("FEEDBACK1::$fb");
    callback(fb);
  }

  void _getPorts() async {
    List<UsbDevice> devices = await UsbSerial.listDevices();
    if (!devices.contains(_device)) {
      // _connectTo(null);
    }
    // print(devices);
    // print(devices[0].manufacturerName);

    for (UsbDevice device in devices) {
      if (device.manufacturerName!.contains("Prolific")) {
        _devtoCon = device;
      }
      else if(device.manufacturerName!.contains("Silicon")){
        _devtoCon = device;
      }
    }
    try{
      _connectTo (_devtoCon);
      print("CONN::${_devtoCon}");
    }
    catch(ex){
      toast("Dispenser not Connected");
      sendFeedBack("DEVNOTCON");
    }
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
        setSP();
        _socket?.destroy();
        _streamController.close();
      });
    } catch (e) {
      print('Error: $e');
    }
  }

  String bytesToHex(List<int> bytes) {
    return bytes.map((byte) {
      // Convert each byte to a two-character hexadecimal string.
      return byte.toRadixString(16).padLeft(2, '0');
    }).join('');
  }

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