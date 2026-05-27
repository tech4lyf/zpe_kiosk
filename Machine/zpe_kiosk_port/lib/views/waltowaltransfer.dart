import 'dart:async';

import 'package:flutter/cupertino.dart';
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
import 'package:zpe_kiosk/widgets/num_pads_mob.dart';
import '../l10n/l10n.dart';

class WaltoWalTransferScreen extends StatefulWidget {
  final bool isMobile;
  final bool isPax;
  final String balance;
  final String bPhone;
  const WaltoWalTransferScreen({super.key, required this.isMobile, required this.bPhone, required this.isPax, required this.balance});

  @override
  State<WaltoWalTransferScreen> createState() => _WaltoWalTransferScreenState();
}

class _WaltoWalTransferScreenState extends State<WaltoWalTransferScreen> {

  ApiHandler apiHandler = ApiHandler();
  String amount = '';
  String url = '';
  String phone = "";
  String sesToken="";

  String pin="";
  int avBal=0;

  bool isMobile=false;

  TextEditingController amtCon = TextEditingController();
  bool isQrImg = false;
  var receivedMessage = {}; // Variable to hold received message

  @override
  void initState() {
    // TODO: implement initState
    super.initState();
    getPhone();

  }


  @override
  Widget build(BuildContext context) {
    isMobile=widget.isMobile;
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

              child: Row(
                children: [
                  Expanded(
                    child: Column(
                      children: [
                        SizedBox(height: 100,),
                        Image.asset(
                            "assets/images/new_ui/card.png", height: 200, fit: BoxFit.fill),
                        SizedBox(height: 20,),
                        Padding(
                          padding: isMobile?EdgeInsets.only(left: 10, right: 10):EdgeInsets.only(left: 150, right: 150),
                          child: Column(
                              children: [
                                TextField(
                                  textAlign: TextAlign.center,
                                  style: TextStyle(
                                      fontSize: isMobile?20:20,
                                      color: Colors.white
                                  ),
                                  enabled: false,
                                  controller: amtCon,
                                  decoration: InputDecoration(
                                      hintText: L10n.translate('Enter Amount'),
                                      hintStyle: TextStyle(
                                          color: Colors.white
                                      )
                                  ),
                                ),
                              ]),
                        ),
                      ],
                    ),
                  ),
                 
                  isMobile?
                  Expanded(
                    child: NumPadMob(
                      isPax:widget.isPax,
                      backgroundColor: Colors.transparent,
                      onTap: (val) async {
                        if (val == 99) {
                          if (amount.isNotEmpty) {
                            setState(() {
                              amount = amount.substring(0, amount.length - 1);
                            });
                          }
                        }
                        else if (val == 101) {
                          if (amount.isNotEmpty) {
                            // if (int.parse(amount) < 200 || int.parse(amount) > 5000) {
                              // toast(
                              //     "Amount should be greater than 200 & lesser than 5000 ");
                    
                              // dialog(msg: "Amount must be greater than 200", isError: true, context: context);
                            // }
                            // else {
                              // if (int.parse(amount) % 100 == 0) {
                                // toast('$amount is a round-off of 100'); // If the remainder is 0, it's a round-off
                                // startTxn();
                                // _openMatmActivity(amount);
                                if(isMobile){
                                  Map<String,dynamic> tranInfo=await apiHandler.walToWalTransfer(sesToken, widget.bPhone,pin,amount);
                                  print("TRANSTATUS:$tranInfo");
                                  if(tranInfo['status'])
                                  {
                                    Navigator.push(context, MaterialPageRoute(builder: (context)=>SuccessfulTransactionPage(amt: amount,txnId: "0000",txnType: "WALTRANS", isWalTxn: true,wBal: widget.balance,)));
                                  }
                                  else{
                                    dialog(msg: "Transaction Failed", isError: true, context: context);
                                  }
                                }
                                else{
                                  // if(avBal<int.parse(amount)) {
                                  //   // toast("Cash not available! Contact Retailer");
                                  //   dialog(msg: "Cash not available! Contact Retailer", isError: true, context: context);
                                  // }
                                  // else{
                                    Map<String,dynamic> tranInfo=await apiHandler.walToWalTransfer(sesToken, widget.bPhone,pin,amount);
                                    print("TRANSTATUS:$tranInfo");
                                    if(tranInfo['status'])
                                    {
                                      Navigator.push(context, MaterialPageRoute(builder: (context)=>SuccessfulTransactionPage(amt: amount,txnId: "0000",txnType: "WALTRANS", isWalTxn: true,wBal: widget.balance,)));
                                    }
                                    else{
                                      dialog(msg: "Transaction Failed", isError: true, context: context);
                                    }
                    
                                  // }
                                // }
                              // } else {
                              //   // toast('$amount is not a round-off of 100');
                              //   dialog(msg: "$amount is not a round-off of 100", isError: true, context: context);
                              // }
                            }
                          }
                          else
                          {
                            dialog(msg: "Amount should not be empty", isError: true, context: context);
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
                    ),
                  )
                      :Expanded(
                        child: NumPad(
                        
                                            backgroundColor: Colors.transparent,
                                            onTap: (val) async {
                        if (val == 99) {
                          if (amount.isNotEmpty) {
                            setState(() {
                              amount = amount.substring(0, amount.length - 1);
                            });
                          }
                        }
                        else if (val == 101) {
                          if (amount.isNotEmpty) {
                            // if (int.parse(amount) < 200 || int.parse(amount) > 5000) {
                            //   // toast(
                            //   //     "Amount should be greater than 200 & lesser than 5000 ");
                            //
                            //   dialog(msg: "Amount must be greater than 200", isError: true, context: context);
                            // }
                            // else {
                              // if (int.parse(amount) % 100 == 0) {
                                // toast('$amount is a round-off of 100'); // If the remainder is 0, it's a round-off
                                // startTxn();
                                // _openMatmActivity(amount);
                                if(isMobile){
                        
                                }
                                else{
                                  // if(avBal<int.parse(amount)) {
                                  //   // toast("Cash not available! Contact Retailer");
                                  //   dialog(msg: "Cash not available! Contact Retailer", isError: true, context: context);
                                  // }
                                  // else{
                                    Map<String,dynamic> tranInfo=await apiHandler.walToWalTransfer(sesToken, widget.bPhone,pin,amount);
                                    print("TRANSTATUS:$tranInfo");
                                    if(tranInfo['status'])
                                      {
                                        Navigator.push(context, MaterialPageRoute(builder: (context)=>SuccessfulTransactionPage(amt: amount,txnId: "0000",txnType: "WALTRANS", isWalTxn: true,wBal: widget.balance,)));
                                      }
                                    else{
                                      dialog(msg: "Transaction Failed", isError: true, context: context);
                                    }
                        
                        
                                  // }
                                }
                              // } else {
                              //   // toast('$amount is not a round-off of 100');
                              //   dialog(msg: "$amount is not a round-off of 100", isError: true, context: context);
                              // }
                            // }
                          }
                          else
                          {
                            dialog(msg: "Amount should not be empty", isError: true, context: context);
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
                                          ),
                      ),
                  isMobile?SizedBox():SizedBox(height: 270,)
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
      // Navigator.push(context, MaterialPageRoute(builder: (context)=>WalletWdOtpScreen(tid:tid,mobile:phone,amt:amount,isMobile: isMobile,)));
    }

  }

  late Timer _timer;

  void startListen(String ref) {
    const Duration interval = Duration(seconds: 1); // Interval to check the status, change as needed

    _timer = Timer.periodic(interval, (Timer timer) {
      // checkTransactionStatus(refId);
    });
  }

  // void checkTransactionStatus(String refId) async {
  //   try {
  //     Map<String, dynamic> transactionStatus = await apiHandler.checkTransaction(refId,"");
  //
  //     print("TXNSTAT:${transactionStatus}");
  //
  //     if(transactionStatus['status']=="success")
  //     {
  //       print("TXN SUCCESS");
  //       _timer.cancel();
  //       DispenseHelper dispenseHelper=DispenseHelper();
  //       dispenseHelper.dispense(amount);
  //       // Navigator.push(context, MaterialPageRoute(builder: (context)=>SuccessfulTransactionPage(amt:amount,txnId: "0000",)));
  //     }
  //     else if(transactionStatus['status']=="pending")
  //     {
  //       print("TXN PENDING");
  //     }
  //     else{
  //       print("TXN FAILED :${transactionStatus}");
  //       // toast("Transaction Failed");
  //       dialog(msg: "Transaction Failed", isError: true, context: context);
  //     }
  //
  //
  //   } catch (e) {
  //     print('Exception while checking transaction status: $e');
  //     // Handle exceptions that might occur during the API call
  //   }
  // }






  Future<void> getPhone() async {
    SharedPreferences prefs = await SharedPreferences.getInstance();
    String? stringValue = prefs.getString(
        'phone'); // Replace 'your_key' with your SharedPreferences key
    String? stringValue1 = prefs.getString('sessionId'); // Replace 'your_key' with your SharedPreferences key
    String? stringValue2 = prefs.getString('mpin'); // Replace 'your_key' with your SharedPreferences key
    int? intVal = prefs.getInt('total')??0; // Replace 'your_key' with your SharedPreferences key

    setState(() {
      phone = stringValue!;
      sesToken = stringValue1!;
      avBal = intVal!;
      pin=stringValue2!;
    });

    print('Retrieved String: $phone');
    print('Retrieved String: $sesToken');
    print('Retrieved String: $avBal');

  }
}
