import 'dart:async';
import 'dart:convert';
import 'dart:io';
import 'dart:math';

import 'package:flutter/cupertino.dart';
import 'package:flutter/material.dart';
import 'package:flutter/services.dart';
import 'package:flutter/widgets.dart';
import 'package:qr_flutter/qr_flutter.dart';
import 'package:shared_preferences/shared_preferences.dart';
import 'package:zpe_kiosk/constants/constants.dart';
import 'package:zpe_kiosk/helpers/EmbeddedHelper.dart';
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

class CardWithdraw extends StatefulWidget {
  final bool isMobile;
  final bool isPax;
  const CardWithdraw({super.key, required this.isMobile, required this.isPax});

  @override
  State<CardWithdraw> createState() => _CardWithdrawState();
}

class _CardWithdrawState extends State<CardWithdraw> {
  static const platform = const MethodChannel('com.tech4lyf.zpe_kiosk');
  ApiHandler apiHandler = ApiHandler();
  String amount = '';
  int upperDenomination=0;
  int lowerDenomination=0;
  String url = '';
  String phone = "";
  String sesToken="";
  String tId="";
  int avBal=0;
  bool isMobile=false;
  late EmbeddedHelper embed;


  String rId = "";
  String cmpin = "";
  String paxIp = "";

  TextEditingController amtCon = TextEditingController();
  bool isQrImg = false;
  var receivedMessage = {}; // Variable to hold received message

  @override
  void initState() {
    // TODO: implement initState

    super.initState();

    embed=EmbeddedHelper(callback: (String fb) {
      print("FEEDBACK::$fb");
    });
    // connect(paxIp);
    // platform.setMethodCallHandler((call) async {
    //
    //   if (call.method == 'sendAtmDataToFlutter') {
    //     Map receivedData = call.arguments;
    //     print("ARGS::${call.arguments}");
    //     setState(() {
    //       receivedMessage = receivedData ?? {};
    //       print("STATUS::${int.parse(receivedMessage['message']) > 0}");
    //       if (int.parse(receivedMessage['message']) > 0) {
    //         // creditToWallet(receivedMessage['message']);
    //         // print("U500::${receivedMessage['up500']}");
    //         // print("U200::${receivedMessage['up200']}");
    //         // print("U100::${receivedMessage['up100']}");
    //         // updateSP();
    //
    //       }
    //       else {
    //         // creditToWallet("100");
    //         //toast("Something went Wrong!");
    //         dialog(msg: "Something Went Wrong!", isError: true, context: context);
    //       }
    //     });
    //   }
    //
    // });
    getPhone();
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
            // toast("Transaction Success");
            if (isMobile) {
              // creditToWallet(amount);
            }
            else {
              DispenseHelper dispenseHelper=DispenseHelper(callback: (String fb){
                print("DISPFB::$fb");
                if(fb!="31"){
                  dialog(msg: getErrorFromCode(fb), isError: true, context: context);
                }
                else{
                  Navigator.push(context, MaterialPageRoute(builder: (context) =>
                      SuccessfulTransactionPage(
                        amt: amount, txnId: refId, txnType: "CARDWD",isWalTxn:false,wBal: "",)));
                }
              });
              // dispenseHelper.dispense((receivedMessage['TRANS_AMOUNT'].toInt()).toString());
              doorCmd(amount);
              Future.delayed(Duration(seconds: 2)).then((value) {
                // dispenseHelper.dispense(amount);

                dispenseHelper.dispense(amount).then((value){
                  print("VALUE::$value");
                  if(value=="DISPENSESUCCESS") {
                    Navigator.push(context, MaterialPageRoute(builder: (context) =>
                        SuccessfulTransactionPage(amt: amount,
                          txnId: "",
                          txnType: "Withdraw/Wallet",
                          isWalTxn: true,
                          wBal: "",)));
                  }
                  else{

                  }

                });
              });
            }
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
        if(_data['tType']=='cash'){
        if(_data['flag']=='success') {
          if (isMobile) {
            // creditToWallet(amount);
            Navigator.push(context, MaterialPageRoute(builder: (context) =>
                SuccessfulTransactionPage(
                  amt: amount, txnId: refId, txnType: "CARDWD",isWalTxn:false,wBal: "",)));
          }
          else {
            DispenseHelper dispenseHelper=DispenseHelper(callback: (String fb){

            });
            // dispenseHelper.dispense((receivedMessage['TRANS_AMOUNT'].toInt()).toString());
            doorCmd(amount);
            Future.delayed(Duration(seconds: 2)).then((value) {
              dispenseHelper.dispense(amount).then((value){
                print("VALUE::$value");
                if(value=="DISPENSESUCCESS") {
                  Navigator.push(context, MaterialPageRoute(builder: (context) =>
                      SuccessfulTransactionPage(amt: amount,
                        txnId: "",
                        txnType: "Withdraw/Wallet",
                        isWalTxn: true,
                        wBal: "",)));
                }
                else{

                }

              });

            });
            Navigator.push(context, MaterialPageRoute(builder: (context) =>
                SuccessfulTransactionPage(
                  amt: amount, txnId: refId, txnType: "CARDWD",isWalTxn:false,wBal: "",)));
          }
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
      }
    });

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

      });

      print(crData);
      if (crValData["status"] == true) {
        Navigator.push(context, MaterialPageRoute(
            builder: (context) => SuccessfulTransactionPage(amt:amt,txnId: tId,txnType: "Withdrawal/Card",isWalTxn: false,
                wBal:"",)));
      }
    }
    else {
      // toast("Something Went Wrong!");
      dialog(msg: "Something Went Wrong!", isError: true, context: context);
    }
  }


  @override
  Widget build(BuildContext context) {
    isMobile=widget.isMobile;
    return Scaffold(
      appBar: AppBar(
        automaticallyImplyLeading: false,
        backgroundColor: Colors.transparent,
        actions: [
          IconButton(onPressed: (){
            embed.sendCmd("*F1AA#");
          }, icon: Icon(Icons.lock)),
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
                mainAxisAlignment: MainAxisAlignment.center,
                crossAxisAlignment: CrossAxisAlignment.center,
                children: [
                  Expanded(child:
                  Column(
                    mainAxisAlignment: MainAxisAlignment.start,
                    crossAxisAlignment: CrossAxisAlignment.center,
                    children: [

                      Icon(Icons.credit_card,size: 200,color: Colors.white,),
                      SizedBox(height: 20,),
                    ],
                  )),
                 // Image.asset(
                 //      "assets/images/new_ui/card.png", height: 200, fit: BoxFit.fill),

                  Expanded(
                    child: Column(
                      children: [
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
                                SharedPreferences prefs = await SharedPreferences.getInstance();
                                String? selectedOption = prefs.getString('selected_option') ?? 'Morefun'; // Default to PAX

                                print("SELDEV2::$selectedOption");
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
                                      print("AMTCHECK");
                                      // toast('$amount is a round-off of 100'); // If the remainder is 0, it's a round-off
                                      // startTxn();
                                      // _openMatmActivity(amount);
                                      if (isMobile) {
                                        // _launchAppBAndPerformAction(amount);
                                        print("TAKE:$amount");
                                        // _openMatmActivity(amount);
                                        if (widget.isPax) {
                                          var random = Random();
                                          int randomNumber = random.nextInt(
                                              10000000);
                                          print("RETID:${rId}");
                                          var resp = apiHandler.getMatmTid(
                                              sesToken, amount, phone).then((
                                              value) {
                                            setState(() {
                                              tId = value['trans_id'];
                                            });
                                            startAtm("1", rId, amount, tId,selectedOption);
                                          });
                                        } else {
                                          if(selectedOption=='Wiseasy') {
                                            _openISUMatmActivity(amount);
                                          }
                                          else{
                                            var random = Random();
                                            int randomNumber = random.nextInt(10000000);
                                            print("RETID:${rId}");
                                            startAtm("1", rId, amount, "ZPE${randomNumber}",'morefun');
                                          }
                                        }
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
                                          print("TAKE $amount");
                                          // _openMatmActivity(amount);
                                          if (widget.isPax) {
                                            var random = Random();
                                            int randomNumber = random.nextInt(
                                                10000000);
                                            print("RETID:${rId}");
                                            var resp = apiHandler.getMatmTid(
                                                sesToken, amount, phone).then((
                                                value) {
                                              setState(() {
                                                tId = value['trans_id'];
                                              });
                                              startAtm("1", rId, amount, tId,selectedOption);
                                            });
                                          } else {
                                            if(selectedOption=='Wiseasy') {
                                              _openISUMatmActivity(amount);
                                            }
                                            else{
                                              var random = Random();
                                              int randomNumber = random.nextInt(10000000);
                                              print("RETID:${rId}");
                                              startAtm("1", rId, amount, "ZPE${randomNumber}",'morefun');
                                            }
                                          }
                                        }
                                      }
                                    } else {
                                      // toast('$amount is not a round-off of 100');
                                      dialog(
                                          msg: "$amount is not a round-off of 100",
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
                                SharedPreferences prefs = await SharedPreferences.getInstance();
                                String? selectedOption = prefs.getString('selected_option') ?? 'Morefun'; // Default to PAX

                                print("SELDEV1::$selectedOption");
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
                                        // _openMatmActivity(amount);
                                        if (widget.isPax) {
                                          var random = Random();
                                          int randomNumber = random.nextInt(
                                              10000000);
                                          print("RETID:${rId}");
                                          var resp = apiHandler.getMatmTid(
                                              sesToken, amount, phone).then((
                                              value) {
                                            setState(() {
                                              tId = value['trans_id'];
                                            });
                                            startAtm("1", rId, amount, tId,selectedOption);
                                          });
                                        } else {
                                          if(selectedOption=='Wiseasy') {
                                            _openISUMatmActivity(amount);
                                          }
                                          else{
                                            var random = Random();
                                            int randomNumber = random.nextInt(10000000);
                                            print("RETID:${rId}");
                                            startAtm("1", rId, amount, "ZPE${randomNumber}",'morefun');
                                          }
                                        }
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
                                          print("TAKE:$amount");
                                          // _openMatmActivity(amount);
                                          if (widget.isPax) {
                                            var random = Random();
                                            int randomNumber = random.nextInt(
                                                10000000);
                                            print("RETID:${rId}");
                                            var resp = apiHandler.getMatmTid(
                                                sesToken, amount, phone).then((
                                                value) {
                                              setState(() {
                                                tId = value['trans_id'];
                                              });
                                              startAtm("1", rId, amount, tId,selectedOption);
                                            });
                                          } else {
                                            if(selectedOption=='Wiseasy') {
                                              _openISUMatmActivity(amount);
                                            }
                                            else{
                                              var random = Random();
                                              int randomNumber = random.nextInt(10000000);
                                              print("RETID:${rId}");
                                              startAtm("1", rId, amount, "ZPE${randomNumber}",'morefun');
                                            }
                                          }
                                        }
                                      }
                                    } else {
                                      // toast('$amount is not a round-off of 100');
                                      dialog(
                                          msg: "$amount is not a round-off of 100",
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
                            print("Amount1:${amtCon.text}");
                          },
                        ),
                      ],
                    ),
                  ),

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

  void doorCmd(String amt){
    int amt1 = int.parse(amt);

    int upp_denomination = 500;
    int low_denomination = 100;

    int num2 = amt1 ~/ upp_denomination;
    int upcount1 = num2 ~/ 10;
    int upcount2 = num2 % 10;
    int num3 = amt1 % upp_denomination ~/ low_denomination;

    int xCount=num2+num3;
    if(xCount<10) {
      print("BELOW 10");
      // embed.sendCmd("*F20${xCount}#");
      embed.sendCmd("*F20${xCount}#");
      // embed.sendCmd("*F1AA#");

      Future.delayed(Duration(seconds: 1)).then((value){
        embed.sendCmd("*F2ST#");
      });

    }
    else{
      print("ABOVE 10");
      embed.sendCmd("*F2${xCount}#");
      Future.delayed(Duration(seconds: 1)).then((value){
        embed.sendCmd("*F2ST#");
      });

    }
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

  Future<void> _openMatmActivity(String _amt) async {
    // try {
    //   print("MATMCALL");
    //   final String result = await platform.invokeMethod('openMatmActivity',{'amt': amt});
    //   print('Received message from MATMActivity: $result');
    // } on PlatformException catch (e) {
    //   print('Error: ${e.message}');
    // }
    try{
      String amt=_amt;
      print("MATMCALL");
      // final String result = await platform.invokeMethod('openMatmActivity',{'amt': amt});
      final String result = await platform.invokeMethod('openMatmActivity',{'amt': amt,'retId':rId,'cmpin':cmpin});
      print('Received message from MATMActivity: $result');
    } on PlatformException catch (e) {
      print('Error: ${e.message}');
    }
  }
  void _openISUMatmActivity(String _amt){

      var random = Random();
      int randomNumber = random.nextInt(10000000);
    // apiHandler.getMatmTid(sesToken, _amt, phone).then((value){
    //   setState(() {
    //     tId=value['trans_id'];
    //   });
      sendData("1", rId, _amt, "ZPE$randomNumber");
      doorCmd(_amt);
    // });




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

  // Future<void> startAtm(String type,String rId,String amt,String txnId)
  // async {
  //   try{
  //     print("MATMCALL");
  //     final String result = await platform.invokeMethod('openMatmActivity',{'type': type,'retId':rId,'amt':amt,'txnId':txnId});
  //     print('Received message from MATMActivity: $result');
  //   } on PlatformException catch (e) {
  //     print('Error: ${e.message}');
  //   }
  // }
  Socket? _socket;
  Future<void> connect(String ip) async {
    try {
      //PAX IP
      // Connect to the server
      // Socket socket = await Socket.connect('192.168.0.156', 12345);
      print("PAXIP::$ip");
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


  Future<void> sendData(String type,String rId,String amt,String txnId)
  async {
    Map<String,dynamic> atmData={
      "amount":amt,
      "rId":rId,
      "type":type,
      "txnId":txnId
    };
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
          if(_data['flag']=='success') {
            dialog(msg: "Your Available Balance is ${_data['bAmt']}",
                isError: false,
                context: context);
            Future.delayed(Duration(seconds: 5)).then((value) {
              Navigator.of(context).pushAndRemoveUntil(
                  MaterialPageRoute(builder: (context) =>
                      ZpeMain()), (Route<dynamic> route) => false);
            });
          }
          else{
            dialog(msg: "${_data['msg ']}",
                isError: true,
                context: context);
            Future.delayed(Duration(seconds: 5)).then((value) {
              Navigator.of(context).pushAndRemoveUntil(
                  MaterialPageRoute(builder: (context) =>
                      ZpeMain()), (Route<dynamic> route) => false);
            });
          }
        }
        else if(_data['tType']=='cash'){
          if(_data['flag']=='success') {
            if (isMobile) {
              // creditToWallet(amount);
            }
            else {
              DispenseHelper dispenseHelper=DispenseHelper(callback: (String fb){

              });
              // dispenseHelper.dispense((receivedMessage['TRANS_AMOUNT'].toInt()).toString());
              doorCmd(amount);
              Future.delayed(Duration(seconds: 2)).then((value) {
                dispenseHelper.dispense(amt).then((value){
                  print("VALUE::$value");
                  if(value=="DISPENSESUCCESS") {
                    Navigator.push(context, MaterialPageRoute(builder: (context) =>
                        SuccessfulTransactionPage(amt: amt,
                          txnId: "",
                          txnType: "Withdraw/Wallet",
                          isWalTxn: true,
                          wBal: "",)));
                  }
                  else{

                  }

                });

              });
              Navigator.push(context, MaterialPageRoute(builder: (context) =>
                  SuccessfulTransactionPage(
                    amt: amount, txnId: refId, txnType: "CARDWD",isWalTxn: false,wBal: "",)));
            }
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
      }catch(e){
        print("INVALID DATA${e.toString()}");
      }

    });
  }


  Future<void> _launchAppBAndPerformAction(String amt) async {
    try {
      final String result = await platform.invokeMethod('launchAppBAndPerformAction',{'amt': amt,'action':"CW"});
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
    // String? stringValue1 = prefs.getString('sessionId'); // Replace 'your_key' with your SharedPreferences key
    int? intVal = prefs.getInt('total')??0; // Replace 'your_key' with your SharedPreferences key
    upperDenomination = prefs.getInt('upperDen') ?? 0; // Provide a default value if key is not present
    lowerDenomination = prefs.getInt('lowerDen') ?? 0; // Provide a default value if key is not present
    String stringValue2 = prefs.getString(
        'rId')??"";
    String stringValue3 = prefs.getString(
        'cardMPin')??"";
    String stringValue4 = prefs.getString(
        'paxIp')??"";
    setState(() {
      phone = stringValue!;
      // sesToken = stringValue1!;
      avBal = intVal!;

      rId=stringValue2;
      cmpin=stringValue3;
      paxIp=stringValue4;
      connect(paxIp);
    });

    print('Retrieved String: $phone');
    print('Retrieved String: $sesToken');
    print('Retrieved String: $avBal');
    print('Retrieved String: $avBal');
    print('Retrieved String: $avBal');
    print('Retrieved String IP: $paxIp');

  }
}
