import 'dart:async';

import 'package:flutter/material.dart';
import 'package:flutter/services.dart';
import 'package:qr_flutter/qr_flutter.dart';
import 'package:shared_preferences/shared_preferences.dart';
import 'package:zpe_kiosk/constants/constants.dart';
import 'package:zpe_kiosk/helpers/apihandler.dart';
import 'package:zpe_kiosk/helpers/dispenser.dart';
import 'package:zpe_kiosk/helpers/toast.dart';
import 'package:zpe_kiosk/main.dart';
import 'package:zpe_kiosk/views/txnSuccess.dart';
import 'package:zpe_kiosk/views/walOtp.dart';
import 'package:zpe_kiosk/widgets/num_pads.dart';

class CardWithdraw extends StatefulWidget {
  const CardWithdraw({super.key});

  @override
  State<CardWithdraw> createState() => _CardWithdrawState();
}

class _CardWithdrawState extends State<CardWithdraw> {
  static const platform = const MethodChannel('com.tech4lyf.zpe_kiosk');
  ApiHandler apiHandler = ApiHandler();
  String amount = '';
  String url = '';
  String phone = "";
  String sesToken="";

  TextEditingController amtCon = TextEditingController();
  bool isQrImg = false;
  var receivedMessage = {}; // Variable to hold received message

  @override
  void initState() {
    // TODO: implement initState
    super.initState();
    getPhone();
    platform.setMethodCallHandler((call) async {
      print(call.method);
      print(call.arguments);
      if (call.method == 'cardWD') {
        print("CALLWD TRIGGEREED");
        var receivedData = call.arguments;
        print("RCVD::${receivedMessage}");
        setState(() {
          receivedMessage = receivedData ?? [];
          print("STATUS::${receivedMessage}");
          if(receivedMessage['TRANS_STATUS']==true)
            {
              toast("Transaction Success");
              DispenseHelper dispenseHelper=DispenseHelper();
              dispenseHelper.dispense((receivedMessage['TRANS_AMOUNT'].toInt()).toString());
              Navigator.push(context, MaterialPageRoute(builder: (context)=>SuccessfulTransactionPage()));
            }
          else {
            // creditToWallet("100");
            toast("Something went Wrong!");
          }
        });
      }
    });

  }

  @override
  Widget build(BuildContext context) {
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
                Text('Back to Home',style: TextStyle(fontWeight: FontWeight.bold),),
              ],
            ),
          )
        ],
      ),
      body: SafeArea(
        child: Container(
          decoration: BoxDecoration(
            image: DecorationImage(
              image: AssetImage('assets/images/new_ui/main_bg.png',),
              fit: BoxFit.cover,
            ),
          ),

          child: SingleChildScrollView(
            child: Container(

              child: Column(
                children: [
                  SizedBox(height: 100,),
                 Image.asset(
                      "assets/images/new_ui/card.png", height: 200, fit: BoxFit.fill),
                  SizedBox(height: 20,),
                  Padding(
                    padding: EdgeInsets.only(left: 150, right: 150),
                    child: Column(
                        children: [
                          TextField(
                            textAlign: TextAlign.center,
                            style: TextStyle(
                                fontSize: 40,
                              color: Colors.white
                            ),
                            enabled: false,
                            controller: amtCon,
                            decoration: InputDecoration(
                              hintText: 'Enter Amount',
                              hintStyle: TextStyle(
                                color: Colors.white
                              )
                            ),
                          ),
                        ]),
                  ),
                  NumPad(
                    backgroundColor: Colors.transparent,
                    onTap: (val) {
                      if (val == 99) {
                        if (amount.isNotEmpty) {
                          setState(() {
                            amount = amount.substring(0, amount.length - 1);
                          });
                        }
                      }
                      else if (val == 101) {
                        if (amount.isNotEmpty) {
                          if (int.parse(amount) < 200 || int.parse(amount) > 5000) {
                            toast(
                                "Amount should be greater than 200 & lesser than 5000 ");
                          }
                          else {
                            if (int.parse(amount) % 100 == 0) {
                              // toast('$amount is a round-off of 100'); // If the remainder is 0, it's a round-off
                              // startTxn();
                              // _openMatmActivity(amount);
                              _launchAppBAndPerformAction(amount);
                            } else {
                              toast('$amount is not a round-off of 100');
                            }
                          }
                        }
                      }
                      else {
                        setState(() {
                          amount += "$val";
                        });
                      }
                      print(amount);

                      setState(() {
                        amtCon.text = amount;
                      });
                      print("Amount:${amtCon.text}");
                    },
                  )
                  // NumPad(textEditingController: pinController,onChange: (){
                  //   print("CLICK: ${pinController.text}");
                  // },)
                  // KeyPad(
                  //   pinController: pinController,
                  //   isPinLogin: false,
                  //   onChange: (String phone) {
                  //
                  //       print(phone);
                  //
                  //
                  //   },
                  //   onSubmit: (String phone) {
                  //     print("FINAL:${phone}");
                  //
                  //   },
                  // ),
                ],
              ),
            ),
          ),
        ),
      ),

    );
  }

  String refId = "";


  Future<void> startTxn() async {
    // Map<String, dynamic> transactionResult = await apiHandler.amountCrDrRequest(
    //     debit:amount,
    //     ipAddress: "0.0.0.0",
    //     credit: "0",
    //     mobile: phone,
    //     remark: "Amount Debit",
    //     userId: AppConstants.userId,
    // );

    Map<String, dynamic> transactionResult = await apiHandler.withdrawAmountInit(sesToken, amount);
    print(transactionResult);

    if(transactionResult['status']==true)
      {
        String tid=transactionResult['requestid'];
        Navigator.push(context, MaterialPageRoute(builder: (context)=>WalletWdOtpScreen(tid:tid,mobile:phone,amt:amount)));
      }

  }

  late Timer _timer;

  void startListen(String ref) {
    const Duration interval = Duration(seconds: 1); // Interval to check the status, change as needed

    _timer = Timer.periodic(interval, (Timer timer) {
      checkTransactionStatus(refId);
    });
  }

  void checkTransactionStatus(String refId) async {
    try {
      Map<String, dynamic> transactionStatus = await apiHandler.checkTransaction(refId);

      print("TXNSTAT:${transactionStatus}");

      if(transactionStatus['status']=="success")
      {
        print("TXN SUCCESS");
        _timer.cancel();
        DispenseHelper dispenseHelper=DispenseHelper();
        dispenseHelper.dispense(amount);
        Navigator.push(context, MaterialPageRoute(builder: (context)=>SuccessfulTransactionPage()));
      }
      else if(transactionStatus['status']=="pending")
      {
        print("TXN PENDING");
      }
      else{
        print("TXN FAILED :${transactionStatus}");
        toast("Transaction Failed");
      }


    } catch (e) {
      print('Exception while checking transaction status: $e');
      // Handle exceptions that might occur during the API call
    }
  }

  Future<void> _openMatmActivity(String amt) async {
    try {
      final String result = await platform.invokeMethod('openMatmActivity',{'amt': amt});
      print('Received message from MATMActivity: $result');
    } on PlatformException catch (e) {
      print('Error: ${e.message}');
    }
  }


  Future<void> _launchAppBAndPerformAction(String amt) async {
    try {
      final String result = await platform.invokeMethod('launchAppBAndPerformAction',{'amt': amt});
      print(result); // Handle response from App B
    } on PlatformException catch (e) {
      print("Failed to launch App B: '${e.message}'.");
    }
  }


  void stopChecking() {
    _timer.cancel();
  }

  Future<void> getPhone() async {
    SharedPreferences prefs = await SharedPreferences.getInstance();
    String? stringValue = prefs.getString(
        'phone'); // Replace 'your_key' with your SharedPreferences key
    String? stringValue1 = prefs.getString('sessionId'); // Replace 'your_key' with your SharedPreferences key

    setState(() {
      phone = stringValue!;
      sesToken = stringValue1!;
    });

    print('Retrieved String: $phone');
    print('Retrieved String: $sesToken');

  }
}
