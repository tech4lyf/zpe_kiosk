import 'package:audioplayers/audioplayers.dart';
import 'package:flutter/cupertino.dart';
import 'package:flutter/material.dart';
import 'package:zpe_kiosk/constants/constants.dart';
import 'package:zpe_kiosk/views/mainScreen.dart';
import 'package:zpe_kiosk/views/phoneEntry.dart';
import 'package:zpe_kiosk/views/settings.dart';

void main()
{
  runApp(MaterialApp(
    debugShowCheckedModeBanner: false,
    home: ZpeMain(),
  ));
}

class ZpeMain extends StatefulWidget {
  const ZpeMain({super.key});

  @override
  State<ZpeMain> createState() => _ZpeMainState();
}

class _ZpeMainState extends State<ZpeMain> {
  @override
  Widget build(BuildContext context) {
    return Scaffold(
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
            crossAxisAlignment: CrossAxisAlignment.center,
            children:[
            GestureDetector(
                onLongPress: (){
                  Navigator.push(context, MaterialPageRoute(builder: (context)=>PinPage()));
                },

                child: Image.asset("assets/images/new_ui/zpe_new_atm_logo.png",height: 500,)
            ),
              SizedBox(height: 100,),
              InkWell(
                onTap: () async {

                  final player = AudioPlayer();
                  await player.play(AssetSource("audio/zpe_welcome_eng.mp3")).then((value){

                    Navigator.push(context, MaterialPageRoute(builder: (context)=>PhoneEntry()));
                  });


                  // Navigator.push(context, MaterialPageRoute(builder: (context)=>PhoneEntry()));
                },
                child: Card(
                  color: AppColors.orange,
                  shape: RoundedRectangleBorder(
                    borderRadius: BorderRadius.circular(30.0), // Adjust the value as needed
                  ),
                   child: Padding(
                     padding: EdgeInsets.only(left: 50,right: 50,top: 20,bottom: 20),
                     child: Column(
                          crossAxisAlignment: CrossAxisAlignment.center,
                          children: [
                            Row(
                              mainAxisSize: MainAxisSize.min,
                              children: [Text(
                                'Start ATM',
                                style: TextStyle(
                                  fontWeight: FontWeight.bold,
                                  fontSize: 18,
                                  color: AppColors.primaryColor
                                ),
                              ),
                                SizedBox(width: 10,),
                                Image.asset("assets/images/new_ui/arrow_right.png",height: 40,)
                     ]
                            ),
                          ]
                      ),
                   ),
                ),
              ),
                ]
          ),

        ),
      ),
    );
  }
}
