import 'dart:async';
import 'dart:typed_data';

import 'package:shared_preferences/shared_preferences.dart';
import 'package:usb_serial/transaction.dart';
import 'package:usb_serial/usb_serial.dart';
import 'package:zpe_kiosk/helpers/toast.dart';

class DispenseHelper {
String amt="";
  UsbPort? _port;
  String _status = "Idle";
  StreamSubscription<String>? _subscription;
  Transaction<String>? _transaction;
  UsbDevice? _device;


int upperDenomination = 100;
int lowerDenomination = 100;
int numberOfUpperNotes = 0;
int numberOfLowerNotes = 0;
int updateUC=0;
int updateLC=0;
int minVal = 0;
int total = 0;


  Future<void> dispense(String _amt) async {
    print("DISPENSING");
    amt = _amt;

    getSP().then((value) => setSP());

    _getPorts();
  }


  Future<void> getSP()
  async {
    SharedPreferences prefs = await SharedPreferences.getInstance();
    numberOfUpperNotes = prefs.getInt('numberOfUpperNotes') ?? 0; // Provide a default value if key is not present
    numberOfLowerNotes = prefs.getInt('numberOfLowerNotes') ?? 0; // Provide a default value if key is not present
    upperDenomination = prefs.getInt('upperDen') ?? 0; // Provide a default value if key is not present
    lowerDenomination = prefs.getInt('lowerDen') ?? 0; // Provide a default value if key is not present
    minVal = prefs.getInt('minVal') ?? 0; // Provide a default value if key is not present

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
      });
    } catch (e) {
      print('Error: $e');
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