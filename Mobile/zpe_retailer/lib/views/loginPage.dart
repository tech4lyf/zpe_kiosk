import 'package:flutter/material.dart';
import 'package:zpe_retailer/constants/appConstants.dart';
import 'package:zpe_retailer/helpers/apiHandler.dart';
import 'package:zpe_retailer/helpers/navigator.dart';
import 'package:zpe_retailer/helpers/toast.dart';
import 'package:zpe_retailer/models/retailer.dart';
import 'package:zpe_retailer/views/dashboard.dart';

class LoginPage extends StatefulWidget {
  const LoginPage({super.key});

  @override
  State<LoginPage> createState() => _LoginPageState();
}

class _LoginPageState extends State<LoginPage> {

  String phone="";
  String pass="";

  TextEditingController mobCon=TextEditingController();
  TextEditingController passCon=TextEditingController();

  @override
  void initState() {
    // TODO: implement initState
    super.initState();

    mobCon.text="7845427878";
    passCon.text="123123";
  }

  ApiHandler apiHandler=ApiHandler();
  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: Constants.primaryColor,
      body: Padding(
        padding: const EdgeInsets.all(10.0),
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            Image.asset("assets/images/aqpe_logo_trans.png",width: 200,),
            Center(
              child: Card(
                color: Colors.white,
                elevation: 8,
                shape: RoundedRectangleBorder(
                  borderRadius: BorderRadius.circular(10),
                ),
                child: Padding(
                  padding: const EdgeInsets.all(16.0),
                  child: Column(
                    mainAxisSize: MainAxisSize.min,
                    children: <Widget>[

                      TextField(
                        controller: mobCon,
                        maxLength: 10,
                        decoration: InputDecoration(
                          border: OutlineInputBorder(),
                          counterText: "",
                          labelText: 'Username',
                        ),
                      ),
                      SizedBox(height: 16),
                      TextField(
                        controller: passCon,
                        decoration: InputDecoration(
                          border: OutlineInputBorder(),
                          labelText: 'MPIN',
                        ),
                        obscureText: true,
                      ),
                      SizedBox(height: 16),
                      SizedBox(
                          width: double.infinity,
                          child: ElevatedButton(onPressed: () async {

                            phone=mobCon.text;
                            pass=passCon.text;

                            if(phone.isEmpty){
                              dialog(msg: "Enter Phone number!", isError: true, context: context);
                            }
                            else if(phone.length<10){
                              dialog(msg: "Phone number must be 10 digits", isError: true, context: context);
                            }
                            else if(pass.isEmpty){
                              dialog(msg: "Enter Password!", isError: true, context: context);
                            }
                            else{
                              showLoadingDialog(context: context, message: "Logging you in", onCancel: (){});
                              var loginResp=await apiHandler.validateAgentLogin(userMobile: phone, userMpin: pass);
                              dismissLoadingDialog(context);
                              print("LOGINRESP::${loginResp}");
                              if(loginResp['status']==true){
                                Retailer retailer=Retailer.fromJson(loginResp);
                                navigate(context, DashboardScreen(retailer: retailer,), false);

                              }
                              else{
                                dialog(msg: loginResp['status_desc'], isError: true, context: context);
                              }
                            }

                          }, child: Text("Login"),style: ElevatedButton.styleFrom(
                              backgroundColor: Constants.secondaryColor,
                              foregroundColor: Constants.primaryColor
                          ),)),
                      Row(
                        
                        children: [
                          Expanded(child: Center()),
                          Expanded(child: Align(
                              alignment: Alignment.centerRight,
                              child: InkWell(
                                  onTap:(){},
                                  child: Text("Forgot Password?")))),
                        ],
                      )

                    ],
                  ),
                ),
              ),
            ),
          ],
        ),
      ),
    );
  }
}
