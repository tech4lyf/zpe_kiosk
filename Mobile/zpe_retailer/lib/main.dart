import 'package:flutter/cupertino.dart';
import 'package:flutter/material.dart';
import 'package:flutter/services.dart';
import 'package:flutter/widgets.dart';
import 'package:zpe_retailer/constants/appConstants.dart';
import 'package:zpe_retailer/helpers/navigator.dart';
import 'package:zpe_retailer/views/loginPage.dart';

void main()
{
  runApp(MaterialApp(home:ZpeRetailerApp(),debugShowCheckedModeBanner: false,));
}

class ZpeRetailerApp extends StatefulWidget {
  const ZpeRetailerApp({super.key});

  @override
  State<ZpeRetailerApp> createState() => _ZpeRetailerAppState();
}

class _ZpeRetailerAppState extends State<ZpeRetailerApp> {
  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        backgroundColor: Constants.primaryColor,
        systemOverlayStyle: SystemUiOverlayStyle(
        systemNavigationBarColor: Constants.primaryColor, // Navigation bar
        statusBarColor: Constants.primaryColor, // Status bar
      ),),
      backgroundColor: Constants.primaryColor,
      body: Center(
        child: Padding(
          padding: const EdgeInsets.all(20.0),
          child: Column
            (
            mainAxisAlignment: MainAxisAlignment.center,
            crossAxisAlignment: CrossAxisAlignment.center,
            children: [
              Expanded(child: Image.asset("assets/images/aqpe_logo_trans.png",width: 200,)),

              SizedBox(
                  width: double.infinity,
                  child: ElevatedButton(onPressed: (){
                    navigate(context, LoginPage(), false);

                  }, child: Text("Get Started"),style: ElevatedButton.styleFrom(
                    backgroundColor: Constants.secondaryColor,
                    foregroundColor: Colors.white
                  ),))

              // Text("By continuing, you agree to the Terms of service. The Privacy Policy describes how we handle your information.\nTo provide services to you, Google Pay for Business may share information provided by you with its acquiring bank.",
              // style: TextStyle(color: Colors.white,),textAlign: TextAlign.center,
              // )
            ],
          ),
        ),
      ),
    );
  }
}
