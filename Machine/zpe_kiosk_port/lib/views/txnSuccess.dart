import 'dart:async';

import 'package:audioplayers/audioplayers.dart';
import 'package:flutter/material.dart';
import 'package:flutter/services.dart';
import 'package:shared_preferences/shared_preferences.dart';
import 'package:usb_serial/usb_serial.dart';
import 'package:zpe_kiosk/constants/constants.dart';
import 'package:zpe_kiosk/helpers/SmsHelper.dart';
import 'package:zpe_kiosk/helpers/apihandler.dart';
import 'package:zpe_kiosk/helpers/dispenser.dart';
import 'package:zpe_kiosk/helpers/toast.dart';
import 'package:zpe_kiosk/main.dart';
import '../l10n/l10n.dart';

class SuccessfulTransactionPage extends StatefulWidget {

  final String amt;
  final String txnId;
  final String txnType;
  final bool isWalTxn;
  final String wBal;

  const SuccessfulTransactionPage({super.key, required this.amt, required this.txnId, required this.txnType, required this.isWalTxn, required this.wBal});

  @override
  State<SuccessfulTransactionPage> createState() => _SuccessfulTransactionPageState();
}



class _SuccessfulTransactionPageState extends State<SuccessfulTransactionPage> {
  String _receivedData = 'No data';
  String phone="";
  String rId="";
  String sesToken="";
  bool isNoteDetected=false;
  double balance=0.0;

  var apiHandler=ApiHandler();
  Future<void> getBal() async {
    Map<String, dynamic> balData = await apiHandler.getBalance(sesToken);
    print(balData);
    setState(() {
      print(balData['user_balance']);
      balance = balData['user_balance']['balance_main'];
    });
  }

  @override
  void initState() {
    // TODO: implement initState
    super.initState();
    _initUsbCommunication();
    getPhone().then((value){
      // sendTxnSMS(phone,widget.amt, widget.txnId);
      if(widget.isWalTxn==true) {
        getBal().then((value){
          _printReceipt();
        });

      }
      else{
        _printReceipt();
      }
    });





    Future.delayed(Duration(milliseconds: 2000));
    print("NOTSTAT:$isNoteDetected");
    if(isNoteDetected) {
      print("NOTE DETECTED");

    }

    String type=widget.txnType;

    if(type=="QRWD" || type=="CARDWD" || type=="WALWD")
      {
        playAudio();
      }


  }

  Future<void> playAudio()
  async {
    final player = AudioPlayer();
    await player.play(AssetSource("audio/en/collect_cash.mp3"));
  }

  Future<void> getPhone()
  async {
    SharedPreferences prefs = await SharedPreferences.getInstance();
    String? stringValue = prefs.getString('phone'); // Replace 'your_key' with your SharedPreferences key
    String? stringValue1 = prefs.getString('rId'); // Replace 'your_key' with your SharedPreferences key
    String? stringValue2 = prefs.getString('sessionId'); // Replace 'your_key' with your SharedPreferences key


    setState(() {
      phone = stringValue!;
      rId = stringValue1!;
      sesToken = stringValue2!;
    });

    print('Retrieved String: $phone');



  }


  _showDialog() async {
    await Future.delayed(Duration(milliseconds: 50));

      dialog(
          msg:"Please Collect your Rejected Notes ",
          context: context,
          isError:true
      );
  }


  @override
  Widget build(BuildContext context) {
    Future<void> navigateToMainPage() async {
      await Future.delayed(Duration(seconds: 4));
      Navigator.of(context).pushReplacement(
        MaterialPageRoute(builder: (context) => ZpeMain()),
      );
    }

    // Call the function to navigate after the page build
    WidgetsBinding.instance!.addPostFrameCallback((_) {
      navigateToMainPage();
    });

    return Scaffold(
      appBar: AppBar(
        automaticallyImplyLeading: false,
        backgroundColor: Colors.transparent,
        actions: [
          TextButton(
            onPressed: () {
              // Handle button press
              print('Button Pressed');
              Navigator.of(context).pushAndRemoveUntil(MaterialPageRoute(builder: (context) =>
                  ZpeMain()), (Route<dynamic> route) => false);
            },
            child: Row(
              mainAxisSize: MainAxisSize.min,
              children: [
               Icon(Icons.home_outlined),
                SizedBox(width: 8.0),
                Text(L10n.translate('Back to Home'),style: TextStyle(fontWeight: FontWeight.bold),),
              ],
            ),
          )
        ],
      ),
      body: Container(
        decoration: BoxDecoration(
          image: DecorationImage(
            image: AssetImage('assets/images/new_ui/main_bg.png',),
            fit: BoxFit.cover,
          ),
        ),

        child: Center(
          child: Column(
            mainAxisAlignment: MainAxisAlignment.center,
            children: [
              InkWell(
              onTap:(){
        _initUsbCommunication();
        },
          child: Icon(
                Icons.check_circle,
                color: Colors.green,
                size: 100.0,
              )),
              SizedBox(height: 20.0),
              Align(
                alignment: Alignment.center,
                child: Text(
                  textAlign: TextAlign.center,
                  L10n.translate('Your transaction has been completed'),
                  style: TextStyle(fontSize: 40.0, fontWeight: FontWeight.bold,color: Colors.white),
                ),
              ),
              SizedBox(height: 10.0),
              Text(
                'Thank you using Zpe ATM!',
                style: TextStyle(fontSize: 30.0,color: AppColors.orange,fontWeight: FontWeight.bold),
              ),
              SizedBox(height: 20,),
              // Card(
              //   color: AppColors.orange,
              //   shape: RoundedRectangleBorder(
              //     borderRadius: BorderRadius.circular(30.0), // Adjust the value as needed
              //   ),
              //   child: Padding(
              //     padding: EdgeInsets.only(left: 50,right: 50,top: 20,bottom: 20),
              //     child: Column(
              //         crossAxisAlignment: CrossAxisAlignment.center,
              //         children: [
              //           Row(
              //               mainAxisSize: MainAxisSize.min,
              //               children: [Text(
              //                 'Print Receipt',
              //                 style: TextStyle(
              //                     fontWeight: FontWeight.bold,
              //                     fontSize: 18,
              //                     color: AppColors.primaryColor
              //                 ),
              //               ),
              //                 SizedBox(width: 10,),
              //                 Icon(Icons.print_outlined,size: 40,)
              //               ]
              //           ),
              //         ]
              //     ),
              //   ),
              // )
            ],
          ),
        ),
      ),
    );
  }
  static const platform = MethodChannel('com.tech4lyf.zpe_kiosk');
  Future<void> _printReceipt() async {
    try {

      final String result = await platform.invokeMethod('printReceipt',{
        'amt': widget.amt,
        'retId': rId,
        'type':widget.txnType,
        'txnId':widget.txnId,
        'txnId':widget.txnId,
        'isWalTxn':widget.isWalTxn,
        'wBal':"$balance",

      });
      

      // print('Received message from AcceptActivity: $result');
    } on PlatformException catch (e) {
      print('Error: ${e.message}');
    }
  }


  late UsbDevice _devtoCon;
  String accumulatedData = '';
  late StreamSubscription<List<int>> _subscription;


  Future<void> _initUsbCommunication() async {
    List<UsbDevice> devices = await UsbSerial.listDevices();
    if (devices.isNotEmpty) {
      print("DEVICES::${devices[0].manufacturerName}");
      for (UsbDevice device in devices) {
        print("DEVICES::${device.manufacturerName}");
        if (device.manufacturerName!.contains("Silicon Labs")) {

          _devtoCon = device;
          print("DEVICESELECTED:::${_devtoCon.manufacturerName}");
        }
        else if(device.manufacturerName!.contains("Arduino")){
          _devtoCon = device;
        }
      }
      late UsbPort? port;


      try {
        port = await _devtoCon.create();
      }catch(ex){print("EXCEPTION1::$ex");}

      if (await port!.open()) {
        _subscription =port.inputStream!.listen((data) {
          print("DATA::${String.fromCharCodes(data)}");
            _receivedData = String.fromCharCodes(data);
            accumulatedData += String.fromCharCodes(data);
            print("ACCUM:$accumulatedData");

            if(accumulatedData=="0"){
              isNoteDetected=true;
              // _showDialog();
              _subscription.cancel();

            }
            print("ISNOTE::$isNoteDetected");
        });
      }
    }
  }
}