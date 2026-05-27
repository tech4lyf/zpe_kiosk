import 'package:audioplayers/audioplayers.dart';
import 'package:flutter/cupertino.dart';
import 'package:flutter/material.dart';
import 'package:flutter/services.dart';
import 'package:flutter/widgets.dart';
import 'package:zpe_kiosk/constants/constants.dart';
import 'package:zpe_kiosk/helpers/toast.dart';
import 'package:zpe_kiosk/main.dart';
import 'package:zpe_kiosk/views/aepsPin.dart';
import 'package:zpe_kiosk/views/aepsScreen.dart';
import 'package:zpe_kiosk/views/cardScreen.dart';
import 'package:zpe_kiosk/views/card_wd.dart';
import 'package:zpe_kiosk/views/qrPin.dart';
import 'package:zpe_kiosk/views/qrScreen.dart';
import 'package:zpe_kiosk/views/wal_otp.dart';
import '../l10n/l10n.dart';

class MainScreen extends StatefulWidget {
  final isNewUser;
  final bool isMobile;
  final bool isPax;
  const MainScreen({super.key,required this.isNewUser, required this.isMobile, required this.isPax});


  @override
  State<MainScreen> createState() => _MainScreenState();
}

class _MainScreenState extends State<MainScreen> {

  bool isMobile=false;
  bool isPax=false;

  @override
  void initState() {
    // TODO: implement initState
    super.initState();

    _showDialog();

    playAudio();



  }
  Future<void> playAudio()
  async {
    final player = AudioPlayer();
    await player.play(AssetSource("audio/en/sel_trans.mp3"));
  }

  _showDialog() async {
    await Future.delayed(Duration(milliseconds: 50));
    if(widget.isNewUser)
    {
      dialog(
          msg:L10n.translate("Welcome User!\n Please create your Wallet by clicking User Login."),
          context: context,
          isError:false
      );
    }
  }

  @override
  Widget build(BuildContext context) {
    isMobile=widget.isMobile;
    isPax=widget.isPax;
    //
    // if(true)
    // {
    //   dialog(
    //       msg:"Welcome User!\n Please create your Wallet by clicking User Login.",
    //       context: context,
    //       isError:true
    //   );
    // }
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
                Icon(Icons.home_outlined,size: isMobile?20:40,color: Colors.white,),
                SizedBox(width: 8.0),
                Text(L10n.translate('Back to Home'),style: TextStyle(fontWeight: FontWeight.bold, fontSize: isMobile?18:30,color: Colors.white),),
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

        child: Row(
          children: [

            Expanded(child: Image.asset("assets/images/new_ui/zpe_new_atm_logo.png",height: isMobile?200:550,fit: BoxFit.fill)),
            Expanded(
              child: Column(
                mainAxisAlignment: MainAxisAlignment.center,

                children: [
                  Row(
                    children: [
                      Expanded(
                        child:Material(
                          color: Colors.transparent,
                          child: InkWell(
                            onTap: (){
                              print("QR TXN");
                              // if(widget.isNewUser){
                              //   toast("Please Complete Wallet Txn first!");
                              // }
                              // else{
                                // Navigator.push(context, MaterialPageRoute(builder: (context)=>QrPinScreen(isMobile:isMobile)));
                                Navigator.push(context, MaterialPageRoute(builder: (context)=>QRScreen(isMobile:isMobile, isPax: widget.isPax,)));

                              // }

                            },
                            splashColor: Colors.white.withOpacity(0.5), // Customize splash color
                            highlightColor: Colors.white.withOpacity(0.2), // Customize highlight color
                            borderRadius: BorderRadius.circular(50.0), // Match with the Card's borderRadius
                            child: Padding(
                              padding: isMobile
                                  ? EdgeInsets.only(right: 10, left: 10)
                                  : EdgeInsets.only(right: 20, left: 20),
                              child: Container(
                                height: isMobile?100:100,
                                width: isMobile?80:40,
                                child: Card(
                                  color: Colors.orange,
                                  shape: RoundedRectangleBorder(
                                    borderRadius: BorderRadius.circular(50.0), // Adjust the value as needed
                                  ),
                                  elevation: 4, // Adjust the shadow if needed
                                  child: Padding(
                                    padding: const EdgeInsets.all(0),
                                    child: Row(
                                      crossAxisAlignment: CrossAxisAlignment.center,
                                      mainAxisAlignment: MainAxisAlignment.center,
                                      children: [
                                        // Left side: Image
                                        // Container(
                                        //   width: isMobile?50:80,
                                        //   height: isMobile?50:80,
                                        //   decoration: BoxDecoration(
                                        //     image: DecorationImage(
                                        //       image: AssetImage('assets/images/new_ui/qr.png'), // Replace with your image path
                                        //       fit: BoxFit.fill,
                                        //     ),
                                        //   ),
                                        // ),

                                        // Right side: Text
                                        Expanded(
                                          child: Align(
                                            alignment: Alignment.centerRight,
                                            child: Text(
                                              L10n.translate('UPI QR'),
                                              style: TextStyle(
                                                color: Colors.white,
                                                fontSize: isMobile?15:30,
                                                fontWeight: FontWeight.bold
                                              ),
                                            ),
                                          ),
                                        ),
                                        Expanded(child: Icon(Icons.qr_code,color: Colors.white,size: isMobile?50:50,)),

                                      ],
                                    ),
                                  ),
                                ),
                              ),
                            ),
                          ),
                        ),

                      ),
                      Expanded(
                        child:Material(
                          color: Colors.transparent,
                          child: InkWell(
                            onTap: (){
                              print("USER LOGIN");
                              Navigator.push(context, MaterialPageRoute(builder: (context)=>WalletOtpScreen(isNewUser:widget.isNewUser,isMobile: isMobile,isPax:widget.isPax,)));
                            },
                            splashColor: Colors.white.withOpacity(0.5), // Customize splash color
                            highlightColor: Colors.white.withOpacity(0.2), // Customize highlight color
                            borderRadius: BorderRadius.circular(50.0), // Match with the Card's borderRadius

                            child: Padding(
                              padding: isMobile
                                  ? EdgeInsets.only(right: 10, left: 10)
                                  : EdgeInsets.only(right: 20, left: 20),
                              child: Container(
                                height: isMobile?100:100,
                                width: isMobile?80:40,
                                child: Card(
                                  color: Colors.orange,
                                  shape: RoundedRectangleBorder(
                                    borderRadius: BorderRadius.circular(50.0), // Adjust the value as needed
                                  ),
                                  elevation: 4, // Adjust the shadow if needed
                                  child: Padding(
                                    padding: const EdgeInsets.all(16.0),
                                    child: Row(
                                      crossAxisAlignment: CrossAxisAlignment.center,
                                      mainAxisAlignment: MainAxisAlignment.center,
                                      children: [
                                        // Left side: Image
                                        Container(
                                          // width: isMobile?50:80,
                                          // height: isMobile?50:80,
                                          // decoration: BoxDecoration(
                                          //
                                          //   image: DecorationImage(
                                          //     image: AssetImage('assets/images/new_ui/login.png'), // Replace with your image path
                                          //     fit: BoxFit.fill,
                                          //   ),
                                          // ),

                                        ),
                                        Expanded(child: Icon(Icons.person,size: isMobile?50:50,color: Colors.white,)),
                                        // SizedBox(width: 15), // Add spacing between image and text
                                        // Right side: Text
                                        Expanded(
                                          child: Align(
                                            alignment: Alignment.centerLeft,
                                            child: Text(
                                              L10n.translate('LOGIN'),
                                              style: TextStyle(
                                                color: Colors.white,
                                                  fontSize: isMobile?15:30,
                                                  fontWeight: FontWeight.bold
                                              ),
                                            ),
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

                      ),
                    ],
                  ),
                  Row(
                    children: [
                      Expanded(
                        child:Material(
                          color: Colors.transparent,
                          child: InkWell(
                            onTap: (){
                              print("WD CARD");
                              Navigator.push(context, MaterialPageRoute(builder: (context)=>CardScreen(isMobile:isMobile, isPax: widget.isPax,)));

                            },
                            splashColor: Colors.white.withOpacity(0.5), // Customize splash color
                            highlightColor: Colors.white.withOpacity(0.2), // Customize highlight color
                            borderRadius: BorderRadius.circular(50.0), // Match with the Card's borderRadius
                            child: Padding(
                              padding: isMobile?EdgeInsets.only(right: 10,left: 10):EdgeInsets.only(right: 20,left: 20),
                              child: Container(
                                height: isMobile?100:100,
                                width: isMobile?80:40,
                                child: Card(
                                  color: Colors.orange,
                                  shape: RoundedRectangleBorder(
                                    borderRadius: BorderRadius.circular(50.0), // Adjust the value as needed
                                  ),
                                  elevation: 4, // Adjust the shadow if needed
                                  child: Padding(
                                    padding: const EdgeInsets.all(16.0),
                                    child: Row(
                                      crossAxisAlignment: CrossAxisAlignment.center,
                                      mainAxisAlignment: MainAxisAlignment.center,
                                      children: [
                                        // Left side: Image
                                        // Container(
                                        //   width: isMobile?60:100,
                                        //   height: isMobile?60:100,
                                        //   decoration: BoxDecoration(
                                        //     image: DecorationImage(
                                        //       image: AssetImage('assets/images/new_ui/card.png'), // Replace with your image path
                                        //       fit: BoxFit.fill,
                                        //     ),
                                        //   ),
                                        // ),


                                        // Right side: Text
                                        Expanded(
                                          child: Align(
                                            alignment: Alignment.centerRight,
                                            child: Text(
                                              L10n.translate('CARD'),
                                              style: TextStyle(
                                                  color: Colors.white,
                                                  fontSize: isMobile?15:30,
                                                  fontWeight: FontWeight.bold
                                              ),
                                            ),
                                          ),
                                        ),
                                        Expanded(child: Icon(Icons.credit_card,size: isMobile?50:50,color: Colors.white,)),
                                      ],
                                    ),
                                  ),
                                ),
                              ),
                            ),
                          ),
                        ),

                      ),
                      Expanded(
                        child: Material(
                          color: Colors.transparent,
                          child: InkWell(
                            onTap: () {
                              Navigator.push(
                                context,
                                MaterialPageRoute(builder: (context) => AEPSScreen(isMobile: isMobile,isPax: isPax,)),
                              );
                            },
                            splashColor: Colors.white.withOpacity(0.5), // Customize splash color
                            highlightColor: Colors.white.withOpacity(0.2), // Customize highlight color
                            borderRadius: BorderRadius.circular(50.0), // Match with the Card's borderRadius
                            child: Padding(
                              padding: isMobile
                                  ? EdgeInsets.only(right: 10, left: 10)
                                  : EdgeInsets.only(right: 20, left: 20),
                              child: Container(
                                height: isMobile ? 100 : 100,
                                width: isMobile ? 80 : 40,
                                child: Card(
                                  color: Colors.orange,
                                  shape: RoundedRectangleBorder(
                                    borderRadius: BorderRadius.circular(50.0), // Adjust the value as needed
                                  ),
                                  elevation: 4, // Adjust the shadow if needed
                                  child: Padding(
                                    padding: const EdgeInsets.all(16.0),
                                    child: Row(
                                      crossAxisAlignment: CrossAxisAlignment.center,
                                      mainAxisAlignment: MainAxisAlignment.center,
                                      children: [
                                        Expanded(child: Icon(Icons.fingerprint, color: Colors.white, size: isMobile?50:50,)),
                                        Expanded(
                                          child: Text(
                                            L10n.translate('AADHAAR'),
                                            style: TextStyle(
                                              color: Colors.white,
                                              fontSize: isMobile ? 15 : 30,
                                              fontWeight: FontWeight.bold,
                                            ),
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
                      ),


                    ],
                  )

                ],
              ),
            ),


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
