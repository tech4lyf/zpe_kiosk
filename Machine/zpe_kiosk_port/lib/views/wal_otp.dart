import 'package:flutter/cupertino.dart';
import 'package:flutter/material.dart';
import 'package:shared_preferences/shared_preferences.dart';
import 'package:zpe_kiosk/constants/constants.dart';
import 'package:zpe_kiosk/helpers/apihandler.dart';
import 'package:zpe_kiosk/helpers/toast.dart';
import 'package:zpe_kiosk/main.dart';
import 'package:zpe_kiosk/views/mainScreen.dart';
import 'package:zpe_kiosk/views/wallet_dashboard.dart';
import 'package:zpe_kiosk/widgets/num_pads.dart';
import 'package:zpe_kiosk/widgets/num_pads_mob.dart';
import 'package:zpe_kiosk/widgets/otp_dialog.dart';
import '../l10n/l10n.dart';

class WalletOtpScreen extends StatefulWidget {
  final isNewUser;
  final bool isPax;
  final bool isMobile;
  const WalletOtpScreen({super.key,required this.isNewUser, required this.isMobile, required this.isPax});

  @override
  State<WalletOtpScreen> createState() => _WalletOtpScreenState();
}

class _WalletOtpScreenState extends State<WalletOtpScreen> {
  ApiHandler apiHandler = ApiHandler();
  String enteredPin = '';
  String otp = '';
  TextEditingController otpCon=TextEditingController();
  TextEditingController _textEditingController=TextEditingController();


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
  @override
  void initState() {
    // TODO: implement initState
    super.initState();

    getPhone();
    print("GOT PHONE::${phone}");


  }

  Future<void> getPhone()
  async {
    SharedPreferences prefs = await SharedPreferences.getInstance();
    String? stringValue = prefs.getString('phone'); // Replace 'your_key' with your SharedPreferences key

    setState(() {
      phone = stringValue!;
    });

    print('Retrieved String: $phone');



  }

  bool isMobile=false;

  @override
  Widget build(BuildContext context) {

    TextEditingController pinController=TextEditingController();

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
                Icon(Icons.home_outlined,size: 40,),
                SizedBox(width: 8.0),
                Text(L10n.translate('Back to Home'),style: TextStyle(fontWeight: FontWeight.bold, fontSize: 30),),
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
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                Expanded(
                    child: Padding(
                      padding: const EdgeInsets.all(50.0),
                      child: Column(
                        children: [
                          Image.asset("assets/images/new_ui/zpe_new_atm_logo.png",height: isMobile?200:400,),
                          Padding(
                            padding: isMobile?EdgeInsets.only(left: 10,right: 10):EdgeInsets.only(left: 150,right: 150),
                            child: Column(
                                children: [
                                  TextField(
                                    textAlign: TextAlign.center,
                                    obscureText: true,

                                    style: TextStyle(

                                        fontSize: isMobile?20:20,
                                        color: Colors.white
                                    ),
                                    enabled: false,
                                    controller: _textEditingController,
                                    decoration: InputDecoration(
                                        hintText: L10n.translate('Enter MPIN'),
                                        hintStyle: TextStyle(
                                          fontSize: 30,
                                            color: Colors.white
                                        )
                                    ),
                                  ),
                                ]),
                          ),

                        ],
                      ),
                    )),
                Expanded(
                  child: Column(
                    children: [
                      SizedBox(height: 30,),
                      isMobile?
                      NumPadMob(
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
                                // toast(L10n.translate('MPIN number must be 6 Digits'));
                                dialog(msg:L10n.translate('MPIN number must be 6 Digits'),isError: true,context: context);
                              }


                              else{

                                submit(widget.isNewUser,otp);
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
                      )
                          :NumPad(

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
                                // toast(L10n.translate('MPIN number must be 6 Digits'));
                                dialog(msg: L10n.translate('MPIN number must be 6 Digits'), isError: true, context: context);
                              }


                              else{

                                submit(widget.isNewUser,otp);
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
                      isMobile?SizedBox():SizedBox(height: 150,)
                    ],
                  )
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
    );
  }

  Future<void> submit(bool isNewUser,String pin) async {
    print("SUBMIT::${phone}::${otp}");
    Map<String, dynamic> userData={};
    Map<String, dynamic> userData1={};
    Map<String, dynamic> userData2={};
    Map<String, dynamic> userBal={};
    Map<String, dynamic> data={};
    if(isNewUser==false) {
       userData = await apiHandler.loginUser(
          phone, otp, "0.0.0.0");
       data=userData;
       print(userData);
       // print("BAL::${userData['user_balance']['balance_main']}");
       // int rBal=userData['user_balance']['balance_main'];
       TextEditingController otpCon=TextEditingController();
       bool status=userData['status'];
       String msg=userData['status_desc'];
       if(status) {
         print("OLD USER");
         if (msg.contains("Welcome to Izet") == true) {
           final SharedPreferences prefs = await SharedPreferences.getInstance();
           await prefs.setString('sessionId', userData['session_token']);
           await prefs.setString('mpin', pin);

           Navigator.push(context, MaterialPageRoute(builder: (context)=>WalletDashboard(isMobile:isMobile, isPax:widget.isPax,)));
    }
    else
      {
        dialog(msg: userData['status_desc'], isError: true, context: context);
      }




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
      else {

        dialog(msg: userData['status_desc'], isError: true, context: context);

      }
    }
    else
      {
        print("NEW USER");
        userData1 = await apiHandler.registerUserInit(
            phone, otp, "0.0.0.0");
        data=userData1;
        print(userData1);
        if(userData1['status']==true)
          {
           userData2= await apiHandler.registerUserValidate(
                phone, otp,userData1['requestid'], "0.0.0.0");
           print(userData2);
            if(userData2['status']==true)
              {
                // toast("Registration Success. Login to proceed");
                dialog(msg: "Registration Success. Login to proceed", isError: false, context: context);
                await Future.delayed(Duration(milliseconds: 2000));
                Navigator.push(context, MaterialPageRoute(builder: (context)=>ZpeMain()));
              }
            else
              {
                // toast("Something went wrong!");
                dialog(msg: "Something went wrong!", isError: true, context: context);
              }
          }
        else
          {
            // toast(userData1['status_desc']);
            dialog(msg: userData1['status_desc'], isError: true, context: context);
          }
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


