import 'dart:convert';
import 'dart:io';
import 'dart:math';

import 'package:audioplayers/audioplayers.dart';
import 'package:flutter/cupertino.dart';
import 'package:flutter/material.dart';
import 'package:flutter/services.dart';
import 'package:flutter/widgets.dart';
import 'package:shared_preferences/shared_preferences.dart';
import 'package:zpe_kiosk/constants/constants.dart';
import 'package:zpe_kiosk/helpers/SmsHelper.dart';
import 'package:zpe_kiosk/helpers/apihandler.dart';
import 'package:zpe_kiosk/helpers/toast.dart';
import 'package:zpe_kiosk/main.dart';
import 'package:zpe_kiosk/views/card_wd.dart';
import 'package:zpe_kiosk/views/txnSuccess.dart';
import 'package:zpe_kiosk/views/walToBank.dart';
import 'package:zpe_kiosk/views/wal_wd.dart';
import 'package:zpe_kiosk/views/wall_dep_mob.dart';
import '../l10n/l10n.dart';

class CardScreen extends StatefulWidget {
  final bool isMobile;
  final bool isPax;
  const CardScreen({super.key, required this.isMobile, required this.isPax});

  @override
  State<CardScreen> createState() => _CardScreenState();
}

class _CardScreenState extends State<CardScreen> {
  bool isMobile=false;

  static const platform = const MethodChannel('com.tech4lyf.zpe_kiosk');
  ApiHandler apiHandler = ApiHandler();
  Map receivedMessage = {}; // Variable to hold received message
  @override
  void initState() {

    // TODO: implement initState
    super.initState();
    getPhone().then((value) {
      print("PHONE::${phone}");
      // getBal();
      getMATMInfo();
      connect(paxIp);
      platform.setMethodCallHandler((call) async {
        print(call.method);
        print(call.arguments);
        if (call.method == 'sendAtmDataToFlutter') {
          print("CALLWD1 TRIGGEREED");
          var receivedData = call.arguments;
          receivedMessage=receivedData??{};
          print("RCVD::${receivedMessage}");
          setState(() {
            receivedMessage = receivedData ?? [];
            print("STATUS::${receivedMessage}");
            if(receivedMessage['status']=="true") {
              dialog(msg: "Your Available Balance is ${receivedMessage['bal']}", isError: false, context: context);
              Future.delayed(Duration(seconds: 5)).then((value) {

                Navigator.of(context).pushAndRemoveUntil(MaterialPageRoute(builder: (context) =>
                    ZpeMain()), (Route<dynamic> route) => false);
              });

              // toast("Transaction Success");
              // if (isMobile) {
              //   // creditToWallet(amount);
              // }
              // else {
              //   DispenseHelper dispenseHelper = DispenseHelper();
              //   // dispenseHelper.dispense((receivedMessage['TRANS_AMOUNT'].toInt()).toString());
              //   dispenseHelper.dispense(amount);
              //   Navigator.push(context, MaterialPageRoute(builder: (context) =>
              //       SuccessfulTransactionPage(
              //         amt: amount, txnId: refId, txnType: "CARDWD",)));
              // }
            }
            else {
              // creditToWallet("100");
              // toast("Something went Wrong!");
              dialog(msg: "Something went Wrong!\n${receivedMessage['msg']}", isError: true, context: context);
            }
          });
        }
        else if (call.method == 'matmResponse') {
          Map receivedData = call.arguments;
          var _data=receivedData;
          if(_data['tType']=='balance'){
            dialog(msg: "Your Available Balance is ${_data['bAmt']}", isError: false, context: context);
            Future.delayed(Duration(seconds: 5)).then((value) {

              Navigator.of(context).pushAndRemoveUntil(MaterialPageRoute(builder: (context) =>
                  ZpeMain()), (Route<dynamic> route) => false);
            });
          }
          else{
            dialog(msg: "${_data['msg']}",
                isError: true,
                context: context);
            Future.delayed(Duration(seconds: 5)).then((value) {
              Navigator.of(context).pushAndRemoveUntil(
                  MaterialPageRoute(builder: (context) =>
                      ZpeMain()), (Route<dynamic> route) => false);
            });
          }
        }
      });


      // platform.setMethodCallHandler((call) async {
      //   if (call.method == 'sendDataToFlutter') {
      //
      //     Map receivedData = call.arguments;
      //     print("ARGS::${call.arguments}");
      //
      //     setState(() {
      //       receivedMessage = receivedData ?? {};
      //       print("STATUS::${int.parse(receivedMessage['message']) > 0}");
      //       if (int.parse(receivedMessage['message']) > 0) {
      //         creditToWallet(receivedMessage['message']);
      //         print("U500::${receivedMessage['up500']}");
      //         print("U200::${receivedMessage['up200']}");
      //         print("U100::${receivedMessage['up100']}");
      //         updateSP();
      //       }
      //       else {
      //         // creditToWallet("100");
      //         //toast("Something went Wrong!");
      //         dialog(msg: "Something Went Wrong!", isError: true, context: context);
      //       }
      //     });
      //
      //   }
      //
      // });
    });

    // platform.setMethodCallHandler((call) async {
    //   print(call.method);
    //   print(call.arguments);
    //   if (call.method == 'cardWD') {
    //     print("CALLWD TRIGGEREED");
    //     var receivedData = call.arguments;
    //     print("RCVD::${receivedMessage}");
    //     setState(() {
    //       receivedMessage = receivedData ?? [];
    //       print("STATUS::${receivedMessage}");
    //       if(receivedMessage['TRANS_STATUS']==true)
    //       {
    //         dialog(msg: "Your Balance is : ${(receivedMessage['BALANCE_AMOUNT'].toInt()).toString()}", isError: false, context: context);
    //         // toast("Transaction Success");
    //         String cardNo=receivedMessage['CARD_NAME'];
    //         sendBeSMS(phone, receivedMessage['BALANCE_AMOUNT'].toInt().toString(),cardNo);
    //
    //
    //         // Navigator.push(context, MaterialPageRoute(builder: (context)=>SuccessfulTransactionPage(amt: "0",txnId: "0",)));
    //       }
    //       else {
    //         // creditToWallet("100");
    //         // toast("Something went Wrong!");
    //         dialog(msg: "Something went Wrong!", isError: true, context: context);
    //       }
    //     });
    //
    //   }
    // });
    // platform.setMethodCallHandler((call) async {
    //   print(call.method);
    //   print(call.arguments);
    //   if (call.method == 'sendAtmDataToFlutter') {
    //     print("CALLWD1 TRIGGEREED");
    //     var receivedData = call.arguments;
    //     receivedMessage=receivedData??{};
    //     print("RCVD::${receivedMessage}");
    //     setState(() {
    //       receivedMessage = receivedData ?? [];
    //       print("STATUS::${receivedMessage}");
    //       if(receivedMessage['status']=="true") {
    //         dialog(msg: "Your Available Balance is ${receivedMessage['bal']}", isError: false, context: context);
    //         // toast("Transaction Success");
    //         // if (isMobile) {
    //         //   // creditToWallet(amount);
    //         // }
    //         // else {
    //         //   DispenseHelper dispenseHelper = DispenseHelper();
    //         //   // dispenseHelper.dispense((receivedMessage['TRANS_AMOUNT'].toInt()).toString());
    //         //   dispenseHelper.dispense(amount);
    //         //   Navigator.push(context, MaterialPageRoute(builder: (context) =>
    //         //       SuccessfulTransactionPage(
    //         //         amt: amount, txnId: refId, txnType: "CARDWD",)));
    //         // }
    //       }
    //       else {
    //         // creditToWallet("100");
    //         // toast("Something went Wrong!");
    //         dialog(msg: "Something went Wrong!\n${receivedMessage['msg']}", isError: true, context: context);
    //       }
    //     });
    //   }
    // });

  }
  Socket? _clientSocket;

  Future<void> updateSP()
  async {
    SharedPreferences prefs = await SharedPreferences.getInstance();
    print("OLD500:$tot500||NEW500${receivedMessage['up500']}");
    print("OLD200:$tot200||NEW200${receivedMessage['up200']}");
    print("OLD100:$tot100||NEW100${receivedMessage['up100']}");
    print("OLDTOT:$tot100||NEWTOT${receivedMessage['upTot']}");
    prefs.setInt('tot500', tot500+int.parse(receivedMessage['up500']));
    prefs.setInt('tot200', tot200+int.parse(receivedMessage['up200']));
    prefs.setInt('tot100', tot100+int.parse(receivedMessage['up100']));
    prefs.setInt('tot100', tot100+int.parse(receivedMessage['up100']));
  }

  Future<void> getBal() async {
    Map<String, dynamic> balData = await apiHandler.getBalance(sesToken);
    print(balData);
    setState(() {
      print(balData['user_balance']);
      bal = balData['user_balance']['balance_main'];
    });
  }

  Future<void> getMATMInfo() async {
    Map<String, dynamic> matmData = await apiHandler.getBalance(sesToken);
    print(matmData);
    setState(() {
      // print(matmData['merchant_id']);
      // bal = matmData['merchant_id']['merchant_id'];
      merchant_id=matmData['merchant_id'];
      merchant_pin=matmData['merchant_pin'];
      super_merchant_id=matmData['super_merchant_id'];

      print("$merchant_id::$merchant_pin::$super_merchant_id");
    });
  }


  String phone = "";
  String sesToken = "";
  String rId = "";
  String cmpin = "";
  String paxIp = "";
  double bal = 0.0;
  double rBal = 0.0;
  int acTot = 0;
  int tot500 = 0;
  int tot200 = 0;
  int tot100 = 0;
  String merchant_id = "";
  String merchant_pin = "";
  String super_merchant_id = "";


  Future<void> getPhone() async {
    SharedPreferences prefs = await SharedPreferences.getInstance();
    String? stringValue = prefs.getString(
        'phone'); // Replace 'your_key' with your SharedPreferences key
    String? stringValue1 = prefs.getString(
        'sessionId')??""; // Replace 'your_key' with your SharedPreferences key
    double? doubleValue = prefs.getDouble(
        'retailer_balance'); // Replace 'your_key' with your SharedPreferences key
    int intValue = prefs.getInt(
        'acTotal')??0;

    int intValue1 = prefs.getInt(
        'tot500')??0;
    int intValue2 = prefs.getInt(
        'tot200')??0;
    int intValue3 = prefs.getInt(
        'tot100')??0;

    String stringValue2 = prefs.getString(
        'rId')??"";
    String stringValue3 = prefs.getString(
        'cardMPin')??"";
    String stringValue4 = prefs.getString(
        'paxIp')??"";


    setState(() {
      phone = stringValue!;
      sesToken = stringValue1!;
      rBal=doubleValue!;
      acTot=intValue!;
      tot500=intValue1!;
      tot200=intValue2!;
      tot100=intValue3!;
      rId=stringValue2;
      cmpin=stringValue3;
      paxIp=stringValue4;
    });

    print('Retrieved String: $phone');
    print('Retrieved String: $sesToken');
    print('Retrieved Double: $rBal');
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

                Icon(Icons.home_outlined,size: isMobile?20:40,),
                SizedBox(width: 8.0),
                Text(L10n.translate('Back to Home'),style: TextStyle(fontWeight: FontWeight.bold, fontSize: isMobile?18:30),),
              ],
            ),
          )
        ],
      ),

      body: Center(
        child: Container(
          decoration: BoxDecoration(
            image: DecorationImage(
              image: AssetImage('assets/images/new_ui/main_bg.png',),
              fit: BoxFit.cover,
            ),
          ),

          child: Row(
            children: [

              Expanded(
                child: Image.asset(
                    "assets/images/new_ui/zpe_new_atm_logo.png", height: isMobile?200:200, fit: BoxFit.contain),
              ),


              Expanded(
                child: Column(
                  mainAxisAlignment: MainAxisAlignment.center,
                  children: [
                    Row(
                      mainAxisAlignment: MainAxisAlignment.center,
                      children: [
                        Expanded(
                          child: Padding(
                            padding: isMobile?EdgeInsets.only(right: 5,left: 5):EdgeInsets.only(right: 20,left: 20),
                            child: Material(
                              color: Colors.transparent,
                              child: InkWell(
                                splashColor: Colors.orange.withOpacity(0.5), // Customize splash color
                                highlightColor: Colors.orange.withOpacity(0.2), // Customize highlight color
                                borderRadius: BorderRadius.circular(50.0), // Match with the Card's borderRadius
                                onTap: () {
                                  print("CASH DEPOSIT");
                                  // if(rBal>5000) {
                                    if(isMobile){

                                      Navigator.push(context,
                                          MaterialPageRoute(builder: (context) => CardWithdraw(isMobile:isMobile, isPax: widget.isPax,)));


                                    }else {
                                      // _openAcceptActivity();
                                      Navigator.push(context,
                                          MaterialPageRoute(builder: (context) => CardWithdraw(isMobile:isMobile,isPax: widget.isPax,
                                          )));
                                    }
                                  // }
                                  // else{
                                  //   // toast("Retailer Wallet Balance less than 5000");
                                  //   dialog(msg: "Retailer Wallet Balance less than 5000", isError: true, context: context);
                                  // }
                                },
                                child: Padding(
                                  padding: isMobile?EdgeInsets.only(right: 10,left: 10):EdgeInsets.only(right: 20,left: 20),
                                  child: Container(
                                    height: isMobile?100:100,
                                    width: isMobile?80:40,
                                    child: Card(
                                      color: Colors.white,
                                      shape: RoundedRectangleBorder(
                                        borderRadius: BorderRadius.circular(
                                            50.0), // Adjust the value as needed
                                      ),
                                      elevation: 4, // Adjust the shadow if needed
                                      child: Padding(
                                        padding: const EdgeInsets.all(20.0),
                                        child: Row(
                                          crossAxisAlignment: CrossAxisAlignment.center,
                                          mainAxisAlignment: MainAxisAlignment.start,
                                          children: [
                                            // Left side: Image
                                            // Container(
                                            //   width: isMobile?50:80,
                                            //   height: isMobile?50:80,
                                            //   decoration: BoxDecoration(
                                            //
                                            //     image: DecorationImage(
                                            //       image: AssetImage(
                                            //           'assets/images/new_ui/card.png'), // Replace with your image path
                                            //
                                            //     ),
                                            //   ),
                                            // ),


                                            // Add spacing between image and text
                                            // Right side: Text
                                            Expanded(
                                              child: Text(
                                                L10n.translate('Withdrawal'),
                                                style: TextStyle(
                                                  color: AppColors.primaryColor,
                                                    fontSize: isMobile?12:15,
                                                    fontWeight: FontWeight.bold
                                                ),
                                              ),
                                            ),
                                            Expanded(child: Icon(Icons.credit_card,size: isMobile?25:50,color: AppColors.primaryColor,)),
                                          ],
                                        ),
                                      ),
                                    ),
                                  ),
                                ),
                              ),
                            ),
                          ),
                        ),
                        Expanded(
                          child: Padding(
                            padding: isMobile?EdgeInsets.only(right: 5,left: 5):EdgeInsets.only(right: 20,left: 20),
                            child: Material(
                              color: Colors.transparent,
                              child: InkWell(
                                splashColor: Colors.orange.withOpacity(0.5), // Customize splash color
                                highlightColor: Colors.orange.withOpacity(0.2), // Customize highlight color
                                borderRadius: BorderRadius.circular(50.0), // Match with the Card's borderRadius

                                onTap: () async {
                                  print("CASH WITHDRAW");
                                  // _launchAppBAndPerformAction("0");
                                  // _openMatmActivity("0");
                                  // balEnq();
                                  if(widget.isPax){
                                    var random = Random();
                                    int randomNumber = random.nextInt(10000000);
                                    print("RETID:${rId}");
                                    startAtm("0", rId, "0", "ZPE${randomNumber}","pax");
                                  }else {
                                    SharedPreferences prefs = await SharedPreferences.getInstance();
                                    String? selectedOption = prefs.getString('selected_option') ?? 'Morefun'; // Default to PAX

                                    print("SELDEV::$selectedOption");
                                    if(selectedOption=='Wiseasy') {
                                      balEnqISU();
                                    }else{
                                      var random = Random();
                                      int randomNumber = random.nextInt(10000000);
                                      print("RETID:${rId}");
                                      startAtm("0", rId, "0", "ZPE${randomNumber}",'morefun');

                                    }
                                  }
                                  // Navigator.push(context,
                                  //     MaterialPageRoute(builder: (context) => WalWithdraw(isMobile:isMobile)));
                                },
                                child: Padding(
                                  padding: isMobile?EdgeInsets.only(right: 10,left: 10):EdgeInsets.only(right: 20,left: 20),
                                  child: Container(
                                    height: isMobile?100:100,
                                    width: isMobile?80:40,
                                    child: Card(
                                      color: Colors.white,
                                      shape: RoundedRectangleBorder(
                                        borderRadius: BorderRadius.circular(
                                            50.0), // Adjust the value as needed
                                      ),
                                      elevation: 4, // Adjust the shadow if needed
                                      child: Padding(
                                        padding: const EdgeInsets.all(10.0),
                                        child: Row(
                                          crossAxisAlignment: CrossAxisAlignment.center,
                                          mainAxisAlignment: MainAxisAlignment.start,
                                          children: [
                                            // Left side: Image
                                            // Container(
                                            //   width: isMobile?50:80,
                                            //   height: isMobile?50:80,
                                            //   decoration: BoxDecoration(
                                            //
                                            //     image: DecorationImage(
                                            //       image: AssetImage(
                                            //           'assets/images/new_ui/card.png'), // Replace with your image path
                                            //
                                            //     ),
                                            //   ),
                                            // ),
                                            Expanded(child: Icon(Icons.edit_note_sharp,size: isMobile?25:50,color: AppColors.primaryColor,)),

                                            // Add spacing between image and text
                                            // Right side: Text
                                            Expanded(
                                              child: Text(
                                                L10n.translate('Balance Enq'),
                                                style: TextStyle(
                                                    color: AppColors.primaryColor,
                                                    fontSize: isMobile?12:15,
                                                    fontWeight: FontWeight.bold
                                                ),
                                              ),
                                            ),
                                          ],
                                        ),
                                      ),
                                    ),
                                  ),
                                ),
                              ),
                            ),
                          ),
                        ),

                      ],
                    ),
                    Row(

                        children: [
                          Expanded(
                            child: Padding(
                              padding: isMobile?EdgeInsets.only(right: 5,left: 5):EdgeInsets.only(right: 20,left: 20),
                              child: InkWell(
                                onTap: () {
                                  print("CASH WITHDRAW");
                                  // Navigator.push(context, MaterialPageRoute(
                                  //     builder: (context) => BeneficiaryPage()));
                                },
                                child: Padding(
                                  padding: isMobile?EdgeInsets.only(right: 10,left: 10):EdgeInsets.only(right: 20,left: 20),
                                  child: Container(
                                    height: isMobile?100:100,
                                    width: isMobile?80:40,
                                    child: Card(
                                      color: Colors.white,
                                      shape: RoundedRectangleBorder(
                                        borderRadius: BorderRadius.circular(
                                            50.0), // Adjust the value as needed
                                      ),
                                      elevation: 4, // Adjust the shadow if needed
                                      child: Padding(
                                        padding: const EdgeInsets.all(10.0),
                                        child: Row(
                                          crossAxisAlignment: CrossAxisAlignment.center,
                                          mainAxisAlignment: MainAxisAlignment.start,
                                          children: [
                                            // Left side: Image
                                            // Container(
                                            //   width: isMobile?50:80,
                                            //   height: isMobile?50:80,
                                            //   decoration: BoxDecoration(
                                            //
                                            //     image: DecorationImage(
                                            //       image: AssetImage(
                                            //           'assets/images/new_ui/card.png'), // Replace with your image path
                                            //
                                            //     ),
                                            //   ),
                                            // ),
                                            // Add spacing between image and text
                                            // Right side: Text

                                            Expanded(
                                              child: Text(
                                                L10n.translate('Mini Stmt'),
                                                style: TextStyle(
                                                    color: AppColors.primaryColor,
                                                    fontSize: isMobile?12:15,
                                                    fontWeight: FontWeight.bold
                                                ),
                                              ),
                                            ),
                                            Expanded(child: Icon(Icons.description,size: isMobile?25:50,color: AppColors.primaryColor,)),
                                          ],
                                        ),
                                      ),
                                    ),
                                  ),
                                ),
                              ),
                            ),
                          ),
                          // SizedBox(width: isMobile?160:220,)
                          Expanded(
                            child: Padding(
                              padding: isMobile?EdgeInsets.only(right: 5,left: 5):EdgeInsets.only(right: 20,left: 20),
                              child: InkWell(
                                onTap: () {
                                  print("CASH WITHDRAW");
                                  // Navigator.push(context, MaterialPageRoute(
                                  //     builder: (context) => BeneficiaryPage()));
                                },
                                child: Padding(
                                  padding: isMobile?EdgeInsets.only(right: 10,left: 10):EdgeInsets.only(right: 20,left: 20),
                                  child: Container(
                                    height: isMobile?100:100,
                                    width: isMobile?80:40,
                                    child: Card(
                                      color: Colors.white,
                                      shape: RoundedRectangleBorder(
                                        borderRadius: BorderRadius.circular(
                                            50.0), // Adjust the value as needed
                                      ),
                                      elevation: 4, // Adjust the shadow if needed
                                      child: Padding(
                                        padding: const EdgeInsets.all(10.0),
                                        child: Row(
                                          crossAxisAlignment: CrossAxisAlignment.center,
                                          mainAxisAlignment: MainAxisAlignment.start,
                                          children: [
                                            // Left side: Image
                                            // Container(
                                            //   width: isMobile?50:80,
                                            //   height: isMobile?50:80,
                                            //   decoration: BoxDecoration(
                                            //
                                            //     image: DecorationImage(
                                            //       image: AssetImage(
                                            //           'assets/images/new_ui/card.png'), // Replace with your image path
                                            //
                                            //     ),
                                            //   ),
                                            // ),
                                            // Add spacing between image and text
                                            // Right side: Text
                                            Expanded(child: Icon(Icons.credit_card,size: isMobile?25:50,color: AppColors.primaryColor,)),
                                            Expanded(
                                              child: Text(
                                                L10n.translate('POS'),
                                                style: TextStyle(
                                                    color: AppColors.primaryColor,
                                                    fontSize: isMobile?12:15,
                                                    fontWeight: FontWeight.bold
                                                ),
                                              ),
                                            ),
                                          ],
                                        ),
                                      ),
                                    ),
                                  ),
                                ),
                              ),
                            ),
                          ),
                        ]
                    ),

                  ],
                ),
              ),

            ],
          ),
        ),
      ),

    );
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
      final player = AudioPlayer();
      await player.play(AssetSource("audio/en/card_ins.mp3"));
      final String result = await platform.invokeMethod('launchAppBAndPerformAction',{'amt': amt,'action':"BE"});
      print(result); // Handle response from App B
      Future.delayed(Duration(milliseconds: 10000)).then((value) async {
        await player.play(AssetSource("audio/en/card_pin.mp3"));
      });


    } on PlatformException catch (e) {
      print("Failed to launch App B: '${e.message}'.");
    }
  }

  Future<void> _openAcceptActivity() async {
    try {
      int lAmt=acTot-2000;
      final String result = await platform.invokeMethod('openAcceptActivity',{'lAmt': lAmt});

      print('Received message from AcceptActivity: $result');
    } on PlatformException catch (e) {
      print('Error: ${e.message}');
    }
  }



  Future<void> creditToWallet(String amt) async {
    print("CREDITING TO WALLET");
    // Map<String, dynamic> crData = await apiHandler.amountDepositRequest(
    //     mobile: phone,
    //     ipAddress: "0.0.0.0",
    //     amount: amt,
    //     debit: 0,
    //     remark: "Amount Added",
    //     userId: "DAY0565961");

    Map<String, dynamic> crData = await apiHandler.depositAmountInit(
        sesToken, amt);

    print(crData);

    if (crData['status'] == true) {
      Map<String, dynamic> crValData = await apiHandler.depositAmountValidate(
          sesToken, amt, "122333", crData['requestid']);
      print(crValData);

      setState(() {
        bal = crValData['user_balance']['balance_main'];
      });

      print(crData);
      if (crValData["status"] == true) {
        Navigator.push(context, MaterialPageRoute(
            builder: (context) => SuccessfulTransactionPage(amt:amt,txnId: "0000",txnType: "",isWalTxn:false,wBal: "",)));
      }
    }
    else {
      // toast("Something Went Wrong!");
      dialog(msg: "Something Went Wrong!", isError: true, context: context);
    }
  }

  Future<void> balEnq() async {
    // try {
    //   print("MATMCALL");
    //   final String result = await platform.invokeMethod('openMatmActivity',{'amt': amt});
    //   print('Received message from MATMActivity: $result');
    // } on PlatformException catch (e) {
    //   print('Error: ${e.message}');
    // }
    try{

      print("MATMCALL");
      final String result = await platform.invokeMethod('openMatmBActivity',{'amt': "0",'retId':rId,'cmpin':cmpin});
      print('Received message from MATMActivity: $result');
    } on PlatformException catch (e) {
      print('Error: ${e.message}');
    }
  }
  Future<void> balEnqISU() async {
    var random = Random();
    int randomNumber = random.nextInt(10000000);
    sendData("0", rId, "0", "ZPE$randomNumber");
  }

  Future<void> startAtm(String type,String rId,String amt,String txnId,String dev)
  async {
    try{
      print("MATMCALL");
      final String result = await platform.invokeMethod('openMatmActivity',{'type': type,'retId':rId,'amt':amt,'txnId':txnId,'dev':dev});
      print('Received message from MATMActivity: $result');
    } on PlatformException catch (e) {
      print('Error: ${e.message}');
    }
  }



  Future<void> sendData(String type,String rId,String amt,String txnId)
  async {
    Map<String,dynamic> atmData={
      "amount":amt,
      "rId":rId,
      "type":type,
      "txnId":txnId
    };
    showLoadingDialog(context:context,onCancel: cancelTxn);
    // {"amount":"0","rId":"ZRT3324867","type":"0","txnId":"ZPE2896ahjsgf8967"}

    // String response = atmData.toString();
    // _clientSocket!.write(response);
    // _clientSocket!.flush();

    _socket!.write(atmData.toString());
    // await _socket!.flush();
    // await _socket!.close();
    _socket!.listen((List<int> data) {
      // Decode the byte list
      String decodedData = utf8.decoder.convert(data);
      print('Received from Server: $decodedData');

      try {
        List<String> keyValuePairs = decodedData.replaceAll("{", "").replaceAll(
            "}", "").split(", ");

        Map<String, dynamic> _data = {};
        for (String pair in keyValuePairs) {
          List<String> keyValue = pair.split(": ");
          _data[keyValue[0]] = keyValue[1];
        }

        // var _data=jsonEncode(decodedData);
        // startAtm(_data['type'], _data['rId'], _data['amount'], _data['txnId']);
        if(_data['tType']=='balance'){
          dialog(msg: "Your Available Balance is ${_data['bAmt']}", isError: false, context: context);
          Future.delayed(Duration(seconds: 5)).then((value) {

            Navigator.of(context).pushAndRemoveUntil(MaterialPageRoute(builder: (context) =>
                ZpeMain()), (Route<dynamic> route) => false);
          });
        }
        else{
          dialog(msg: "${_data['msg']}",
              isError: true,
              context: context);
          Future.delayed(Duration(seconds: 5)).then((value) {
            Navigator.of(context).pushAndRemoveUntil(
                MaterialPageRoute(builder: (context) =>
                    ZpeMain()), (Route<dynamic> route) => false);
          });
        }
      }catch(e){
        print("INVALID DATA${e.toString()}");
      }

    });
  }

  Socket? _socket;
  Future<void> connect(String ip) async {
    try {
      //PAX IP
      // Connect to the slerver
      // Socket socket = await Socket.connect('192.168.0.156', 12345);
      Socket socket = await Socket.connect('$ip', 12345);
      // Send data to the server
      _socket=socket;
      String dataToSend = "{}";
      socket.write(dataToSend);
      // await socket.flush();
      // await socket.close();
      print('Data sent to server.');

      // socket.listen((List<int> data) {
      //   String decodedData = utf8.decoder.convert(data);
      //   print('Received from Server: $decodedData');
      // });
    } catch (e) {
      print('Error: $e');
    }
  }

  void cancelTxn(){
    print("CANCELREQ");
    Navigator.pop(context);
  }
  Future<void> send()
  async {
    String dataToSend = "{}";
    _socket!.write(dataToSend);
  }

}
