import 'package:flutter/material.dart';
import 'package:zpe_kiosk/helpers/apihandler.dart';
import 'package:zpe_kiosk/helpers/toast.dart';
import 'package:zpe_kiosk/l10n/l10n.dart';
import 'package:zpe_kiosk/views/wallet_dashboard.dart';

class RegisterRemitterScreen extends StatefulWidget {
  final String sesToken;
  final bool isMobile;
  final bool isPax;
  final String mobile;

  const RegisterRemitterScreen({super.key, required this.sesToken, required this.isMobile, required this.mobile, required this.isPax});

  @override
  State<RegisterRemitterScreen> createState() => _RegisterRemitterScreenState();
}

class _RegisterRemitterScreenState extends State<RegisterRemitterScreen> {

  TextEditingController remitterMobileController = TextEditingController();
  // TextEditingController sessionTokenController = TextEditingController();
  TextEditingController remitterFirstNameController = TextEditingController();
  TextEditingController remitterLastNameController = TextEditingController();
  TextEditingController remitterPincodeController = TextEditingController();
  TextEditingController remitterOtpController = TextEditingController();

  ApiHandler apiHandler=ApiHandler();

  String fName="",lName="",pin="",rId="",otp="";
  bool isOTP=false;
  bool isEditable=true;

  @override
  Widget build(BuildContext context) {
    remitterMobileController.text=widget.mobile;

    return Scaffold(
      appBar: AppBar(
          title: Text("Register")),
      body: SingleChildScrollView(
        child: Container(
        
          decoration: BoxDecoration(
            image: DecorationImage(
              image: AssetImage('assets/images/new_ui/main_bg.png',),
              fit: BoxFit.cover,
            ),
          ),
          child: Padding(
            padding: EdgeInsets.all(widget.isMobile?20:100.0),
            child: Card(
              color: Colors.white,
              child: Padding(
                padding: EdgeInsets.all(widget.isMobile?20:100.0),
                child: Column(
                  mainAxisAlignment: MainAxisAlignment.center,
                  crossAxisAlignment: CrossAxisAlignment.center,
                  children: [
                    Text(L10n.translate("Register Remitter"),style: TextStyle(fontSize: 25,fontWeight: FontWeight.bold),),
                    SizedBox(height: 20,),
                    buildTextField(L10n.translate('Remitter Mobile'), remitterMobileController, TextInputType.phone,false),
                    SizedBox(height: 20.0),
                    buildTextField(L10n.translate('Remitter First Name'), remitterFirstNameController, TextInputType.text,isEditable),
                    SizedBox(height: 20.0),
                    buildTextField(L10n.translate('Remitter Last Name'), remitterLastNameController, TextInputType.text,isEditable),
                    SizedBox(height: 20.0),
                    buildTextField(L10n.translate('Remitter Pincode'), remitterPincodeController, TextInputType.number,isEditable),
                    // isOTP?Column(children: [
                    //   SizedBox(height: 20.0),
                    //   buildTextField('OTP', remitterOtpController, TextInputType.number,true),
                    // ],):SizedBox(),

                    SizedBox(height: 40.0),
                    // isOTP?ElevatedButton(onPressed: () async {
                    //
                    //   otp=remitterOtpController.text;
                    //
                    //   if(otp.isEmpty)
                    //   {
                    //     dialog(msg: "Please enter OTP", isError: true, context: context);
                    //   }
                    //   else
                    //     {
                    //       Map<String, dynamic> verifyRemData=await apiHandler.verifyRemitter(widget.mobile, widget.sesToken, fName, lName, pin,rId,otp);
                    //       print(verifyRemData);
                    //       print(verifyRemData['status_desc']);
                    //       if(verifyRemData['status']==!true)
                    //       {
                    //
                    //         dialog(msg: "Registration Completed!", isError: false, context: context);
                    //         await Future.delayed(Duration(milliseconds: 2000));
                    //         Navigator.push(context, MaterialPageRoute(builder: (context)=>WalletDashboard(isMobile: widget.isMobile,isPax:widget.isPax,)));
                    //
                    //       }
                    //     }
                    //
                    // }, child: Text("Verify")):

                    ElevatedButton(
                      onPressed: () async {
                        // Add validation and further processing here
                        fName=remitterFirstNameController.text;
                        lName=remitterLastNameController.text;
                        pin=remitterPincodeController.text;

                        if(fName.isEmpty)
                        {
                          dialog(msg: "Please enter First Name", isError: true, context: context);
                        }
                        else if(lName.isEmpty)
                        {
                          dialog(msg: "Please enter Last Name", isError: true, context: context);
                        }
                        else if(pin.isEmpty)
                        {
                          dialog(msg: "Please enter Pin Code", isError: true, context: context);
                        }
                        else{
                          Map<String, dynamic> regRemData=await apiHandler.registerRemitter(widget.mobile, widget.sesToken, fName, lName, pin);
                          print(regRemData);

                          if(regRemData['status']==true)
                          {
                            // setState(() {
                            isOTP=true;
                            isEditable=false;
                            rId=regRemData['request_id'];
                            // });
                            // dialog(msg: "Please enter OTP", isError: false, context: context);
                            Map<String, dynamic> verifyRemData=await apiHandler.verifyRemitter(widget.mobile, widget.sesToken, fName, lName, pin,rId,"122333");
                            await Future.delayed(Duration(milliseconds: 2000)).then((value) async {
                              print(verifyRemData);
                              print(verifyRemData['status_desc']);
                              if(verifyRemData['status']==true)
                              {
                                print("HELLOHELLO");

                                dialog(msg: "Registration Completed!", isError: false, context: context);
                                await Future.delayed(Duration(milliseconds: 2000));
                                Navigator.push(context, MaterialPageRoute(builder: (context)=>WalletDashboard(isMobile: widget.isMobile,isPax:widget.isPax,)));

                              }
                            });


                          }
                        }

                      },
                      child: Text(L10n.translate('Submit')),
                    ),

                  ],
                ),
              ),
            ),
          ),
        ),
      )
    );
  }
  Widget buildTextField(String label, TextEditingController controller, TextInputType keyboardType,bool isEnabled) {
    return TextField(
      controller: controller,
      enabled: isEnabled,
      decoration: InputDecoration(
        labelText: label,
        border: OutlineInputBorder(),

      ),
      keyboardType: keyboardType,
    );
  }
}
