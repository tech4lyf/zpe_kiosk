import 'dart:async';

import 'package:flutter/material.dart';
import 'package:flutter/services.dart';
import 'package:qr_flutter/qr_flutter.dart';
import 'package:shared_preferences/shared_preferences.dart';
import 'package:zpe_kiosk/constants/constants.dart';
import 'package:zpe_kiosk/helpers/apihandler.dart';
import 'package:zpe_kiosk/helpers/disp_errors.dart';
import 'package:zpe_kiosk/helpers/dispenser.dart';
import 'package:zpe_kiosk/helpers/toast.dart';
import 'package:zpe_kiosk/main.dart';
import 'package:zpe_kiosk/views/txnSuccess.dart';
import 'package:zpe_kiosk/views/walOtp.dart';
import 'package:zpe_kiosk/widgets/num_pads.dart';
import 'package:zpe_kiosk/widgets/num_pads_mob.dart';
import '../helpers/denChecker.dart';
import '../l10n/l10n.dart';

class Bank {
  final String bankName;
  final String bankIINo;

  Bank({required this.bankName, required this.bankIINo});
}

class AepsWithdraw extends StatefulWidget {
  final bool isMobile;
  final bool isPax;
  final String sesToken;
  const AepsWithdraw({super.key, required this.isMobile, required this.sesToken, required this.isPax});

  @override
  State<AepsWithdraw> createState() => _AepsWithdrawState();
}

class _AepsWithdrawState extends State<AepsWithdraw> {
  static const platform = const MethodChannel('com.tech4lyf.zpe_kiosk');
  ApiHandler apiHandler = ApiHandler();
  String amount = '';
  int upperDenomination=0;
  int lowerDenomination=0;
  String url = '';
  String phone = "";
  String rId = "";
  String sesToken="";
  int avBal=0;

  bool isMobile=false;

  List<String> bankNames=[];
  String selBank="";
  String bankIINo="";
  List<dynamic> _banks=[];

  TextEditingController amtCon = TextEditingController();
  bool isQrImg = false;
  var receivedMessage = {}; // Variable to hold received message

  @override
  void initState() {
    // TODO: implement initState
    super.initState();
    getPhone().then((value){
      fetchBanks();
    });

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
            // toast("Transaction Success");
            DispenseHelper dispenseHelper=DispenseHelper(callback: (String fb){
              print("DISPFB::$fb");
              if(fb!="31"){
                dialog(msg: getErrorFromCode(fb), isError: true, context: context);
              }
              else{
                Navigator.push(context, MaterialPageRoute(builder: (context)=>SuccessfulTransactionPage(amt: amount,txnId: refId,txnType: "CARDWD",isWalTxn: false,wBal: "")));

              }

            });

            Future.delayed(Duration(seconds: 2)).then((value){
              dispenseHelper.dispense((receivedMessage['TRANS_AMOUNT'].toInt()).toString());

            });
          }
          else {
            // creditToWallet("100");
            // toast("Something went Wrong!");
            dialog(msg: "Something went Wrong!", isError: true, context: context);
          }
        });
      }
    });

  }

  Future<void> fetchBanks() async {
    var bankResp=await apiHandler.getAepsBanks(sesToken);
    print(bankResp);

    for(var bank in bankResp['bank_list'])
    {
      bankNames.add("${bank['bank_name']}");
    }
    setState(() {
      selBank=bankNames[0];
      print("BANKLIST::${bankNames}");
      _banks=bankResp['bank_list'];
    });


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

              child: Column(
                children: [
                  SizedBox(height: 80,),
                  // Image.asset(
                  //     "assets/images/new_ui/fingerprint.png", height: 200, fit: BoxFit.fill),
                  Icon(Icons.fingerprint,size: 200,color: Colors.white,),
                  SizedBox(height: 10,),
                  Padding(
                    padding: isMobile?EdgeInsets.only(left: 10, right: 10):EdgeInsets.only(left: 150, right: 150),
                    child: Column(
                        children: [

                          // Card(
                          //   color:Colors.white,
                          //   child: Padding(
                          //     padding: EdgeInsets.all(10),
                          //     child: DropdownButton<String>(
                          //       isExpanded:true,
                          //       value: selBank, // Initial value
                          //       onChanged: (String? newValue) {
                          //         // Handle dropdown value change
                          //         setState(() {
                          //           selBank=newValue!;
                          //           print("SELBANK:${selBank}");
                          //           bankIINo=_banks[bankNames.indexOf(selBank)]['bank_iino'];
                          //           print("IIRNO::${bankIINo}");
                          //         });
                          //
                          //         // print(benList['bene_name']);
                          //         // int index=benList.indexOf("PAMILA G")
                          //         // print(benList.indexOf("PAMILA G"));
                          //
                          //       },
                          //       items: bankNames
                          //           .map<DropdownMenuItem<String>>((String value) {
                          //         return DropdownMenuItem<String>(
                          //           value: value,
                          //           child: Text(value),
                          //         );
                          //       }).toList(),
                          //     ),
                          //   ),
                          // ),

                          TextField(
                            textAlign: TextAlign.center,
                            style: TextStyle(
                                fontSize: isMobile?20:40,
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
                  isMobile?
                  NumPadMob(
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
                          if(canDispenseAmount(int.parse(amount), upperDenomination, lowerDenomination)) {
                            if (int.parse(amount) < 100 ||
                                int.parse(amount) > 10000) {
                              // toast(
                              //     "Amount should be greater than 200 & lesser than 5000 ");

                              dialog(msg: L10n.translate(
                                  'Amount should be greater than 100 & lesser than 5000'),
                                  isError: true,
                                  context: context);
                            }
                            else {
                              if (int.parse(amount) % 100 == 0) {
                                // toast('$amount is a round-off of 100'); // If the remainder is 0, it's a round-off
                                // startTxn();
                                // _openMatmActivity(amount);
                                if (isMobile) {
                                  // _launchAppBAndPerformAction(amount);
                                  _openAepsActivity(amount, "1", rId);
                                }
                                else {
                                  if (avBal < int.parse(amount)) {
                                    // toast("Cash not available! Contact Retailer");
                                    dialog(
                                        msg: "Cash not available! Contact Retailer",
                                        isError: true,
                                        context: context);
                                  }
                                  else {
                                    // _launchAppBAndPerformAction(amount);
                                    _openAepsActivity(amount, "1", rId);
                                  }
                                }
                              } else {
                                // toast('$amount is not a round-off of 100');
                                dialog(msg: "$amount is not a round-off of 100",
                                    isError: true,
                                    context: context);
                              }
                            }
                          }
                          else{
                            if(upperDenomination==lowerDenomination) {
                              dialog(
                                  msg: "Unable to dispense amount\nAvailable Denominations ₹$lowerDenomination only",
                                  isError: true,
                                  context: context);
                            }
                            else {
                              dialog(
                                  msg: "Unable to dispense amount\nAvailable Denominations ₹$upperDenomination & ₹$lowerDenomination",
                                  isError: true,
                                  context: context);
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
                          if(canDispenseAmount(int.parse(amount), upperDenomination, lowerDenomination)) {
                            if (int.parse(amount) < 100 ||
                                int.parse(amount) > 10000) {
                              // toast(
                              //     "Amount should be greater than 200 & lesser than 5000 ");
                              dialog(msg: L10n.translate(
                                  'Amount should be greater than 100 & lesser than 10000'),
                                  isError: true,
                                  context: context);
                            }
                            else {
                              if (int.parse(amount) % 100 == 0) {
                                // toast('$amount is a round-off of 100'); // If the remainder is 0, it's a round-off
                                // startTxn();
                                // _openMatmActivity(amount);
                                if (isMobile) {
                                  // _launchAppBAndPerformAction(amount);
                                  _openAepsActivity(amount, "1", rId);
                                } else {
                                  if (avBal < int.parse(amount)) {
                                    // toast("Cash not available! Contact Retailer");
                                    dialog(
                                        msg: "Cash not available! Contact Retailer",
                                        isError: true,
                                        context: context);
                                  }
                                  else {
                                    // _launchAppBAndPerformAction(amount);
                                    _openAepsActivity(amount, "1", rId);
                                  }
                                }
                              } else {
                                // toast('$amount is not a round-off of 100');
                                dialog(msg: "$amount is not a round-off of 100",
                                    isError: true,
                                    context: context);
                              }
                            }
                          }
                          else{
                            if(upperDenomination==lowerDenomination) {
                              dialog(
                                  msg: "Unable to dispense amount\nAvailable Denominations ₹$lowerDenomination only",
                                  isError: true,
                                  context: context);
                            }
                            else {
                              dialog(
                                  msg: "Unable to dispense amount\nAvailable Denominations ₹$upperDenomination & ₹$lowerDenomination",
                                  isError: true,
                                  context: context);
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
      Navigator.push(context, MaterialPageRoute(builder: (context)=>WalletWdOtpScreen(tid:tid,mobile:phone,amt:amount,isMobile: isMobile,isPax:widget.isPax, balance: '0',)));
    }

  }

  late Timer _timer;

  // void startListen(String ref) {
  //   const Duration interval = Duration(seconds: 1); // Interval to check the status, change as needed
  //
  //   _timer = Timer.periodic(interval, (Timer timer) {
  //     // checkTransactionStatus(refId);
  //   });
  // }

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
  //       Navigator.push(context, MaterialPageRoute(builder: (context)=>SuccessfulTransactionPage(amt:amount,txnId: "0000",txnType: "CARDWD",)));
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
      final String result = await platform.invokeMethod('launchAepsPerformAction',{'amt': amt,'action':"CW"});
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
    String? stringValue1 = prefs.getString('sessionId')??''; // Replace 'your_key' with your SharedPreferences key
    String? stringValue2 = prefs.getString('rId')??''; // Replace 'your_key' with your SharedPreferences key
    int? intVal = prefs.getInt('total')??0; // Replace 'your_key' with your SharedPreferences key

    upperDenomination = prefs.getInt('upperDen') ?? 0; // Provide a default value if key is not present
    lowerDenomination = prefs.getInt('lowerDen') ?? 0; // Provide a default value if key is not present
    setState(() {
      phone = stringValue!;
      sesToken = stringValue1!;
      rId = stringValue2!;
      avBal = intVal!;
    });

    print('Retrieved String: $phone');
    print('Retrieved String: $sesToken');
    print('Retrieved String: $avBal');

  }

  Future<void> _openAepsActivity(String amt,String type,String rId) async {
    try {
      // final String result = await platform.invokeMethod('openAepsActivity',{'amt': amt});
      final String result = await platform.invokeMethod('openAepsActivity',{'amt': amt,'action':"$type",'rId':"$rId"});
      print('Received message from AEPSActivity: $result');
    } on PlatformException catch (e) {
      print('Error: ${e.message}');
    }
  }
}
