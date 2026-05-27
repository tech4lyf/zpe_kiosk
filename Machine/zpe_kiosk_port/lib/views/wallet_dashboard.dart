import 'dart:async';
import 'dart:convert';
import 'dart:io';

import 'package:flutter/cupertino.dart';
import 'package:flutter/material.dart';
import 'package:flutter/services.dart';
import 'package:flutter/widgets.dart';
import 'package:shared_preferences/shared_preferences.dart';
import 'package:zpe_kiosk/constants/constants.dart';
import 'package:zpe_kiosk/helpers/EmbeddedHelper.dart';
import 'package:zpe_kiosk/helpers/apihandler.dart';
import 'package:zpe_kiosk/helpers/toast.dart';
import 'package:zpe_kiosk/main.dart';
import 'package:zpe_kiosk/views/register_remitter.dart';
import 'package:zpe_kiosk/views/txnSuccess.dart';
import 'package:zpe_kiosk/views/walToBank.dart';
import 'package:zpe_kiosk/views/wal_wd.dart';
import 'package:zpe_kiosk/views/wall_dep_mob.dart';
import 'package:zpe_kiosk/views/walletToBank.dart';
import 'package:zpe_kiosk/views/waltowalcheck.dart';
import '../l10n/l10n.dart';

class RemDetails{
  final String remitter_mobile;
  final String remitter_name;
  final String remitter_pincode;

  RemDetails({required this.remitter_mobile, required this.remitter_name, required this.remitter_pincode});
}

class BeneficiaryDetails {
  final String beneId;
  final String beneMobile;
  final String beneName;
  final String beneAccountNo;
  final String beneBankName;
  final String beneIfscCode;

  BeneficiaryDetails({
    required this.beneId,
    required this.beneMobile,
    required this.beneName,
    required this.beneAccountNo,
    required this.beneBankName,
    required this.beneIfscCode,
  });
}

class BeneficiaryList {
  final List<Beneficiary> beneficiaries;

  BeneficiaryList({required this.beneficiaries});

  factory BeneficiaryList.fromJson(List<dynamic> json) {
    List<Beneficiary> beneficiaries = json.map((e) => Beneficiary.fromJson(e)).toList();
    return BeneficiaryList(beneficiaries: beneficiaries);
  }

  List<Map<String, dynamic>> toJson() {
    return beneficiaries.map((e) => e.toJson()).toList();
  }
}

class Beneficiary {
  final String beneId;
  final String beneMobile;
  final String beneName;
  final String beneAccountNo;
  final String beneBankName;
  final String beneIfscCode;

  Beneficiary({
    required this.beneId,
    required this.beneMobile,
    required this.beneName,
    required this.beneAccountNo,
    required this.beneBankName,
    required this.beneIfscCode,
  });

  factory Beneficiary.fromJson(Map<String, dynamic> json) {
    return Beneficiary(
      beneId: json['bene_id'],
      beneMobile: json['bene_mobile'],
      beneName: json['bene_name'],
      beneAccountNo: json['bene_account_no'],
      beneBankName: json['bene_bank_name'],
      beneIfscCode: json['bene_ifsc_code'],
    );
  }

  Map<String, dynamic> toJson() {
    return {
      'bene_id': beneId,
      'bene_mobile': beneMobile,
      'bene_name': beneName,
      'bene_account_no': beneAccountNo,
      'bene_bank_name': beneBankName,
      'bene_ifsc_code': beneIfscCode,
    };
  }
}

class WalletDashboard extends StatefulWidget {
  final bool isMobile;
  final bool isPax;
  const WalletDashboard({super.key, required this.isMobile, required this.isPax});

  @override
  State<WalletDashboard> createState() => _WalletDashboardState();
}

class _WalletDashboardState extends State<WalletDashboard> {
  bool isMobile=false;

  late EmbeddedHelper embed;

  static const platform = const MethodChannel('com.tech4lyf.zpe_kiosk');
  ApiHandler apiHandler = ApiHandler();
  Map receivedMessage = {}; // Variable to hold received message
  @override
  void initState() {
    _connectToServer();
    embed=EmbeddedHelper(callback: (String fb) {
      print("FEEDBACK::$fb");
    });
    // TODO: implement initState
    super.initState();
    getPhone().then((value) {
      print("PHONE::${phone}");
      getBal();
      platform.setMethodCallHandler((call) async {
        if (call.method == 'sendDataToFlutter') {
          Map receivedData = call.arguments;
          print("ARGS::${call.arguments}");
          _connectToServer();
          Map<String,dynamic> _data={"cmd":"door2","data":"close"};

          embed.sendCmd("*F3RE#");
          setState(() {
            receivedMessage = receivedData ?? {};
            print("STATUS::${int.parse(receivedMessage['message']) > 0}");
            if (int.parse(receivedMessage['message']) > 0) {
              String _msg=jsonEncode(_data);
              _sendMessage(_msg);
              creditToWallet(receivedMessage['message']);
              print("U500::${receivedMessage['up500']}");
              print("U200::${receivedMessage['up200']}");
              print("U100::${receivedMessage['up100']}");
              updateSP();
            }
            else {
              // creditToWallet("100");
              //toast("Something went Wrong!");

              String _msg=jsonEncode(_data);
              Future.delayed(Duration(seconds: 5)).then((value) => _sendMessage(_msg));
              if(_socket!=null){
                _socket?.destroy();
                _streamController.close();
              }
              dialog(msg: "Something Went Wrong!", isError: true, context: context);

            }
          });
        }

      });
    });
  }

  Future<void> updateSP()
  async {
    Map<String,dynamic> _data={"cmd":"door2","data":"close"};
    embed.sendCmd("*F3RE#");
    String _msg=jsonEncode(_data);
    Future.delayed(Duration(seconds: 5)).then((value) => _sendMessage(_msg));

    SharedPreferences prefs = await SharedPreferences.getInstance();
    print("OLD500:$tot500||NEW500${receivedMessage['up500']}");
    print("OLD200:$tot200||NEW200${receivedMessage['up200']}");
    print("OLD100:$tot100||NEW100${receivedMessage['up100']}");
    print("OLDTOT:$tot100||NEWTOT${receivedMessage['upTot']}");
    prefs.setInt('tot500', tot500+int.parse(receivedMessage['up500']));
    prefs.setInt('tot200', tot200+int.parse(receivedMessage['up200']));
    prefs.setInt('tot100', tot100+int.parse(receivedMessage['up100']));
    prefs.setInt('acTotal', acTot+int.parse(receivedMessage['upTot']));
  }

  Future<void> getBal() async {
    Map<String, dynamic> balData = await apiHandler.getBalance(sesToken);
    print(balData);
    setState(() {
      print(balData['user_balance']);
      bal = balData['user_balance']['balance_main'];
    });
  }


  String phone = "";
  String sesToken = "";
  double bal = 0.0;
  double rBal = 0.0;
  int acTot = 0;
  int tot500 = 0;
  int tot200 = 0;
  int tot100 = 0;
  bool walletDepositSwitch = true;


  Future<void> getPhone() async {
    SharedPreferences prefs = await SharedPreferences.getInstance();
    String? stringValue = prefs.getString(
        'phone'); // Replace 'your_key' with your SharedPreferences key
    String? stringValue1 = prefs.getString(
        'sessionId'); // Replace 'your_key' with your SharedPreferences key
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

    bool boolValue1 = prefs.getBool(
        'walletDepositSwitch')??true;




    setState(() {
      phone = stringValue!;
      sesToken = stringValue1!;
      rBal=doubleValue!;
      acTot=intValue!;
      tot500=intValue1!;
      tot200=intValue2!;
      tot100=intValue3!;
      walletDepositSwitch=boolValue1;
    });

    print('Retrieved String: $phone');
    print('Retrieved String: $sesToken');
    print('Retrieved Double: $rBal');
    print('Retrieved Bool: $walletDepositSwitch');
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



  @override
  Widget build(BuildContext context) {
    isMobile=widget.isMobile;
    return Scaffold(
      appBar: AppBar(
        backgroundColor: AppColors.primaryColor,
        actions: <Widget>[

          // Text(receivedMessage),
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
                Icon(Icons.home_outlined,color: Colors.white,size: isMobile?20:40,),
                SizedBox(width: 8.0),
                Text(L10n.translate('Back to Home'),style: TextStyle(fontWeight: FontWeight.bold,color: Colors.white, fontSize: isMobile?18:30)),
              ],
            ),
          ),
          Padding(
            padding: const EdgeInsets.only(right: 16.0),
            child: InkWell(
              onTap: () {
                // Perform action when the custom image is tapped
                // For example, you can navigate to another screen or trigger a function.
                print('Custom image tapped!');
                getBal();
              },
              child: Row(
                  children: [
                  //   Image.asset(
                  //   'assets/images/zpe_mbag.png',
                  //   // Replace this with your image path
                  //   width: 50, // Set width as per your image size
                  //   height: 50, // Set height as per your image size
                  // ),
                    Icon(Icons.wallet_outlined,color: Colors.white,size: isMobile?20:40,),
                    SizedBox(width: 10,),
                    Text("₹ ${bal}", style: TextStyle(color: Colors.white,fontSize: isMobile?18:40))
                  ]
              ),
            ),
          ),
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
                    "assets/images/new_ui/zpe_new_atm_logo.png", height: isMobile?200:400, fit: BoxFit.contain),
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
                                splashColor: Colors.white.withOpacity(0.5), // Customize splash color
                                highlightColor: Colors.white.withOpacity(0.2), // Customize highlight color
                                borderRadius: BorderRadius.circular(50.0), // Match with the Card's borderRadius
                                  onTap: walletDepositSwitch==false?() {
                                    print('Retrieved Bool: $walletDepositSwitch');

                                  print("CASH DEPOSIT");
                                  if(rBal>5000) {
                                    if(isMobile){
                                      Navigator.push(context,
                                          MaterialPageRoute(builder: (context) => WalDepMob(isMobile:isMobile,sesToken:sesToken, isPax: widget.isPax, balance: '$bal',)));
                                    }else {
                                      Map<String,dynamic> _data={"cmd":"door2","data":"open"};
                                      embed.sendCmd("*F3FR#");
                                      String _msg=jsonEncode(_data);
                                      _sendMessage(_msg);
                                      _openAcceptActivity();
                                      _socket?.destroy();
                                      _streamController.close();
                                    }
                                  }
                                  else{
                                    // toast("Retailer Wallet Balance less than 5000");
                                    dialog(msg: L10n.translate("Retailer Wallet Balance less than 5000"), isError: true, context: context);
                                  }
                                }:(){
                                  dialog(msg: L10n.translate(L10n.translate("Wallet Deposit Disabled")), isError: true, context: context);
                                  },
                                child: Padding(
                                  padding: isMobile
                                      ? EdgeInsets.only(right: 10, left: 10)
                                      : EdgeInsets.only(right: 20, left: 20),
                                  child: Container(
                                    height: isMobile?100:100,
                                    width: isMobile?80:40,
                                    child: Card(
                                      color: Colors.orange,
                                      shape: RoundedRectangleBorder(
                                        borderRadius: BorderRadius.circular(50.0), // Adjust the value as needed
                                      ),
                                      elevation: 4, // Adjust the shadow if needed
                                      child: Padding(
                                        padding: const EdgeInsets.all(16.0),
                                        child: Row(
                                          crossAxisAlignment: CrossAxisAlignment.center,
                                          mainAxisAlignment: MainAxisAlignment.center,
                                          children: [
                                            // Left side: Image
                                            Container(
                                              // width: isMobile?50:80,
                                              // height: isMobile?50:80,
                                              // decoration: BoxDecoration(
                                              //
                                              //   image: DecorationImage(
                                              //     image: AssetImage('assets/images/new_ui/login.png'), // Replace with your image path
                                              //     fit: BoxFit.fill,
                                              //   ),
                                              // ),

                                            ),

                                            // SizedBox(width: 15), // Add spacing between image and text
                                            // Right side: Text
                                            Expanded(
                                              child: Align(
                                                alignment: Alignment.centerRight,
                                                child: Text(
                                                  textAlign: TextAlign.right,
                                                  L10n.translate('Wallet Deposit'),
                                                  style: TextStyle(
                                                      color: Colors.white,
                                                      fontSize: isMobile?12:20,
                                                      fontWeight: FontWeight.bold
                                                  ),
                                                ),
                                              ),
                                            ),
                                            Expanded(child: Icon(Icons.wallet,size:  isMobile?50:50,color: Colors.white,)),
                                          ],
                                        ),
                                      ),
                                    ),
                                  ),
                                )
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
                                splashColor: Colors.white.withOpacity(0.5), // Customize splash color
                                highlightColor: Colors.white.withOpacity(0.2), // Customize highlight color
                                borderRadius: BorderRadius.circular(50.0), // Match with the Card's borderRadius
                                onTap: () {
                                  if(_socket!=null){
                                    _socket?.destroy();
                                    _streamController.close();
                                  }
                                  print("CASH WITHDRAW");
                                  Navigator.push(context,
                                      MaterialPageRoute(builder: (context) => WalWithdraw(isMobile:isMobile, isPax: widget.isPax, balance: '$bal',)));
                                },
                                child: Padding(
                                  padding: isMobile
                                      ? EdgeInsets.only(right: 10, left: 10)
                                      : EdgeInsets.only(right: 20, left: 20),
                                  child: Container(
                                    height: isMobile?100:100,
                                    width: isMobile?80:40,
                                    child: Card(
                                      color: Colors.orange,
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
                                            //           'assets/images/new_ui/wallet_wd.png'), // Replace with your image path
                                            //
                                            //     ),
                                            //   ),
                                            // ),
                                            // SizedBox(width: 16),
                                            Expanded(child: Icon(Icons.payments_rounded,size:  isMobile?50:50,color: Colors.white,)),
                                            // Add spacing between image and text
                                            // Right side: Text
                                            Expanded(
                                              child: Text(
                                                L10n.translate('Wallet Withdraw'),
                                                style: TextStyle(
                                                  color: Colors.white,
                                                    fontSize: isMobile?12:20,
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
                        ),],
                    ),
                    SizedBox(height: 50,),
                    Row(
                        mainAxisAlignment: MainAxisAlignment.center,
                        children: [
                          Expanded(
                            child: Padding(
                              padding: isMobile?EdgeInsets.only(right: 5,left: 5):EdgeInsets.only(right: 20,left: 20),
                              child: InkWell(
                                onTap: () {
                                  print("CASH WITHDRAW");
                                  // Navigator.push(context, MaterialPageRoute(
                                  //     builder: (context) => BeneficiaryPage()));
                                  checkRemitter(phone);
                                },
                                child: Padding(
                                  padding: isMobile
                                      ? EdgeInsets.only(right: 10, left: 10)
                                      : EdgeInsets.only(right: 20, left: 20),
                                  child: Container(
                                    height: isMobile?100:100,
                                    width: isMobile?80:40,
                                    child: Card(
                                      color: Colors.orange,
                                      shape: RoundedRectangleBorder(
                                        borderRadius: BorderRadius.circular(50.0), // Adjust the value as needed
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
                                            //           'assets/images/new_ui/wallet_tobank.png'), // Replace with your image path
                                            //
                                            //     ),
                                            //   ),
                                            // ),

                                            // Add spacing between image and text
                                            // Right side: Text
                                            Expanded(
                                              child: Align(
                                                alignment: Alignment.centerLeft,
                                                child: Text(
                                                  textAlign: TextAlign.right,
                                                  L10n.translate('Bank Transfer'),
                                                  style: TextStyle(
                                                      color: Colors.white,
                                                      fontSize: isMobile?12:20,
                                                      fontWeight: FontWeight.bold
                                                  ),
                                                ),
                                              ),
                                            ),
                                            Expanded(child: Icon(Icons.account_balance_outlined,size:  isMobile?50:50,color: Colors.white,)),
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
                            child: Padding(
                              padding: isMobile?EdgeInsets.only(right: 5,left: 5):EdgeInsets.only(right: 20,left: 20),
                              child: Material(
                                color: Colors.transparent,
                                child: InkWell(
                                  onTap: () {
                                    print("CASH WITHDRAW");
                                    Navigator.push(context, MaterialPageRoute(
                                        builder: (context) => WaltoWalScreen(isMobile: isMobile,isPax:widget.isPax, balance: '$bal',)));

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
                                        color: Colors.orange,
                                        shape: RoundedRectangleBorder(
                                          borderRadius: BorderRadius.circular(50.0), // Adjust the value as needed
                                        ),
                                        elevation: 4, // Adjust the shadow if needed
                                        child: Padding(
                                          padding: const EdgeInsets.all(16.0),
                                          child: Row(
                                            crossAxisAlignment: CrossAxisAlignment.center,
                                            mainAxisAlignment: MainAxisAlignment.center,
                                            children: [
                                              // Left side: Image
                                              Container(
                                                // width: isMobile?50:80,
                                                // height: isMobile?50:80,
                                                // decoration: BoxDecoration(
                                                //
                                                //   image: DecorationImage(
                                                //     image: AssetImage('assets/images/new_ui/login.png'), // Replace with your image path
                                                //     fit: BoxFit.fill,
                                                //   ),
                                                // ),

                                              ),
                                              Expanded(child: Icon(Icons.sync,size: isMobile?50:50,color: Colors.white,)),
                                              // SizedBox(width: 15), // Add spacing between image and text
                                              // Right side: Text
                                              Expanded(
                                                child: Align(
                                                  alignment: Alignment.centerLeft,
                                                  child: Text(
                                                    L10n.translate('Wallet to Wallet'),
                                                    style: TextStyle(
                                                        color: Colors.white,
                                                        fontSize: isMobile?12:20,
                                                        fontWeight: FontWeight.bold
                                                    ),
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

  Future<void> _openAcceptActivity() async {
    try {
      int lAmt=2000-acTot;
      final String result = await platform.invokeMethod('openAcceptActivity',{'lAmt': lAmt});
      print('Received message from AcceptActivity: $result');
    } on PlatformException catch (e) {
      print('Error: ${e.message}');
    }
  }


  Future<void> checkRemitter(String phone)
  async {
    Map<String, dynamic> remData = await apiHandler.checkRemitter(phone,sesToken);
    print(remData);

    if(remData['is_register']==true)
      {
        toast("Remitter found!");
        Navigator.push(context, MaterialPageRoute(
            builder: (context) => WalToBankScreen(remDetails: remData["remitter_details"],beneficiaryList: remData["bene_list"],sesToken: sesToken,isMobile:widget.isMobile,isPax:widget.isPax, balance: '$bal',)));

      }
    else
      {
        proceedDialog(msg: L10n.translate('Please regiter your Remitter Account'), title: "Remitter not found", isError: true, context: context, onTap: (){
          Navigator.push(context,
              MaterialPageRoute(builder: (context) => RegisterRemitterScreen(isMobile:isMobile,sesToken:sesToken,mobile: phone,isPax:widget.isPax,)));
        });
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
      _socket?.destroy();
      _streamController.close();
      if (crValData["status"] == true) {
        _showAlertDialog(context,amt);

      }
    }
    else {
      if(_socket!=null){
        _socket?.destroy();
        _streamController.close();
      }
      // toast("Something Went Wrong!");
      dialog(msg: "Something Went Wrong!", isError: true, context: context);
    }
  }

  void _showAlertDialog(BuildContext context,String amt) {
    // Set up the buttons
    Widget noButton = ElevatedButton(
      style: ElevatedButton.styleFrom(
        backgroundColor: Colors.green, // Green button
      ),
      child: Text("No",
        style: TextStyle(color: Colors.white), // White text

      ),
      onPressed: () {
        Navigator.of(context).pop(); // Close the dialog
        Navigator.push(context, MaterialPageRoute(
            builder: (context) => SuccessfulTransactionPage(amt:amt,txnId: "",txnType: "",isWalTxn:true,wBal: "",)));
      },
    );
    Widget yesButton = ElevatedButton(
      style: ElevatedButton.styleFrom(
        backgroundColor: Colors.green, // Green button
      ),
      child: Text("Yes",
        style: TextStyle(color: Colors.white),
      ),
      onPressed: () {
        // Perform your action here
        Navigator.of(context).pop(); // Close the dialog
        // triggerAnotherMethod(amt); // Call the method when user clicks Yes
        checkRemitter(phone);
      },
    );

    // Set up the AlertDialog with CircularProgressIndicator
    AlertDialog alert = AlertDialog(
      backgroundColor: AppColors.orange,
      title: Text("Do you want to transfer money to beneficiary?",style: TextStyle(color: Colors.white),),
      content: Row(
        children: [
          CircularProgressIndicator(),
          SizedBox(width: 20),
          Text("Please wait...",style: TextStyle(color: Colors.white),)
        ],
      ),
      actions: [
        noButton,
        yesButton,
      ],
    );

    // Show the dialog
    showDialog(
      context: context,
      builder: (BuildContext context) {
        // Dismiss the dialog automatically after 10 seconds
        Future.delayed(Duration(seconds: 10), () {
          Navigator.of(context).pop(); // Close the dialog
          triggerAnotherMethod(amt); // Call the method automatically after 10 seconds
        });
        return alert;
      },
    );
  }

  // Example method that will be triggered after 10 seconds
  void triggerAnotherMethod(String amt) {
    print("Another method triggered after 10 seconds.");
    // You can replace this print statement with your desired method
    Navigator.push(context, MaterialPageRoute(
        builder: (context) => SuccessfulTransactionPage(amt:amt,txnId: "",txnType: "",isWalTxn:true,wBal: "",)));
  }

  @override
  void dispose() {
    // TODO: implement dispose
    super.dispose();
    _socket?.destroy();
    _streamController.close();
  }
}
