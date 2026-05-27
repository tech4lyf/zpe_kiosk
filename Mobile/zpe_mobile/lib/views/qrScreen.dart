import 'dart:async';

import 'package:flutter/material.dart';
import 'package:qr_flutter/qr_flutter.dart';
import 'package:shared_preferences/shared_preferences.dart';
import 'package:zpe_kiosk/constants/constants.dart';
import 'package:zpe_kiosk/helpers/apihandler.dart';
import 'package:zpe_kiosk/helpers/dispenser.dart';
import 'package:zpe_kiosk/helpers/toast.dart';
import 'package:zpe_kiosk/main.dart';
import 'package:zpe_kiosk/views/txnSuccess.dart';
import 'package:zpe_kiosk/widgets/num_pads.dart';

class QRScreen extends StatefulWidget {
  const QRScreen({super.key});

  @override
  State<QRScreen> createState() => _QRScreenState();
}

class _QRScreenState extends State<QRScreen> {
  ApiHandler apiHandler = ApiHandler();
  String amount = '';
  String url = '';

  TextEditingController amtCon = TextEditingController();
  bool isQrImg = false;
  int total=0;

  Future<void> getTotal() async {
    SharedPreferences prefs = await SharedPreferences.getInstance();

    int? intValue1 = prefs.getInt('total'); // Replace 'your_key' with your SharedPreferences key

    setState(() {
      total = intValue1!;
    });


  }

  @override
  void initState() {
    // TODO: implement initState
    super.initState();
    getTotal();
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
        child: SingleChildScrollView(
          child: Container(
            decoration: BoxDecoration(
              image: DecorationImage(
                image: AssetImage('assets/images/new_ui/main_bg.png',),
                fit: BoxFit.cover,
              ),
            ),

            child: Column(
              children: [
                SizedBox(height: 100,),
                isQrImg == false ? Card(
                  child: Image.asset(
                      "assets/images/new_ui/qr_scan.png", height: 200, fit: BoxFit.fill),
                ) :
                Card(
                  child: QrImageView(
                    data: url,
                    version: QrVersions.auto,
                    size: 200.0,
                  ),
                ),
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
                            if(total>int.parse(amount)){
                              startTxn();
                            }
                            else{
                              toast("Machine has not Money to Dispense. Contact Retailer.");
                            }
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

    );
  }

  String refId = "";

  Future<void> startTxn() async {
    Map<String, dynamic> transactionResult = await apiHandler.makeQrTransaction(
        double.parse(amount), AppConstants.userId);
    Map<String, dynamic> responseResult = transactionResult['response'];
    print(transactionResult);
    print(responseResult);
    // Handle the transaction result
    if (transactionResult["status"] == true) {
      // Transaction successful
      print('QR Transaction successful.');

      setState(() {
        isQrImg = true;
        //upi://pay?pa=npspl@icici&pn=NadanPay&tr=" + refId + "&am=" +gstamt + "&cu=INR&mc=5411
        url = "upi://pay?pa=npspl@icici&pn=Zpe&tr=" + responseResult['refId'] +
            "&am=" + "1" + "&cu=INR&mc=5411";
        print(url);

        refId = responseResult['refId'];
        startListen(responseResult['refId']);
      });
      // Handle success scenario, update UI, etc.
    } else {
      // Transaction failed
      print('QR Transaction failed.');
      // Handle failure scenario, show error message, etc.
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


  void stopChecking() {
    _timer.cancel();
  }
}
