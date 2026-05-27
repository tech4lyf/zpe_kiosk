import 'package:flutter/cupertino.dart';
import 'package:flutter/material.dart';
import 'package:shared_preferences/shared_preferences.dart';
import 'package:zpe_kiosk/constants/constants.dart';
import 'package:zpe_kiosk/helpers/EmbeddedHelper.dart';
import 'package:zpe_kiosk/helpers/apihandler.dart';
import 'package:zpe_kiosk/helpers/disp_errors.dart';
import 'package:zpe_kiosk/helpers/dispenser.dart';
import 'package:zpe_kiosk/helpers/doorHelper.dart';
import 'package:zpe_kiosk/helpers/toast.dart';
import 'package:zpe_kiosk/main.dart';
import 'package:zpe_kiosk/views/mainScreen.dart';
import 'package:zpe_kiosk/views/txnSuccess.dart';
import 'package:zpe_kiosk/views/wallet_dashboard.dart';
import 'package:zpe_kiosk/widgets/num_pads.dart';
import 'package:zpe_kiosk/widgets/num_pads_mob.dart';
import 'package:zpe_kiosk/widgets/otp_dialog.dart';
import '../l10n/l10n.dart';

class WalletWdOtpScreen extends StatefulWidget {
  final String amt;
  final String balance;
  final String tid;
  final String mobile;
  final bool isMobile;
  final bool isPax;

  const WalletWdOtpScreen({super.key, required this.amt, required this.tid, required this.mobile, required this.isMobile, required this.isPax, required this.balance});

  @override
  State<WalletWdOtpScreen> createState() => _WalletWdOtpScreenState();
}

class _WalletWdOtpScreenState extends State<WalletWdOtpScreen> {
  ApiHandler apiHandler = ApiHandler();
  String enteredPin = '';
  String otp = '';
  bool isClicked=false;
  TextEditingController otpCon=TextEditingController();
  TextEditingController _textEditingController=TextEditingController();

  bool isMobile=false;

  void onNumberTap(String number) {
    setState(() {
      enteredPin += number;
    });
  }

  void onClear() {
    setState(() {
      enteredPin = '';
    });
  }

  void onSubmit() {
    // Handle submission logic with enteredPin
    print('Submitted: $enteredPin');
    setState(() {
      enteredPin = '';
    });
  }


  bool otpFlag=false;

  String phone="";
  String sesToken="";
  late EmbeddedHelper embed;

  @override
  void initState() {
    // TODO: implement initState
    super.initState();
    print("INIT EMBED");

    getPhone();
    print("GOT PHONE::${phone}");
    print("GOT SESS::${sesToken}");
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

  Future<void> getPhone()
  async {
    embed=EmbeddedHelper(callback: (String fb) {
      print("FEEDBACK::$fb");
    });
    SharedPreferences prefs = await SharedPreferences.getInstance();
    String? stringValue = prefs.getString('phone'); // Replace 'your_key' with your SharedPreferences key
    String? stringValue1 = prefs.getString('sessionId'); // Replace 'your_key' with your SharedPreferences key

    setState(() {
      phone = stringValue!;
      sesToken = stringValue1!;
    });
    Future.delayed(Duration(seconds: 2)).then((value) {
    doorCmd(widget.amt);
    });

    print('Retrieved String: $phone');
    print('Retrieved String: $sesToken');



  }



  @override
  Widget build(BuildContext context) {

    isMobile=widget.isMobile;

    TextEditingController pinController=TextEditingController();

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
      backgroundColor: Colors.white,
      body: SafeArea(
        child: SingleChildScrollView(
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
                  child: Column(
                    children: [
                      Image.asset("assets/images/new_ui/zpe_new_atm_logo.png",height: isMobile?200:150,),
                      SizedBox(height: 30,),
                      Padding(
                        padding: isMobile?EdgeInsets.only(left: 10,right: 10):EdgeInsets.only(left: 150,right: 150),
                        child: Column(
                            children: [
                              TextField(
                                textAlign: TextAlign.center,
                                style: TextStyle(
                                    fontSize: isMobile?20:20,
                                    color: Colors.white
                                ),
                                enabled: false,
                                controller: _textEditingController,
                                decoration: InputDecoration(
                                    hintText: L10n.translate('Enter OTP'),
                                    hintStyle: TextStyle(
                                        color: Colors.white
                                    )
                                ),
                              ),
                            ]),
                      ),
                      SizedBox(height: 30,),
                    ],
                  ),
                ),

                isMobile?Expanded(
                  child: NumPadMob(
                    isPax:widget.isPax,
                    backgroundColor: Colors.transparent,
                    onTap: (val) {
                      if (val == 99) {
                        if (otp.isNotEmpty) {
                          setState(() {
                            otp = otp.substring(0, otp.length - 1);
                          });
                        }
                      }
                      else if(val==101)
                      {
                        if (otp.isNotEmpty) {
                          if(otp.length<6){
                            // toast("OTP number must be 6 Digits");
                            dialog(msg: "OTP number must be 6 Digits", isError: true, context: context);
                          }
                  
                  
                          else{
                            // isClicked=true;
                            // print("ISCLICKED::$isClicked");
                            // if(!isClicked) {
                            //   isClicked=true;
                            //   submit();
                            // }
                            // else{
                            //   dialog(msg: "Transaction Pending", isError: true, context: context);
                            // }
                            showLoadingDialog(context: context, onCancel: (){});
                            submit();
                  
                            // Navigator.push(context, MaterialPageRoute(builder: (context)=>MainScreen()));
                          }
                        }
                      }
                      else {
                        setState(() {
                          if(otp.length<6) {
                            otp += "$val";
                          }
                        });
                      }
                      print(otp);
                  
                      setState(() {
                        pinController.text=otp;
                        _textEditingController.text = otp;
                  
                      });
                      print("OTP:${pinController.text}");
                  
                    },
                  ),
                )
                :Expanded(
                  child: NumPad(
                    backgroundColor: Colors.transparent,
                    onTap: (val) {
                      if (val == 99) {
                        if (otp.isNotEmpty) {
                          setState(() {
                            otp = otp.substring(0, otp.length - 1);
                          });
                        }
                      }
                      else if(val==101)
                      {
                        if (otp.isNotEmpty) {
                          if(otp.length<6){
                            // toast("OTP number must be 6 Digits");
                            dialog(msg: "OTP number must be 6 Digits", isError: true, context: context);
                          }
                  
                  
                          else{


                            // print("ISCLICKED::$isClicked");
                            // if(!isClicked) {
                            //   isClicked=true;
                            //   submit();
                            // }
                            // else{
                            //   dialog(msg: "Transaction Pending", isError: true, context: context);
                            // }
                            showLoadingDialog(context: context, onCancel: (){});
                            submit();
                            // Navigator.push(context, MaterialPageRoute(builder: (context)=>MainScreen()));
                          }
                        }
                      }
                      else {
                        setState(() {
                          if(otp.length<6) {
                            otp += "$val";
                          }
                        });
                      }
                      print(otp);
                  
                      setState(() {
                        pinController.text=otp;
                        _textEditingController.text = otp;
                  
                      });
                      print("OTP:${pinController.text}");
                  
                    },
                  ),
                ),
                isMobile?SizedBox():SizedBox(height: 150,)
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

  Future<void> submit() async {
    print("SUBMIT::${phone}::${otp}");
    // Map<String, dynamic> userData = await apiHandler.amountWithdrawVerifyRequest(
    //
    //   userId: AppConstants.userId,
    //   remark: "AMT Debit",
    //   mobile: widget.mobile,
    //   ipAddress: '0.0.0.0',
    //   debit: widget.amt,
    //   otp: int.parse(otp),
    //   transId: widget.tid
    //
    //
    // );
    Map<String, dynamic> userData = await apiHandler.withdrawAmountValidate
      (sesToken, widget.amt,otp,widget.tid);
    dismissLoadingDialog(context);
    print("STATUSS::${userData}");

    print(userData);

    TextEditingController otpCon=TextEditingController();
    bool status=userData['status'];
    // String msg=userData['message'];
    if(status==true){
      print("DISPSTART");
      DispenseHelper dispenseHelper=DispenseHelper(callback: (String fb){
        print("DISPFB::$fb");
        if(fb!="31"){
          writeDispError(fb);
          print("DISPISSUE");
          dialog(msg: getErrorFromCode(fb), isError: true, context: context);

          Future.delayed(Duration(seconds: 3)).then((value)
          {
            Navigator.push(context, MaterialPageRoute(builder: (context)=>SuccessfulTransactionPage(amt:widget.amt,txnId: userData['trans_id'],txnType: "Withdraw/Wallet",isWalTxn: true,wBal: widget.balance,)));

          }
          );

        }
        else{
          Navigator.push(context, MaterialPageRoute(builder: (context)=>SuccessfulTransactionPage(amt:widget.amt,txnId: userData['trans_id'],txnType: "Withdraw/Wallet",isWalTxn: true,wBal: widget.balance,)));
        }

      });
      doorCmd(widget.amt);
      Future.delayed(Duration(seconds: 2)).then((value){
        dispenseHelper.dispense(widget.amt).then((value){
          print("VALUE::$value");
          if(value=="DISPENSESUCCESS") {
            Navigator.push(context, MaterialPageRoute(builder: (context) =>
                SuccessfulTransactionPage(amt: widget.amt,
                  txnId: userData['trans_id'],
                  txnType: "Withdraw/Wallet",
                  isWalTxn: true,
                  wBal: widget.balance,)));
          }
          else{

          }

        });

      });

      // showDialog(
      //   context: context,
      //   builder: (BuildContext context) {
      //     return OTPDialog(onSubmit: () async {
      //       if(otpCon.text.length<6)
      //         {
      //           toast("OTP must be 6 Digits");
      //         }
      //       else{
      //         print("OTP:${otpCon.text}");
      //         Map<String, dynamic> verificationResult = await apiHandler.verifyUser(phoneCon.text, "0.0.0.0", otpCon.text);
      //
      //         // Handle the verification result
      //         if (verificationResult.containsKey('success') && verificationResult['success']) {
      //           // Verification successful
      //           print('User verified successfully.');
      //           // You can perform actions like navigating to another screen, updating UI, etc.
      //         } else {
      //           // Verification failed
      //           print('User verification failed.');
      //           // Handle the failure scenario as needed
      //         }
      //       }
      //     }, otpCon: otpCon, ); // Show the OTP dialog
      //   },
      // );



    }
    else{
      // toast(userData['status_desc']);
      dialog(msg: "${userData['status_desc']}", isError: true, context: context);
      isClicked=false;
    }

  }


}

class NumPad1 extends StatelessWidget {

  final TextEditingController textEditingController;
  final Function onChange;

  const NumPad1(
      {super.key, required this.textEditingController, required this.onChange});

  @override
  Widget build(BuildContext context) {
    return Column(
      children: [
        Row(
          children: [
            CircleCard(text: "1", color: AppColors.primaryColor, onTap: () {
              textEditingController.text = textEditingController.text + "1";
              onChange(textEditingController.text);
            }),
            CircleCard(text: "2", color: AppColors.primaryColor, onTap: () {}),
            CircleCard(text: "3", color: AppColors.primaryColor, onTap: () {})
          ],
        ),
        Row(
          children: [
            CircleCard(text: "4", color: AppColors.primaryColor, onTap: () {}),
            CircleCard(text: "5", color: AppColors.primaryColor, onTap: () {}),
            CircleCard(text: "6", color: AppColors.primaryColor, onTap: () {})
          ],
        ),
        Row(
          children: [
            CircleCard(text: "7", color: AppColors.primaryColor, onTap: () {}),
            CircleCard(text: "8", color: AppColors.primaryColor, onTap: () {}),
            CircleCard(text: "9", color: AppColors.primaryColor, onTap: () {})
          ],
        ),
        Row(
          children: [
            CircleIconCard(icon: Icons.backspace,
                color: AppColors.primaryColor,
                onTap: () {}),
            CircleCard(text: "0", color: AppColors.primaryColor, onTap: () {}),
            CircleIconCard(icon: Icons.arrow_forward,
                color: AppColors.primaryColor,
                onTap: () {})
          ],
        )

      ],
    );
  }
}

class CircleCard extends StatelessWidget {
  final String text;
  final Color color;
  final double size;
  final Function onTap;

  CircleCard({
    required this.text,
    required this.color,
    this.size = 100.0,
    required this.onTap,
  });

  @override
  Widget build(BuildContext context) {
    return Material(
      shape: CircleBorder(),
      color: Colors.transparent,
      child: Padding(
        padding: EdgeInsets.all(10),
        child: InkWell(
          onTap: () => onTap(),
          borderRadius: BorderRadius.circular(size / 2.0),
          child: Container(
            width: size,
            height: size,
            decoration: BoxDecoration(
              shape: BoxShape.circle,
              color: color,
            ),
            child: Center(
              child: Text(
                text,
                style: TextStyle(
                  fontSize: 20.0,
                  fontWeight: FontWeight.bold,
                  color: Colors.white,
                ),
              ),
            ),
          ),
        ),
      ),
    );
  }
}

class CircleIconCard extends StatelessWidget {
  final IconData icon;
  final Color color;
  final double size;
  final Function onTap;

  CircleIconCard({
    required this.icon,
    required this.color,
    this.size = 100.0,
    required this.onTap,
  });

  @override
  Widget build(BuildContext context) {
    return Material(
      shape: CircleBorder(),
      color: Colors.transparent,
      child: Padding(
        padding: EdgeInsets.all(10),
        child: InkWell(
          onTap: () => onTap(),
          borderRadius: BorderRadius.circular(size / 2.0),
          child: Container(
            width: size,
            height: size,
            decoration: BoxDecoration(
              shape: BoxShape.circle,
              color: color,
            ),
            child: Center(
              child: Icon(icon,color: Colors.white,),
            ),
          ),
        ),
      ),
    );
  }
}


