import 'package:flutter/material.dart';
import 'package:zpe_kiosk/constants/constants.dart';
import 'package:zpe_kiosk/helpers/dispenser.dart';
import 'package:zpe_kiosk/main.dart';

class SuccessfulTransactionPage extends StatefulWidget {

  @override
  State<SuccessfulTransactionPage> createState() => _SuccessfulTransactionPageState();
}

class _SuccessfulTransactionPageState extends State<SuccessfulTransactionPage> {

  @override
  void initState() {
    // TODO: implement initState
    super.initState();


  }

  @override
  Widget build(BuildContext context) {
    Future<void> navigateToMainPage() async {
      // await Future.delayed(Duration(seconds: 10));
      // Navigator.of(context).pushReplacement(
      //   MaterialPageRoute(builder: (context) => ZpeMain()),
      // );
    }

    // Call the function to navigate after the page build
    WidgetsBinding.instance!.addPostFrameCallback((_) {
      navigateToMainPage();
    });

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
      body: Container(
        decoration: BoxDecoration(
          image: DecorationImage(
            image: AssetImage('assets/images/new_ui/main_bg.png',),
            fit: BoxFit.cover,
          ),
        ),

        child: Center(
          child: Column(
            mainAxisAlignment: MainAxisAlignment.center,
            children: [
              Icon(
                Icons.check_circle,
                color: Colors.green,
                size: 100.0,
              ),
              SizedBox(height: 20.0),
              Align(
                alignment: Alignment.center,
                child: Text(
                  textAlign: TextAlign.center,
                  'Your transaction has\nbeen completed',
                  style: TextStyle(fontSize: 40.0, fontWeight: FontWeight.bold,color: Colors.white),
                ),
              ),
              SizedBox(height: 10.0),
              Text(

                'Thank you using Zpe ATM!',
                style: TextStyle(fontSize: 30.0,color: AppColors.orange,fontWeight: FontWeight.bold),
              ),
            ],
          ),
        ),
      ),
    );
  }
}