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
import 'package:zpe_kiosk/views/aadhaarno.dart';
import 'package:zpe_kiosk/views/aepsWd.dart';
import 'package:zpe_kiosk/views/card_wd.dart';
import 'package:zpe_kiosk/views/txnSuccess.dart';
import 'package:zpe_kiosk/views/walToBank.dart';
import 'package:zpe_kiosk/views/wal_wd.dart';
import 'package:zpe_kiosk/views/wall_dep_mob.dart';
import '../l10n/l10n.dart';

class AEPSScreen extends StatefulWidget {
  final bool isMobile;
  final bool isPax;
  // final String sessionToken;
  const AEPSScreen({super.key, required this.isMobile, required this.isPax});

  @override
  State<AEPSScreen> createState() => _AEPSScreenState();
}

class _AEPSScreenState extends State<AEPSScreen> {
  bool isMobile=false;
  bool isPax=false;

  static const platform = const MethodChannel('com.tech4lyf.zpe_kiosk');
  ApiHandler apiHandler = ApiHandler();
  Map receivedMessage = {}; // Variable to hold received message
  @override
  void initState() {
    // TODO: implement initState
    super.initState();
    getPhone().then((value) {
      print("PHONE::${phone}");
      getBal();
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
      // platform.setMethodCallHandler((call) async {
      //   if (call.method == 'sendDataToFlutter') {
      //
      //     Map receivedData = call.arguments;
      //     print("ARGS::${call.arguments}");
      //
      //     setState(() {
      //       receivedMessage = receivedData ?? {};
      //       print("transactionMode::${receivedMessage['transactionMode']}");
      //       if (receivedMessage['transactionMode']=="AEPS_BALANCE_ENQUIRY") {
      //         // creditToWallet(receivedMessage['message']);
      //         if (receivedMessage['status']=="SUCCESS") {
      //           dialog(msg: "Your Available Balance is ${receivedMessage['balance']}", isError: false, context: context);
      //           Future.delayed(Duration(seconds: 5)).then((value) {
      //
      //             Navigator.of(context).pushAndRemoveUntil(MaterialPageRoute(builder: (context) =>
      //                 ZpeMain()), (Route<dynamic> route) => false);
      //           });
      //         }
      //         else{
      //           dialog(msg: "Something Went Wrong!\nERROR:${receivedMessage['apiComment']}", isError: true, context: context);
      //
      //         }
      //         // print("U500::${receivedMessage['up500']}");
      //         // print("U200::${receivedMessage['up200']}");
      //         // print("U100::${receivedMessage['up100']}");
      //         // updateSP();
      //
      //       }
      //       else if (receivedMessage['transactionMode']=="AEPS_CASH_WITHDRAWAL") {
      //         if (receivedMessage['status']=="SUCCESS") {
      //
      //           Future.delayed(Duration(seconds: 5)).then((value) {
      //
      //             Navigator.of(context).pushAndRemoveUntil(MaterialPageRoute(builder: (context) =>
      //                 SuccessfulTransactionPage(amt: receivedMessage['status'], txnId: receivedMessage['apiTid'], txnType: "AEPS", isWalTxn: false, wBal: "0")), (Route<dynamic> route) => false);
      //           });
      //         }
      //         else{
      //           dialog(msg: "Something Went Wrong!\nERROR:${receivedMessage['apiComment']}", isError: true, context: context);
      //
      //         }
      //       }
      //       else {
      //         // creditToWallet("100");
      //         //toast("Something went Wrong!");
      //         dialog(msg: "Something Went Wrong!\nERROR:${receivedMessage['apiComment']}", isError: true, context: context);
      //       }
      //     });
      //
      //   }
      //
      // });
      // platform.setMethodCallHandler((call) async {
      //   if (call.method == 'sendDataToFlutter') {
      //
      //     Map receivedData = call.arguments;
      //     print("ARGS::${call.arguments}");
      //
      //     setState(() {
      //       receivedMessage = receivedData ?? {};
      //       print("transactionMode::${receivedMessage['transactionMode']}");
      //       if (receivedMessage['transactionMode']=="AEPS_BALANCE_ENQUIRY") {
      //         // creditToWallet(receivedMessage['message']);
      //         if (receivedMessage['status']=="SUCCESS") {
      //
      //           dialog(msg: "Your Available Balance is ${receivedMessage['balance']}", isError: false, context: context);
      //           Future.delayed(Duration(seconds: 5)).then((value) {
      //
      //             Navigator.of(context).pushAndRemoveUntil(MaterialPageRoute(builder: (context) =>
      //                 ZpeMain()), (Route<dynamic> route) => false);
      //           });
      //         }
      //         else{
      //           dialog(msg: "Something Went Wrong!\nERROR:${receivedMessage['apiComment']}", isError: true, context: context);
      //
      //         }
      //         // print("U500::${receivedMessage['up500']}");
      //         // print("U200::${receivedMessage['up200']}");
      //         // print("U100::${receivedMessage['up100']}");
      //         // updateSP();
      //
      //       }
      //       else if (receivedMessage['transactionMode']=="AEPS_CASH_WITHDRAWAL") {
      //         if (receivedMessage['status']=="SUCCESS") {
      //
      //           Future.delayed(Duration(seconds: 5)).then((value) {
      //
      //             Navigator.of(context).pushAndRemoveUntil(MaterialPageRoute(builder: (context) =>
      //                 SuccessfulTransactionPage(amt: receivedMessage['status'], txnId: receivedMessage['apiTid'], txnType: "AEPS", isWalTxn: false, wBal: "0")), (Route<dynamic> route) => false);
      //           });
      //         }
      //         else{
      //           dialog(msg: "Something Went Wrong!\nERROR:${receivedMessage['apiComment']}", isError: true, context: context);
      //
      //         }
      //       }
      //       else {
      //         // creditToWallet("100");
      //         //toast("Something went Wrong!");
      //         dialog(msg: "Something Went Wrong!\nERROR:${receivedMessage['apiComment']}", isError: true, context: context);
      //       }
      //     });
      //
      //   }
      //
      // });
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

      platform.setMethodCallHandler((call) async {
        if (call.method == 'sendDataToFlutter') {

          Map receivedData = call.arguments;
          print("ARGS::${call.arguments}");

          setState(() {
            receivedMessage = receivedData ?? {};
            print("transactionMode::${receivedMessage['transactionMode']}");
            if (receivedMessage['transactionMode']=="AEPS_BALANCE_ENQUIRY") {
              // creditToWallet(receivedMessage['message']);
              if (receivedMessage['status']=="SUCCESS") {

                dialog(msg: "Your Available Balance is ${receivedMessage['balance']}", isError: false, context: context);
                Future.delayed(Duration(seconds: 5)).then((value) {

                  Navigator.of(context).pushAndRemoveUntil(MaterialPageRoute(builder: (context) =>
                      ZpeMain()), (Route<dynamic> route) => false);
                });
              }
              else{
                dialog(msg: "Something Went Wrong!\nERROR:${receivedMessage['apiComment']}", isError: true, context: context);

              }
              // print("U500::${receivedMessage['up500']}");
              // print("U200::${receivedMessage['up200']}");
              // print("U100::${receivedMessage['up100']}");
              // updateSP();

            }
            else if (receivedMessage['transactionMode']=="AEPS_CASH_WITHDRAWAL") {
              if (receivedMessage['status']=="SUCCESS") {

                Future.delayed(Duration(seconds: 5)).then((value) {

                  Navigator.of(context).pushAndRemoveUntil(MaterialPageRoute(builder: (context) =>
                      SuccessfulTransactionPage(amt: receivedMessage['status'], txnId: receivedMessage['apiTid'], txnType: "AEPS", isWalTxn: false, wBal: "0")), (Route<dynamic> route) => false);
                });
              }
              else{
                dialog(msg: "Something Went Wrong!\nERROR:${receivedMessage['apiComment']}", isError: true, context: context);

              }
            }
            else {
              // creditToWallet("100");
              //toast("Something went Wrong!");
              dialog(msg: "Something Went Wrong!\nERROR:${receivedMessage['apiComment']}", isError: true, context: context);
            }
          });

        }

      });

    });



  }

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
      // bal = balData['user_balance']['balance_main']??0;
    });
  }


  String phone = "";
  String sesToken = "";
  String rId = "";
  double bal = 0.0;
  double rBal = 0.0;
  int acTot = 0;
  int tot500 = 0;
  int tot200 = 0;
  int tot100 = 0;


  Future<void> getPhone() async {
    SharedPreferences prefs = await SharedPreferences.getInstance();
    String? stringValue = prefs.getString(
        'phone'); // Replace 'your_key' with your SharedPreferences key
    String? stringValue1 = prefs.getString(
        'sessionId')??''; // Replace 'your_key' with your SharedPreferences key
    double? doubleValue = prefs.getDouble(
        'retailer_balance'); // Replace 'your_key' with your SharedPreferences key
    int intValue = prefs.getInt(
        'acTotal')??0;
    String stringValue2 = prefs.getString('rId') ?? "";

    int intValue1 = prefs.getInt(
        'tot500')??0;
    int intValue2 = prefs.getInt(
        'tot200')??0;
    int intValue3 = prefs.getInt(
        'tot100')??0;


    setState(() {
      phone = stringValue!;
      sesToken = stringValue1!;
      rId = stringValue2!;
      rBal=doubleValue!;
      acTot=intValue!;
      tot500=intValue1!;
      tot200=intValue2!;
      tot100=intValue3!;
    });

    print('Retrieved String: $phone');
    print('Retrieved String: $sesToken');
    print('Retrieved Double: $rBal');
  }

  @override
  Widget build(BuildContext context) {
    isMobile=widget.isMobile;
    isPax=widget.isPax;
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

      body: Container(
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
                  "assets/images/new_ui/zpe_new_atm_logo.png", height: isMobile?200:350, fit: BoxFit.fill),
            ),
            Expanded(
              child: Column(
                mainAxisAlignment: MainAxisAlignment.center,
                children: [
                  Row(
                    children: [
                      Expanded(
                        child: Material(
                          color: Colors.transparent,
                          child: InkWell(
                            onTap: () {
                              // print("CASH DEPOSIT");
                              // // if(rBal>5000) {
                              // if(isMobile){
                              //
                              //   print("AEPS WD");
                              //   Navigator.push(context, MaterialPageRoute(builder: (context)=>AadharNoScreen(isMobile: isMobile, sesToken: sesToken, isPax: isPax)));
                              //
                              //
                              //
                              // }else {
                              //   // _openAcceptActivity();
                              //
                              // }
                              print("CASH WITHDRAW");
                              _launchAppBAndPerformAction("","1",rId);
                              // }
                              // else{
                              //   // toast("Retailer Wallet Balance less than 5000");
                              //   dialog(msg: "Retailer Wallet Balance less than 5000", isError: true, context: context);
                              // }
                            },
                            splashColor: Colors.white.withOpacity(0.5), // Customize splash color
                            highlightColor: Colors.white.withOpacity(0.2), // Customize highlight color
                            borderRadius: BorderRadius.circular(50.0), // Match with the Card's borderRadius
                            child: Padding(
                              padding: isMobile
                                  ? EdgeInsets.only(right: 10, left: 10)
                                  : EdgeInsets.only(right: 20, left: 20),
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
                                    padding: const EdgeInsets.all(0.0),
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
                                        //           'assets/images/new_ui/fingerprint.png'), // Replace with your image path
                                        //
                                        //     ),
                                        //   ),
                                        // ),

                                        Expanded(child: Icon(Icons.payments,size: isMobile?50:50,color: AppColors.primaryColor,)),

                                        // Add spacing between image and text
                                        // Right side: Text
                                        Expanded(
                                          child: Text(
                                            'AEPS Withdrawal',
                                            style: TextStyle(
                                              color: AppColors.primaryColor,
                                                fontSize: isMobile?12:18,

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
                      Expanded(
                        child: Material(
                          color: Colors.transparent,
                          child: InkWell(
                            splashColor: Colors.white.withOpacity(0.5), // Customize splash color
                            highlightColor: Colors.white.withOpacity(0.2), // Customize highlight color
                            borderRadius: BorderRadius.circular(50.0), // Match with the Card's borderRadius
                            onTap: () {
                              print("CASH WITHDRAW");
                              _launchAppBAndPerformAction("","0",rId);
                              // Navigator.push(context,
                              //     MaterialPageRoute(builder: (context) => WalWithdraw(isMobile:isMobile)));
                            },
                            child: Padding(
                              padding: isMobile
                                  ? EdgeInsets.only(right: 10, left: 10)
                                  : EdgeInsets.only(right: 20, left: 20),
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
                                    padding: const EdgeInsets.all(0),
                                    child: Row(
                                      crossAxisAlignment: CrossAxisAlignment.center,
                                      mainAxisAlignment: MainAxisAlignment.start,
                                      children: [
                                        Expanded(child: Icon(Icons.edit_note_sharp,size: isMobile?25:50,color: AppColors.primaryColor,)),
                                        // Left side: Image
                                        // Container(
                                        //   width: isMobile?50:80,
                                        //   height: isMobile?50:80,
                                        //   decoration: BoxDecoration(
                                        //
                                        //     image: DecorationImage(
                                        //       image: AssetImage(
                                        //           'assets/images/new_ui/fingerprint.png'), // Replace with your image path
                                        //
                                        //     ),
                                        //   ),
                                        // ),
                                        // Add spacing between image and text
                                        // Right side: Text
                                        Expanded(
                                          child: Text(
                                            'Balance Enquiry',
                                            style: TextStyle(
                                                color: AppColors.primaryColor,
                                                fontSize: isMobile?12:18,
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
                    ],
                  ),

                ],
              ),
            ),

            // Row(
            //     mainAxisAlignment: MainAxisAlignment.center,
            //     children: [
            //       Padding(
            //         padding: isMobile?EdgeInsets.only(right: 5,left: 5):EdgeInsets.only(right: 20,left: 20),
            //         child: InkWell(
            //           onTap: () {
            //             print("CASH WITHDRAW");
            //             // Navigator.push(context, MaterialPageRoute(
            //             //     builder: (context) => BeneficiaryPage()));
            //           },
            //           child: Container(
            //             height: isMobile?160:220,
            //             width: isMobile?160:220,
            //             child: Card(
            //               color: Colors.white,
            //               shape: RoundedRectangleBorder(
            //                 borderRadius: BorderRadius.circular(
            //                     isMobile?20:50.0), // Adjust the value as needed
            //               ),
            //               elevation: 4, // Adjust the shadow if needed
            //               child: Padding(
            //                 padding: const EdgeInsets.all(20.0),
            //                 child: Column(
            //                   crossAxisAlignment: CrossAxisAlignment.center,
            //                   mainAxisAlignment: MainAxisAlignment.start,
            //                   children: [
            //                     // Left side: Image
            //                     Container(
            //                       width: isMobile?50:80,
            //                       height: isMobile?50:80,
            //                       decoration: BoxDecoration(
            //
            //                         image: DecorationImage(
            //                           image: AssetImage(
            //                               'assets/images/new_ui/card.png'), // Replace with your image path
            //
            //                         ),
            //                       ),
            //                     ),
            //                     SizedBox(width: 16),
            //                     // Add spacing between image and text
            //                     // Right side: Text
            //                     Text(
            //                       'Mini Statement',
            //                       style: TextStyle(
            //                           fontSize: isMobile?15:20,
            //                           fontWeight: FontWeight.bold
            //                       ),
            //                     ),
            //                   ],
            //                 ),
            //               ),
            //             ),
            //           ),
            //         ),
            //       ),
            //       SizedBox(width: isMobile?160:220,)
            //     ]
            // ),
          ],
        ),
      ),

    );
  }


  Future<void> _launchAppBAndPerformAction(String amt,String type,String rId) async {
    try {
      final player = AudioPlayer();
      // await player.play(AssetSource("audio/en/card_ins.mp3"));
      final String result = await platform.invokeMethod('openAepsActivity',{'amt': amt,'action':"$type",'rId':"$rId"});
      print(result); // Handle response from App B
      Future.delayed(Duration(milliseconds: 10000)).then((value) async {
        // await player.play(AssetSource("audio/en/card_pin.mp3"));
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
            builder: (context) => SuccessfulTransactionPage(amt:amt,txnId: "0000",txnType: "",wBal: "",isWalTxn: false,)));
      }
    }
    else {
      // toast("Something Went Wrong!");
      dialog(msg: "Something Went Wrong!", isError: true, context: context);
    }
  }
}
