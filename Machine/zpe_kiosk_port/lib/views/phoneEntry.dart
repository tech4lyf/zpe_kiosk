import 'package:flutter/material.dart';
import 'package:shared_preferences/shared_preferences.dart';
import 'package:zpe_kiosk/constants/constants.dart';
import 'package:zpe_kiosk/helpers/apihandler.dart';
import 'package:zpe_kiosk/helpers/toast.dart';
import 'package:zpe_kiosk/main.dart';
import 'package:zpe_kiosk/views/mainScreen.dart';
import 'package:zpe_kiosk/widgets/num_pads.dart';
import 'package:zpe_kiosk/widgets/num_pads_mob.dart';
import 'package:zpe_kiosk/widgets/otp_dialog.dart';

import '../l10n/l10n.dart';

class PhoneEntry extends StatefulWidget {
  final bool isMobile;
  final bool isPax;
  final bool isPort;
  const PhoneEntry({super.key, required this.isMobile, required this.isPax, required this.isPort});

  @override
  State<PhoneEntry> createState() => _PhoneEntryState();
}

class _PhoneEntryState extends State<PhoneEntry> {
  bool isMobile=false;
  ApiHandler apiHandler = ApiHandler();
  String enteredPin = '';
  String phone = '';
  TextEditingController phoneCon=TextEditingController();
  TextEditingController _textEditingController=TextEditingController();

  @override
  void initState() {
    // TODO: implement initState
    super.initState();

  }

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


  @override
  Widget build(BuildContext context) {
    isMobile=widget.isMobile;
    TextEditingController pinController=TextEditingController();
    double rBal=0;

    return Scaffold(

      appBar: AppBar(
        automaticallyImplyLeading: false,
        backgroundColor: AppColors.primaryColor,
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
                Icon(Icons.home_outlined,color: Colors.white,),
                SizedBox(width: 8.0),
                Text(L10n.translate('Back to Home'),style: TextStyle(fontWeight: FontWeight.bold,color: Colors.white),),
              ],
            ),
          )
        ],
      ),

      backgroundColor: Colors.white,
      body: SafeArea(
        child: Container(
          decoration: BoxDecoration(
            image: DecorationImage(
              image: AssetImage('assets/images/new_ui/main_bg.png',),
              fit: BoxFit.cover,
            ),
          ),
          child: Row(
            mainAxisAlignment: MainAxisAlignment.center,
            crossAxisAlignment: CrossAxisAlignment.center,
            children: [
              Expanded(
                child: Column(
                  mainAxisAlignment: MainAxisAlignment.center,
                  children: [
                    Image.asset("assets/images/new_ui/zpe_new_atm_logo.png",height: isMobile?200:150,),
                    SizedBox(height: 10,),
                    Padding(
                      padding: isMobile?EdgeInsets.only(left: 10,right: 10):EdgeInsets.only(left: 10,right: 10),
                      child: Column(
                          children: [
                            TextField(
                              textAlign: TextAlign.center,

                              style: TextStyle(

                                  fontSize: isMobile?30:20,
                                  color: Colors.white
                              ),
                              enabled: false,
                              controller: _textEditingController,
                              decoration: InputDecoration(
                                hintStyle: TextStyle(

                                  color: Colors.white,
                                ),
                                border: UnderlineInputBorder(
                                  borderSide: BorderSide(color: Colors.white,width: 10),
                                ),
                                hintText: L10n.translate('Enter Phone number'),
                              ),
                            ),
                            SizedBox(
                              width: 200,
                              height: 50,
                              child: GestureDetector(
                                onTap: (){
                                  _textEditingController.clear();
                                  phone="";
                                },
                                child: Card(
                                  color: AppColors.orange,
                                  child: Row(
                                    mainAxisAlignment: MainAxisAlignment.center,
                                    children: [
                                      Icon(Icons.refresh),
                                      Text(L10n.translate("Clear"))
                                    ],
                                  ),
                                ),
                              ),
                            )
                          ]
                      ),
                    ),
                    SizedBox(height: 10,),
                  ],
                ),
              ),
              Expanded(child: isMobile==true?Column(
                mainAxisAlignment: MainAxisAlignment.center,
                children: [
                  NumPadMob(
                    isPax:widget.isPax,
                      onTap: (val) async {
                        if (val == 99) {
                          if (phone.isNotEmpty) {
                            setState(() {
                              phone = phone.substring(0, phone.length - 1);
                            });
                          }
                        }
                        else if(val==101)
                        {

                          if (phone.isNotEmpty) {
                            if(phone.length<10){
                              // toast(L10n.translate('Phone number must be 10 Digits'));
                              dialog(
                                msg: L10n.translate('Phone number must be 10 Digits'),
                                context: context,
                                isError:true
                              );
                            }
                            // submit();
                            else{
                              Map<String, dynamic> userData = await apiHandler.checkUser(phone, "0.0.0.0");
                              print(userData);
                              if(userData['status']==true) {
                                print(userData['status_desc']);
                                print(userData['status_desc']=="User Exists. Please Provide MPin for Verification!!");
                                if (userData['status_desc']=="User Exists. Please Provide MPin for Verification!!")
                                {
                                  toast("User found");
                                  print("DATA::${userData['retailer_details']['balance_main']}");
                                  rBal=userData['retailer_details']['balance_main'];
                                  Navigator.push(context, MaterialPageRoute(builder: (context)=>MainScreen(isNewUser:false,isMobile:isMobile,isPax:widget.isPax)));
                                }
                                else
                                {
                                  // toast("User not found");
                                  dialog(
                                    msg:"L10n.translate('Welcome User!\n Please create your Wallet by clicking User Login.')",
                                    context: context,
                                    isError:true
                                  );

                                  Navigator.push(context, MaterialPageRoute(builder: (context)=>MainScreen(isNewUser: true,isMobile:isMobile, isPax: widget.isPax,)));
                                }
                              }
                              // Navigator.push(context, MaterialPageRoute(builder: (context)=>MainScreen()));
                            }
                          }
                        }
                        else {
                          setState(() {
                            if(phone.length<10) {
                              phone += "$val";
                            }
                          });
                        }
                        print(phone);

                        setState(() {
                          pinController.text=phone;
                          _textEditingController.text = phone;

                        });
                        print("PHONE:${pinController.text}");
                        final SharedPreferences prefs = await SharedPreferences.getInstance();
                        await prefs.setString('phone', pinController.text);
                        await prefs.setDouble('retailer_balance', rBal);


                      }

                  ),
                ],
              ):
              Column(
                mainAxisAlignment: MainAxisAlignment.center,
                children: [
                  NumPad(
                    backgroundColor: Colors.transparent,
                    onTap: (val) async {
                      if (val == 99) {
                        if (phone.isNotEmpty) {
                          setState(() {
                            phone = phone.substring(0, phone.length - 1);
                          });
                        }
                      }
                      else if(val==101)
                      {
                        if (phone.isNotEmpty) {
                          if(phone.length<10){
                            // toast(L10n.translate('Phone number must be 10 Digits'));
                            dialog(
                              msg:L10n.translate('Phone number must be 10 Digits'),
                              context: context,
                              isError:true
                            );
                          }
                          // submit();
                          else{
                            Map<String, dynamic> userData = await apiHandler.checkUser(phone, "0.0.0.0");
                            print(userData);
                            if(userData['status']==true) {
                              print(userData['status_desc']);
                              print(userData['status_desc']=="User Exists. Please Provide MPin for Verification!!");
                              if (userData['status_desc']=="User Exists. Please Provide MPin for Verification!!")
                                {
                                  toast("User found");
                                  print("DATA1::${userData['retailer_details']['balance_main']}");
                                  rBal=userData['retailer_details']['balance_main'];
                                  Navigator.push(context, MaterialPageRoute(builder: (context)=>MainScreen(isNewUser:false,isMobile:isMobile, isPax: widget.isPax,)));
                                }
                              else
                                {
                                  // toast("User not found");
                                  dialog(
                                      msg:"L10n.translate('Welcome User!\n Please create your Wallet by clicking User Login.')",
                                      context: context,
                                      isError:true
                                  );
                                  Navigator.push(context, MaterialPageRoute(builder: (context)=>MainScreen(isNewUser: true,isMobile:isMobile, isPax: widget.isPax,)));
                                }
                            }
                            // Navigator.push(context, MaterialPageRoute(builder: (context)=>MainScreen()));
                          }
                        }
                      }
                      else {
                        setState(() {
                          if(phone.length<10) {
                            phone += "$val";
                          }
                        });
                      }
                      print(phone);

                      setState(() {
                        pinController.text=phone;
                        _textEditingController.text = phone;

                      });
                      print("PHONE:${pinController.text}");
                      final SharedPreferences prefs = await SharedPreferences.getInstance();
                      await prefs.setString('phone', pinController.text);
                      await prefs.setDouble('retailer_balance', rBal);


                    },
                  ),
                ],
              ))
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
    );
  }

  Future<void> submit() async {
    print("SUBMIT::${phone}");
    Map<String, dynamic> userData = await apiHandler.getUser(phone, "0.0.0.0");
    print(userData);

    TextEditingController otpCon=TextEditingController();

    bool status=userData['status'];

    if(status==true){

      // Navigator.push(context, MaterialPageRoute(builder: (context)=>MainScreen(isN)));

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

    }

  }

  void _press(int i){

  }
}


class NumPad1 extends StatelessWidget {

  final TextEditingController textEditingController;
  final Function onChange;

  const NumPad1({super.key, required this.textEditingController, required this.onChange});

  @override
  Widget build(BuildContext context) {
    return Column(
      children: [
        Row(
          children: [
            CircleCard(text: "1", color: AppColors.primaryColor, onTap: (){
              textEditingController.text = textEditingController.text + "1";
              onChange(textEditingController.text);
            }),
            CircleCard(text: "2", color: AppColors.primaryColor, onTap: (){}),
            CircleCard(text: "3", color: AppColors.primaryColor, onTap: (){})
          ],
        ),
        Row(
          children: [
            CircleCard(text: "4", color: AppColors.primaryColor, onTap: (){}),
            CircleCard(text: "5", color: AppColors.primaryColor, onTap: (){}),
            CircleCard(text: "6", color: AppColors.primaryColor, onTap: (){})
          ],
        ),
        Row(
          children: [
            CircleCard(text: "7", color: AppColors.primaryColor, onTap: (){}),
            CircleCard(text: "8", color: AppColors.primaryColor, onTap: (){}),
            CircleCard(text: "9", color: AppColors.primaryColor, onTap: (){})
          ],
        ),
        Row(
          children: [
            CircleIconCard(icon: Icons.backspace, color: AppColors.primaryColor, onTap: (){}),
            CircleCard(text: "0", color: AppColors.primaryColor, onTap: (){}),
            CircleIconCard(icon:Icons.arrow_forward, color: AppColors.primaryColor, onTap: (){})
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


