import 'package:flutter/material.dart';
import 'package:flutter/services.dart';
import 'package:zpe_kiosk/constants/constants.dart';
import 'package:zpe_kiosk/main.dart';
import 'package:zpe_kiosk/views/card_wd.dart';
import 'package:zpe_kiosk/views/qrScreen.dart';
import 'package:zpe_kiosk/views/wal_otp.dart';

class MainScreen extends StatefulWidget {
  final isNewUser;
  const MainScreen({super.key,required this.isNewUser});


  @override
  State<MainScreen> createState() => _MainScreenState();
}

class _MainScreenState extends State<MainScreen> {


  @override
  Widget build(BuildContext context) {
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

        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,

          children: [
            Column(
              children: [

                Image.asset("assets/images/new_ui/zpe_new_atm_logo.png",height: 500,),

                SizedBox(height: 20,),
                Row(
                  children: [
                    Expanded(
                      child:Padding(
                        padding: EdgeInsets.only(right: 20,left: 20),
                        child: InkWell(
                          onTap: (){
                            print("QR TXN");
                            Navigator.push(context, MaterialPageRoute(builder: (context)=>QRScreen()));
                          },
                          child: Container(
                            height: 200,
                            width: 100,
                            child: Card(
                              color: Colors.white,
                              shape: RoundedRectangleBorder(
                                borderRadius: BorderRadius.circular(50.0), // Adjust the value as needed
                              ),
                              elevation: 4, // Adjust the shadow if needed
                              child: Padding(
                                padding: const EdgeInsets.all(0),
                                child: Column(
                                  crossAxisAlignment: CrossAxisAlignment.center,
                                  mainAxisAlignment: MainAxisAlignment.center,
                                  children: [
                                    // Left side: Image
                                    Container(
                                      width: 80,
                                      height: 80,
                                      decoration: BoxDecoration(
                                        image: DecorationImage(
                                          image: AssetImage('assets/images/new_ui/qr.png'), // Replace with your image path
                                          fit: BoxFit.fill,
                                        ),
                                      ),
                                    ),
                                    SizedBox(width: 16), // Add spacing between image and text
                                    // Right side: Text
                                    Text(
                                      'QR Withdrawal',
                                      style: TextStyle(
                                        fontSize: 20,
                                        fontWeight: FontWeight.bold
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
                    Expanded(

                      child:Padding(
                        padding: EdgeInsets.only(right: 20,left: 20),
                        child: InkWell(
                          onTap: (){
                            print("USER LOGIN");
                            Navigator.push(context, MaterialPageRoute(builder: (context)=>WalletOtpScreen(isNewUser:widget.isNewUser)));
                          },
                          child: Container(
                            height: 200,
                            width: 100,
                            child: Card(
                              color: Colors.white,
                              shape: RoundedRectangleBorder(
                                borderRadius: BorderRadius.circular(50.0), // Adjust the value as needed
                              ),
                              elevation: 4, // Adjust the shadow if needed
                              child: Padding(
                                padding: const EdgeInsets.all(16.0),
                                child: Column(
                                  crossAxisAlignment: CrossAxisAlignment.center,
                                  mainAxisAlignment: MainAxisAlignment.center,
                                  children: [
                                    // Left side: Image
                                    Container(
                                      width: 80,
                                      height: 80,
                                      decoration: BoxDecoration(

                                        image: DecorationImage(
                                          image: AssetImage('assets/images/new_ui/login.png'), // Replace with your image path
                                          fit: BoxFit.none,
                                        ),
                                      ),
                                    ),
                                    SizedBox(width: 16), // Add spacing between image and text
                                    // Right side: Text
                                    Text(
                                      'User Login',
                                      style: TextStyle(
                                          fontSize: 20,
                                          fontWeight: FontWeight.bold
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

                  ],
                ),
                Row(
                  children: [
                    Expanded(
                      child:GestureDetector(
                        onTap: (){
                          print("WD CARD");
                          Navigator.push(context, MaterialPageRoute(builder: (context)=>CardWithdraw()));

                        },
                        child: Padding(
                          padding: EdgeInsets.only(right: 20,left: 20),
                          child: Container(
                            height: 200,
                            width: 100,
                            child: Card(
                              color: Colors.white,
                              shape: RoundedRectangleBorder(
                                borderRadius: BorderRadius.circular(50.0), // Adjust the value as needed
                              ),
                              elevation: 4, // Adjust the shadow if needed
                              child: Padding(
                                padding: const EdgeInsets.all(16.0),
                                child: Column(
                                  crossAxisAlignment: CrossAxisAlignment.center,
                                  mainAxisAlignment: MainAxisAlignment.center,
                                  children: [
                                    // Left side: Image
                                    Container(
                                      width: 100,
                                      height: 100,
                                      decoration: BoxDecoration(
                                        image: DecorationImage(
                                          image: AssetImage('assets/images/new_ui/card.png'), // Replace with your image path
                                          fit: BoxFit.fill,
                                        ),
                                      ),
                                    ),
                                    SizedBox(width: 16), // Add spacing between image and text
                                    // Right side: Text
                                    Text(
                                      'Card Withdrawal',
                                      style: TextStyle(
                                        fontSize: 20,
                                        fontWeight: FontWeight.bold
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
                    Expanded(

                      child:Padding(
                        padding: EdgeInsets.only(right: 20,left: 20),
                        child: Container(
                          height: 200,
                          width: 100,
                          child: Card(
                            color: Colors.white,
                            shape: RoundedRectangleBorder(
                              borderRadius: BorderRadius.circular(50.0), // Adjust the value as needed
                            ),
                            elevation: 4, // Adjust the shadow if needed
                            child: Padding(
                              padding: const EdgeInsets.all(16.0),
                              child: Column(
                                crossAxisAlignment: CrossAxisAlignment.center,
                                mainAxisAlignment: MainAxisAlignment.center,
                                children: [
                                  // Left side: Image
                                  Container(
                                    width: 100,
                                    height: 80,
                                    decoration: BoxDecoration(

                                      image: DecorationImage(
                                        image: AssetImage('assets/images/new_ui/fingerprint.png'), // Replace with your image path
                                        fit: BoxFit.cover,
                                      ),
                                    ),
                                  ),
                                  SizedBox(width: 16), // Add spacing between image and text
                                  // Right side: Text
                                  Text(
                                    'AEPS Withdarwal',
                                    style: TextStyle(
                                        fontSize: 20,
                                        fontWeight: FontWeight.bold
                                    ),
                                  ),
                                ],
                              ),
                            ),
                          ),
                        ),
                      ),

                    ),

                  ],
                )
              ],
            )
          ],

        ),
    ));
  }

}

class SquareCard extends StatelessWidget {
  final IconData icon;
  final String text;

  const SquareCard({Key? key, required this.icon, required this.text})
      : super(key: key);

  @override
  Widget build(BuildContext context) {
    return Container(
      width: 150,
      height: 150,
      margin: EdgeInsets.all(8),
      child: Card(
        elevation: 4,
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            Icon(icon),
            SizedBox(height: 8),
            Text(
              text,
              style: TextStyle(
                fontSize: 18,
                fontWeight: FontWeight.bold,
              ),
            ),
          ],
        ),
      ),
    );
  }
}
