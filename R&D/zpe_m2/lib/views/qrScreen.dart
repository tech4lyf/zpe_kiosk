import 'dart:async';
import 'dart:convert';
import 'dart:typed_data';

import 'package:cached_memory_image/cached_memory_image.dart';
import 'package:cached_memory_image/provider/cached_memory_image_provider.dart';
import 'package:flutter/material.dart';
import 'package:qr_flutter/qr_flutter.dart';
import 'package:shared_preferences/shared_preferences.dart';
import 'package:zpe_kiosk/constants/constants.dart';
import 'package:zpe_kiosk/helpers/apihandler.dart';
import 'package:zpe_kiosk/helpers/dispenser.dart';
import 'package:zpe_kiosk/helpers/toast.dart';
import 'package:zpe_kiosk/main.dart';
import 'package:zpe_kiosk/views/txnSuccess.dart';
import 'package:zpe_kiosk/widgets/ciw.dart';
import 'package:zpe_kiosk/widgets/num_pads.dart';
import 'package:zpe_kiosk/widgets/num_pads_mob.dart';

class QRScreen extends StatefulWidget {
  final String sessionToken;
  final int mpin;
  final bool isMobile;
  const QRScreen({super.key, required this.sessionToken, required this.mpin, required this.isMobile});

  @override
  State<QRScreen> createState() => _QRScreenState();
}

class _QRScreenState extends State<QRScreen> {
  ApiHandler apiHandler = ApiHandler();
  String amount = '';
  int _amount=0;
  int sAmount = 0;
  String url = '';
  String qr_base64="";
  bool isClick=false;

  TextEditingController amtCon = TextEditingController();
  bool isQrImg = false;
  int total=0;
  Uint8List bytes=Uint8List(0);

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

bool isMobile=false;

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
                SizedBox(height: 300,),
                isQrImg == false ? Card(
                  child: Image.asset(
                      "assets/images/new_ui/qr_scan.png", height: 200, fit: BoxFit.fill),
                ) :
                Card(
                  // child: QrImageView(
                  //   data: url,
                  //   version: QrVersions.auto,
                  //   size: 200.0,
                  // ),
                  child: Image.memory(
                      base64Decode(qr_base64),
                    height: 300,
                    width: 300,
                  ),

                ),
                SizedBox(height: 20,),
                Padding(
                  padding: isMobile?EdgeInsets.only(left: 10,right: 10):EdgeInsets.only(left: 150,right: 150),
                  child: Column(
                      children: [
                        isQrImg?Text("Service Charges: Rs. $sAmount",style: TextStyle(
                          color: Colors.white

                        ),):SizedBox(),
                        isQrImg?Text("${int.parse(amount)}",style: TextStyle(

                            fontSize: 40,
                            color: Colors.white
                        ),):TextField(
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
                isQrImg?
                Column(
                  children: [
                    Center(
                    child: Container(
                      width: 500,
                      decoration: BoxDecoration(
                        color: Colors.white,
                        borderRadius: BorderRadius.circular(15.0),
                      ),
                      padding: EdgeInsets.all(10.0),
                      child: DataTable(
                        columns: [
                          DataColumn(label: Text('Transaction Value (Rupees)',style: TextStyle(fontSize: 20),)),
                          DataColumn(label: Text('User Charges',style: TextStyle(fontSize: 20),)),
                        ],
                        rows: [
                          DataRow(cells: [
                            DataCell(Text('0 - 100',style: TextStyle(fontSize: 20),)),
                            DataCell(Text('Rs. 2',style: TextStyle(fontSize: 20),)),
                          ]),
                          DataRow(cells: [
                            DataCell(Text('200 - 500',style: TextStyle(fontSize: 20),)),
                            DataCell(Text('Rs. 5',style: TextStyle(fontSize: 20),)),
                          ]),
                          DataRow(cells: [
                            DataCell(Text('600 - 1000',style: TextStyle(fontSize: 20),)),
                            DataCell(Text('Rs. 7',style: TextStyle(fontSize: 20),)),
                          ]),
                          DataRow(cells: [
                            DataCell(Text('1100 - 2000',style: TextStyle(fontSize: 20),)),
                            DataCell(Text('Rs. 10',style: TextStyle(fontSize: 20),)),
                          ]),
                          DataRow(cells: [
                            DataCell(Text('2100 - 5000',style: TextStyle(fontSize: 20),)),
                            DataCell(Text('Rs. 17',style: TextStyle(fontSize: 20),)),
                          ]),
                          DataRow(cells: [
                            DataCell(Text('5100 - 10000',style: TextStyle(fontSize: 20),)),
                            DataCell(Text('Rs. 17',style: TextStyle(fontSize: 20),)),
                          ]),
                        ],
                      ),
                    ),
                  ),
                    isMobile?SizedBox():SizedBox(height: 1000,)

                  ],
                )
                    :
                Column(
                  children:[
                isMobile?
                NumPadMob(
                  backgroundColor: Colors.transparent,
                  onTap: (val) {
                    isClick=!isClick;
                    if (val == 99) {
                      if (amount.isNotEmpty) {
                        setState(() {
                          amount = amount.substring(0, amount.length - 1);
                        });
                      }
                    }
                    else if (val == 101) {
                      if (amount.isNotEmpty) {
                        if (int.parse(amount) < 100 || int.parse(amount) > 10000) {
                          dialog(
                            msg:"Amount should be greater than 100 & lesser than 5000 ",
                            isError:true,
                            context:context

                          );
                        }
                        else {
                          if (int.parse(amount) % 100 == 0) {
                            // toast('$amount is a round-off of 100'); // If the remainder is 0, it's a round-off
                           if(isMobile){

                             if(int.parse(amount)>=0 && int.parse(amount)<=100)
                               {
                                 setState(() {
                                   sAmount=2;
                                 });

                               }
                             else if(int.parse(amount)>=200 && int.parse(amount)<=500)
                             {
                               setState(() {
                                 sAmount=5;

                               });
                             }
                             else if(int.parse(amount)>=600 && int.parse(amount)<=1000)
                             {
                               sAmount=7;
                             }
                             else if(int.parse(amount)>=1100 && int.parse(amount)<=5000)
                             {
                               sAmount=10;
                             }
                             print("TARRIF $sAmount");

                             startTxn();
                           }
                           else {
                             if (total > int.parse(amount)) {
                               startTxn();
                             }
                             else {
                               // toast(
                               //     "Machine has not Money to Dispense. Contact Retailer.");

                               dialog(msg: "Machine has not Money to Dispense. Contact Retailer.", isError: true, context: context);
                             }
                           }
                          } else {
                          //   // toast('$amount is not a round-off of 100');
                            dialog(msg:'$amount is not a round-off of 100',isError: true, context: context);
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

                  isClicked: isClick,
                  backgroundColor: Colors.transparent,
                  onTap: (val) {
                    isClick=!isClick;
                    if (val == 99) {
                      if (amount.isNotEmpty) {
                        setState(() {
                          amount = amount.substring(0, amount.length - 1);
                        });
                      }
                    }
                    else if (val == 101) {
                      if (amount.isNotEmpty) {
                        if (int.parse(amount) < 100 || int.parse(amount) > 10000) {
                          dialog(
                              msg:"Amount should be greater than 100 & lesser than 10000 ",
                              isError:true,
                              context:context

                          );
                        }
                        else {
                          // if (int.parse(amount) % 100 == 0) {
                            // toast('$amount is a round-off of 100'); // If the remainder is 0, it's a round-off
                            if(total>int.parse(amount)){

                            sAmount=getUserCharges(int.parse(amount));
                            print("TARRIF:$sAmount");
                            int amt=int.parse(amount)+sAmount;
                            amount=amt.toString();

                              startTxn();
                            }
                            else{
                              // toast("Machine has not Money to Dispense. Contact Retailer.");
                              dialog(
                                  msg:"Machine has not Money to Dispense. Contact Retailer.",
                                  isError:true,
                                  context:context

                              );
                            }
                          // } else {
                          //   // toast('$amount is not a round-off of 100');
                          //   dialog(msg:'$amount is not a round-off of 100',isError: true, context: context);
                          // }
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
                    isMobile?SizedBox():SizedBox(height: 300,)

                  ])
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

  Image imageFromBase64String(String base64String) {
    return Image.memory(base64Decode(base64String));
  }

  Uint8List dataFromBase64String(String base64String) {
    return base64Decode(base64String);
  }

  String base64String(Uint8List data) {
    return base64Encode(data);
  }

  String refId = "";

  Future<void> startTxn() async {
    Map<String, dynamic> transactionResult = await apiHandler.makeQrTransaction(
        double.parse(amount)-sAmount, widget.sessionToken,widget.mpin);
    // Map<String, dynamic> responseResult = transactionResult['upi_qr'];

    print(transactionResult);
    print(qr_base64);
    // Handle the transaction result
    if (transactionResult["status"] == true) {
      // Transaction successful
      print('QR Transaction successful.');

      setState(() {
        isQrImg = true;
        //upi://pay?pa=npspl@icici&pn=NadanPay&tr=" + refId + "&am=" +gstamt + "&cu=INR&mc=5411
        // url = "upi://pay?pa=npspl@icici&pn=Zpe&tr=" + responseResult['refId'] +
        //     "&am=" + "1" + "&cu=INR&mc=5411";
        // print(url);
        refId=transactionResult['trans_id'];
        qr_base64 = transactionResult['upi_qr'];
        final commaIndex = qr_base64.indexOf(',');
        final cleanBase64String = commaIndex != -1 ? qr_base64.substring(commaIndex + 1) : base64String;
        print("CBS:$cleanBase64String");
        qr_base64=cleanBase64String.toString();
        // bytes=base64Decode(qr_base64);
        // refId = responseResult['refId'];
        print(transactionResult['trans_id']);
        startListen(transactionResult['trans_id']);
      });
      // Handle success scenario, update UI, etc.
    } else {
      // Transaction failed
      print('QR Transaction failed.');
      dialog(msg: transactionResult['status_desc'], isError: true, context: context);
      // Handle failure scenario, show error message, etc.
    }
  }

  late Timer _timer;

  void startListen(String ref) {
    const Duration interval = Duration(seconds: 1); // Interval to check the status, change as needed

    _timer = Timer.periodic(interval, (Timer timer) {
      checkTransactionStatus(ref,widget.sessionToken);
    });
  }
  void stopListen() {
    if (_timer != null) {
      _timer.cancel(); // Cancel the timer if it's not null
    }
  }

  int getUserCharges(int transactionValue) {
    if (transactionValue >= 0 && transactionValue <= 100) {
      return 2;
    } else if (transactionValue >= 200 && transactionValue <= 500) {
      return 5;
    } else if (transactionValue >= 600 && transactionValue <= 1000) {
      return 7;
    } else if (transactionValue >= 1100 && transactionValue <= 2000) {
      return 10;
    } else if (transactionValue >= 2100 && transactionValue <= 5000) {
      return 17;
    } else if (transactionValue >= 5100 && transactionValue <= 10000) {
      return 17;
    } else {
      // Default value or handle other cases
      return 0;
    }
  }

  @override
  void dispose() {
    // TODO: implement dispose
    super.dispose();
    stopListen();

  }

  void checkTransactionStatus(String refId,String sesId) async {
    try {
      Map<String, dynamic> transactionStatus = await apiHandler.checkTransaction(refId,sesId);

      print("TXNSTAT:${transactionStatus}");

      if(transactionStatus['trans_status']=="SUCCESS")
        {
          print("TXN SUCCESS");
          _timer.cancel();
          DispenseHelper dispenseHelper=DispenseHelper();
          dispenseHelper.dispense(amount);
          Navigator.push(context, MaterialPageRoute(builder: (context)=>SuccessfulTransactionPage(amt:amount,txnId: refId,txnType: "QRWD",)));
        }
      else if(transactionStatus['trans_status']=="PENDING")
        {
          print("TXN PENDING");
        }
      else{
        print("TXN FAILED :${transactionStatus}");
        // toast("Transaction Failed");
        dialog(msg: "Transaction Failed", isError: true, context: context);
        stopListen();
        await Future.delayed(Duration(milliseconds: 5000));
        Navigator.pop(context);
        await Future.delayed(Duration(milliseconds: 2000));
        Navigator.pop(context);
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
