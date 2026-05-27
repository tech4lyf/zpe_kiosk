import 'package:audioplayers/audioplayers.dart';
import 'package:flutter/cupertino.dart';
import 'package:flutter/material.dart';
import 'package:shared_preferences/shared_preferences.dart';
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
  bool isRetSet=false;
  final TextEditingController _retailerIdController = TextEditingController();
  final TextEditingController _machineIdController = TextEditingController();
  final TextEditingController _mpinController = TextEditingController();
  String retailerId = "";
  String machineId = "";
  String mpin = "";

  @override
  void initState() {
    // TODO: implement initState
    super.initState();
    getRetInfo();
  }
  bool isMobile=false;


    Future<void> getRetInfo()
    async {
      SharedPreferences prefs = await SharedPreferences.getInstance();
      setState(() {
        isRetSet = prefs.getBool('isRetSet') ?? false;
      });

    }

  @override
  Widget build(BuildContext context) {
    isMobile = MediaQuery.of(context).size.width < 600;
    print("isMobile:$isMobile");
    print("isMobile:${MediaQuery.of(context).size.width}");
    return isRetSet?ZpeMainWidget():RetSetup();
  }

  Widget ZpeMainWidget()
  {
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

                    child: Image.asset("assets/images/new_ui/zpe_new_atm_logo.png",height: isMobile?200:500,)
                ),
                SizedBox(height: 100,),
                InkWell(
                  onTap: () async {

                    final player = AudioPlayer();
                    await player.play(AssetSource("audio/zpe_welcome_eng.mp3")).then((value){
                      Navigator.push(context, MaterialPageRoute(builder: (context)=>PhoneEntry(isMobile:isMobile)));
                    });


                    // Navigator.push(context, MaterialPageRoute(builder: (context)=>PhoneEntry()));
                  },
                  child: Card(
                    color: AppColors.orange,
                    shape: RoundedRectangleBorder(
                      borderRadius: BorderRadius.circular(30.0), // Adjust the value as needed
                    ),
                    child: Padding(
                      padding: isMobile?EdgeInsets.only(left: 20,right: 20,top: 10,bottom: 10):EdgeInsets.only(left: 50,right: 50,top: 20,bottom: 20),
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

  Widget RetSetup()
  {
    return Scaffold(
      appBar: AppBar(
        title: Text('Retailer Information'),
      ),
      body: Padding(
        padding: EdgeInsets.all(16.0),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Text(
              'Retailer ID:',
              style: TextStyle(fontSize: 16.0),
            ),
            TextFormField(
              controller: _retailerIdController,
              decoration: InputDecoration(
                hintText: 'Enter Retailer ID',
              ),
            ),
            isMobile?SizedBox():SizedBox(height: 20.0),
            isMobile?SizedBox():Text(
              'Machine ID:',
              style: TextStyle(fontSize: 16.0),
            ),
            isMobile?SizedBox():TextFormField(
              controller: _machineIdController,
              decoration: InputDecoration(
                hintText: 'Enter machine ID',
              ),
            ),
            SizedBox(height: 20.0),
            Text(
              'MPIN:',
              style: TextStyle(fontSize: 16.0),
            ),
            TextFormField(
              controller: _mpinController,
              obscureText: true,
              decoration: InputDecoration(
                hintText: 'Enter MPIN',
              ),
            ),
            SizedBox(height: 40.0),
            Center(
              child: ElevatedButton(
                onPressed: () {
                  // Process the retailer information here
                  retailerId = _retailerIdController.text;
                  machineId = _machineIdController.text;
                  mpin = _mpinController.text;

                  retailerId=retailerId.toUpperCase();
                  // Do something with the data, like saving it to a database
                  print('Retailer ID: $retailerId');
                  print('Machine ID: $machineId');
                  print('MPIN: $mpin');

                  writeSP();
                },
                child: Text('Save'),
              ),
            ),
          ],
        ),
      ),
    );
  }

  Future<void> writeSP()
  async {
    SharedPreferences prefs = await SharedPreferences.getInstance();
    prefs.setString('rId', retailerId!); //
    prefs.setString('mId', machineId!); //
    prefs.setString('mPin', mpin!); //
    prefs.setBool('isRetSet', true!); //

    Navigator.pushAndRemoveUntil(
      context,
      MaterialPageRoute(builder: (context) => ZpeMain()),
          (route) => false, // Remove all routes in the stack
    );
  }
}
