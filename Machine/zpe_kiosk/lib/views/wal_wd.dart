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
import 'package:zpe_kiosk/views/walOtp.dart';
import 'package:zpe_kiosk/widgets/num_pads.dart';
import 'package:zpe_kiosk/widgets/num_pads_mob.dart';

class WalWithdraw extends StatefulWidget {
  final bool isMobile;
  final bool isPax;
  final String balance;
  const WalWithdraw({super.key, required this.isMobile, required this.isPax, required this.balance});

  @override
  State<WalWithdraw> createState() => _WalWithdrawState();
}

class _WalWithdrawState extends State<WalWithdraw> {
  ApiHandler apiHandler = ApiHandler();
  String amount = '';
  String url = '';
  String phone = "";
  String sesToken="";
  int total=0;
  int avBal=0;

  bool isMobile=false;

  TextEditingController amtCon = TextEditingController();
  bool isQrImg = false;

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
               Image.asset(
                    "assets/images/zpe_mbag.png", height: 200, fit: BoxFit.fill),
                SizedBox(height: 20,),
                Padding(
                  padding: isMobile?EdgeInsets.only(left: 10, right: 10):EdgeInsets.only(left: 150, right: 150),
                  child: Column(
                      children: [
                        TextField(
                          textAlign: TextAlign.center,
                          style: TextStyle(
                              fontSize: isMobile?20:40,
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
                isMobile?NumPadMob(
                  isPax:widget.isPax,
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
                        // if (int.parse(amount) < 100 || int.parse(amount) > 10000) {
                        //   // toast(
                        //   //     "Amount should be greater than 200 & lesser than 5000 ");
                        //   dialog(msg: "Amount should be greater than 100 & lesser than 10000", isError: true, context: context);
                        // }
                        // else {
                          // if (int.parse(amount) % 10 == 0) {
                            // toast('$amount is a round-off of 100'); // If the remainder is 0, it's a round-off

                            if(isMobile){
                              startTxn();
                            }
                            else {
                              // if (avBal < int.parse(amount)) {
                              //   // toast("Cash not available! Contact Retailer");
                              //   dialog(msg: "Cash not available! Contact Retailer", isError: true, context: context);
                              // }
                              // else {
                                startTxn();
                              // }
                            }

                          // } else {
                          //   // toast('$amount is not a round-off of 10');
                          //   dialog(msg: "$amount is not a round-off of 10", isError: true, context: context);
                          // }
                        }
                      // }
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
                :NumPad(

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
                        // if (int.parse(amount) < 100 || int.parse(amount) > 10000) {
                        //   // toast(
                        //   //     "Amount should be greater than 200 & lesser than 5000 ");
                        //   dialog(msg: "Amount should be greater than 100 & lesser than 10000", isError: true, context: context);
                        // }
                        // else {
                          // if (int.parse(amount) % 10 == 0) {
                            // toast('$amount is a round-off of 100'); // If the remainder is 0, it's a round-off

                              // if(avBal<int.parse(amount)) {
                              //   // toast("Cash not available! Contact Retailer");
                              //   dialog(msg: "Cash not available! Contact Retailer", isError: true, context: context);
                              // }

                              // else{
                                startTxn();
                              // }

                          // } else {
                          //   // toast('$amount is not a round-off of 10');
                          //   dialog(msg: "$amount is not a round-off of 10", isError: true, context: context);
                          // }
                        // }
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

    showLoadingDialog(context: context, onCancel: (){});
    Map<String, dynamic> transactionResult = await apiHandler.withdrawAmountInit(sesToken, amount);
    print(transactionResult);

    dismissLoadingDialog(context);
    if(transactionResult['status']==true)
      {
        String tid=transactionResult['requestid'];
        Navigator.push(context, MaterialPageRoute(builder: (context)=>WalletWdOtpScreen(tid:tid,mobile:phone,amt:amount,isMobile:isMobile,isPax:widget.isPax, balance: widget.balance,)));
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
  //     Map<String, dynamic> transactionStatus = await apiHandler.checkTransaction(refId);
  //
  //     print("TXNSTAT:${transactionStatus}");
  //
  //     if(transactionStatus['status']=="success")
  //     {
  //       print("TXN SUCCESS");
  //       _timer.cancel();
  //       DispenseHelper dispenseHelper=DispenseHelper();
  //       dispenseHelper.dispense(amount);
  //       Navigator.push(context, MaterialPageRoute(builder: (context)=>SuccessfulTransactionPage()));
  //     }
  //     else if(transactionStatus['status']=="pending")
  //     {
  //       print("TXN PENDING");
  //     }
  //     else{
  //       print("TXN FAILED :${transactionStatus}");
  //       toast("Transaction Failed");
  //     }
  //
  //
  //   } catch (e) {
  //     print('Exception while checking transaction status: $e');
  //     // Handle exceptions that might occur during the API call
  //   }
  // }


  void stopChecking() {
    _timer.cancel();
  }

  Future<void> getPhone() async {
    SharedPreferences prefs = await SharedPreferences.getInstance();
    String? stringValue = prefs.getString(
        'phone'); // Replace 'your_key' with your SharedPreferences key
    String? stringValue1 = prefs.getString('sessionId'); // Replace 'your_key' with your SharedPreferences key
    int? intValue1 = prefs.getInt('total')??0; // Replace 'your_key' with your SharedPreferences key

    setState(() {
      phone = stringValue!;
      sesToken = stringValue1!;
      avBal = intValue1!;
    });

    print('Retrieved String: $phone');
    print('Retrieved String: $sesToken');
    print('Retrieved String: $avBal');
  }
}
