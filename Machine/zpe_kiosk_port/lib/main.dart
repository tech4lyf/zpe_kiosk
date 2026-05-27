import 'dart:async';

import 'package:audioplayers/audioplayers.dart';
import 'package:back_button_interceptor/back_button_interceptor.dart';
import 'package:flutter/cupertino.dart';
import 'package:flutter/material.dart';
import 'package:flutter/services.dart';
import 'package:flutter/widgets.dart';
import 'package:flutter_localizations/flutter_localizations.dart';
import 'package:shared_preferences/shared_preferences.dart';
import 'package:zpe_kiosk/constants/constants.dart';
import 'package:zpe_kiosk/helpers/apihandler.dart';
import 'package:zpe_kiosk/helpers/disp_errors.dart';
import 'package:zpe_kiosk/helpers/toast.dart';
import 'package:zpe_kiosk/views/mainScreen.dart';
import 'package:zpe_kiosk/views/phoneEntry.dart';
import 'package:zpe_kiosk/views/settings.dart';
import 'package:hardware_buttons_find_flutter/hardware_buttons_find_flutter_method_channel.dart' as HardwareButtons;

import 'helpers/ino.dart';
import 'l10n/l10n.dart';


void main()
{
  WidgetsFlutterBinding.ensureInitialized();
  SystemChrome.setEnabledSystemUIMode(SystemUiMode.immersiveSticky);
  runApp(ZpeApp());
}

class ZpeApp extends StatefulWidget {
  const ZpeApp({super.key});
  static void setLocale(BuildContext context, Locale newLocale) {
    _ZpeAppState? state = context.findAncestorStateOfType<_ZpeAppState>();
    state?.setLocale(newLocale);
  }

  @override
  State<ZpeApp> createState() => _ZpeAppState();
}

class _ZpeAppState extends State<ZpeApp> {
  Locale? _locale;
  void setLocale(Locale locale) {
    setState(() {
      _locale = locale;
    });
  }

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      localizationsDelegates: [
        GlobalMaterialLocalizations.delegate,
        GlobalWidgetsLocalizations.delegate,
        GlobalCupertinoLocalizations.delegate,
      ],
      supportedLocales: [
        Locale('en'), // English
        Locale('ta'), // Spanish
        Locale('hi'), // Spanish
      ],
      locale: _locale,
      debugShowCheckedModeBanner: false,
      home: ZpeMain(),
    );
  }
}


class ZpeMain extends StatefulWidget {

  const ZpeMain({super.key});

  @override
  State<ZpeMain> createState() => _ZpeMainState();
}

class _ZpeMainState extends State<ZpeMain> {

  StreamSubscription<String>? _buttonSubscription;

  bool isRetSet=false;
  String _rId="";
  final TextEditingController _retailerIdController = TextEditingController();
  final TextEditingController _retailerPhoneController = TextEditingController();
  final TextEditingController _machineIdController = TextEditingController();
  final TextEditingController _mpinController = TextEditingController();
  String retailerId = "";
  String retailerPhone = "";
  String machineId = "";
  String mpin = "";

  ApiHandler apiHandler=ApiHandler();
  String? _latestHardwareButtonEvent;


  @override
  void initState() {
    // TODO: implement initState
    super.initState();
    BackButtonInterceptor.add(myInterceptor);
    getRetInfo();
    startHW();
  }

  void startHW(){
    print("STARTHW");
    _buttonSubscription = HardwareButtons.buttonEvents?.listen((event) {
      print("STARTHW${_buttonSubscription!.isPaused}");
      setState(() {
        _latestHardwareButtonEvent = event.toString();
        print("KEYPRESS:${event.toString()}");
      });
    });
  }
  bool isMobile=false;
  bool isPax=false;
  bool isPort=false;


    Future<void> getRetInfo()
    async {
      SharedPreferences prefs = await SharedPreferences.getInstance();
      setState(() {
        isRetSet = prefs.getBool('isRetSet') ?? false;
        _rId = prefs.getString('rId') ?? "";
        print("RETAILERINMACHINE:$_rId");
      });

    }

  Locale? _selectedLocale;


  @override
  Widget build(BuildContext context) {
    isMobile = MediaQuery.of(context).size.width < 650;
    isPax = MediaQuery.of(context).size.width < 361;
    isPort = MediaQuery.of(context).size.width < 1052;
    print("isMobile:$isMobile");
    print("isPax:$isPax");
    print("isMobile:${MediaQuery.of(context).size.width}");
    print("isPax:${MediaQuery.of(context).size.width}");
    return isRetSet?ZpeMainWidget():RetSetup();
  }
  bool myInterceptor(bool stopDefaultButtonEvent, RouteInfo info) {
    print("BACK BUTTON!"); // Do some stuff.
    return true;
  }

  Widget ZpeMainWidget()
  {
    return GestureDetector(
      behavior: HitTestBehavior.translucent,
      onTap: () => InactivityHandler.instance.resetTimer(context),
      onPanDown: (_) => InactivityHandler.instance.resetTimer(context,),
      child: Scaffold(
        body: Container(
          decoration: BoxDecoration(
            image: DecorationImage(
              image: AssetImage('assets/images/new_ui/main_bg.png',),
              fit: BoxFit.cover,
            ),
          ),
          child: Center(
            child: Row(
                mainAxisAlignment: MainAxisAlignment.center,
                crossAxisAlignment: CrossAxisAlignment.center,
                children:[
                  GestureDetector(
                      onLongPress: (){
                        Navigator.push(context, MaterialPageRoute(builder: (context)=>PinPage()));
                      },

                      child: Image.asset("assets/images/new_ui/zpe_new_atm_logo.png",height: isMobile?200:500,)
                  ),
                  SizedBox(width: 100,),
                  Column(
                    mainAxisAlignment: MainAxisAlignment.center,
                    children: [
                      SizedBox(
                        height: 100,
                        width:300,
                        child: InkWell(
                          onTap: () async {
                            final player = AudioPlayer();
                            // await player.play(AssetSource("audio/zpe_welcome_eng.mp3")).then((value){
                            //   Navigator.push(context, MaterialPageRoute(builder: (context)=>PhoneEntry(isMobile:isMobile,isPax:isPax,isPort:isPort)));
                            // });
                            String code="";
                            readDispError().then((value){
                              code=value.toString();
                              print("ECODEMAIN::$code");
                              print("ECODEMAIN::${code!=""}");
                            }).then((value) async {
                              if(code!="") {
                                dialog(msg: "${getErrorFromCode(code)}($code)\nContact Machine Retatiler", isError: true, context: context);
                              }
                              else{
                                _setLocale(Locale('ta', ''));
                                await player.play(
                                    AssetSource("audio/zpe_welcome_eng.mp3")).then((
                                    value) {
                                  Navigator.push(context, MaterialPageRoute(builder: (
                                      context) =>
                                      PhoneEntry(isMobile: isMobile, isPax: isPax,isPort:isPort)));
                                });
                              }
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
                                          'தமிழ்',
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
                      ),
                      SizedBox(
                        height: 100,
                        width:300,
                        child: InkWell(
                          onTap: () async {

                            final player = AudioPlayer();
                            // await player.play(AssetSource("audio/zpe_welcome_eng.mp3")).then((value){
                            //   Navigator.push(context, MaterialPageRoute(builder: (context)=>PhoneEntry(isMobile:isMobile,isPax:isPax,isPort:isPort)));
                            // });

                            String code="";
                            readDispError().then((value){
                              code=value.toString();
                              print("ECODEMAIN::$code");
                              print("ECODEMAIN::${code!=""}");
                            }).then((value) async {
                              if(code!="") {
                                dialog(msg: "${getErrorFromCode(code)}($code)\nContact Machine Retatiler", isError: true, context: context);
                              }
                              else{
                                _setLocale(Locale('en', ''));
                                await player.play(
                                    AssetSource("audio/zpe_welcome_eng.mp3")).then((
                                    value) {
                                  Navigator.push(context, MaterialPageRoute(builder: (
                                      context) =>
                                      PhoneEntry(isMobile: isMobile, isPax: isPax,isPort:isPort)));
                                });
                              }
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
                                  mainAxisAlignment: MainAxisAlignment.center,
                                  crossAxisAlignment: CrossAxisAlignment.center,
                                  children: [
                                    Row(
                                        mainAxisSize: MainAxisSize.min,
                                        children: [Text(
                                          'ENGLISH',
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
                      ),

                      SizedBox(
                        height: 100,
                        width:300,
                        child: InkWell(
                          onTap: () async {

                            final player = AudioPlayer();
                            // await player.play(AssetSource("audio/zpe_welcome_eng.mp3")).then((value){
                            //   Navigator.push(context, MaterialPageRoute(builder: (context)=>PhoneEntry(isMobile:isMobile,isPax:isPax,isPort:isPort)));
                            // });

                            String code="";
                            readDispError().then((value){
                              code=value.toString();
                              print("ECODEMAIN::$code");
                              print("ECODEMAIN::${code!=""}");
                            }).then((value) async {
                              if(code!="") {
                                dialog(msg: "${getErrorFromCode(code)}($code)\nContact Machine Retatiler", isError: true, context: context);
                              }
                              else{
                                _setLocale(Locale('hi', ''));

                                await player.play(
                                    AssetSource("audio/zpe_welcome_eng.mp3")).then((
                                    value) {
                                  Navigator.push(context, MaterialPageRoute(builder: (
                                      context) =>
                                      PhoneEntry(isMobile: isMobile, isPax: isPax,isPort:isPort)));
                                });
                              }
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
                                          'हिन्दी',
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
                      ),
                    ],
                  ),
                ]
            ),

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
      body: SingleChildScrollView(
        child: Padding(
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
                onChanged: (value){
                  _retailerIdController.text=value.toUpperCase();
                },
                decoration: InputDecoration(
                  hintText: 'Enter Retailer ID',
                ),
              ),
              isMobile?SizedBox():SizedBox(height: 20.0),
              TextFormField(
                keyboardType: TextInputType.number,
                controller: _retailerPhoneController,
                // onChanged: (value){
                //   _retailerPhoneController.text=value.toUpperCase();
                // },
                decoration: InputDecoration(
                  hintText: 'Enter Retailer Phone',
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
                maxLength: 6,
                controller: _mpinController,
                keyboardType: TextInputType.number,
                obscureText: true,
                decoration: InputDecoration(
                  counterText: "",
                  hintText: L10n.translate('Enter MPIN'),
                ),
              ),
              SizedBox(height: 40.0),
              Center(
                child: ElevatedButton(
                  onPressed: () {
                    // Process the retailer information here
                    retailerId = _retailerIdController.text;
                    retailerPhone = _retailerPhoneController.text;
                    machineId = _machineIdController.text;
                    mpin = _mpinController.text;
        
                    retailerId=retailerId.toUpperCase();
                    // Do something with the data, like saving it to a database
                    print('Retailer ID: $retailerId');
                    print('Machine ID: $machineId');
                    print('MPIN: $mpin');
        
                    validate();
                  },
                  child: Text('Save'),
                ),
              ),
            ],
          ),
        ),
      ),
    );
  }

  Future<void> validate() async {

      if(retailerId=="")
        {
          toast("Please enter Retailer ID");
        }
      else if(retailerPhone=="")
      {
        toast("Please enter Phone Number");
      }
      else if(mpin=="")
        {
          toast("Please enter MPIN");
        }

      else if(mpin.length<6)
      {
        toast("MPIN must be 6 Digits");
      }
      Map<String,dynamic> retResp=await apiHandler.verifyRetailer(retailerId, mpin);
      print(retResp);
      if(retResp['status']==true){
        toast("Login Success");
        print(retResp['fingpay_details']['merchant_pin']);
        writeSP(retailerId, mpin,retResp['fingpay_details']['merchant_pin']);
      }
      else{
        toast("${retResp['status_desc']}");
      }
    // writeSP();
  }

  Future<void> writeSP(String retId,String mpin,String cmpin)
  async {
    SharedPreferences prefs = await SharedPreferences.getInstance();
    prefs.setString('rId', retailerId!); //
    prefs.setString('rPhone', retailerPhone!); //
    prefs.setString('mId', machineId!); //
    prefs.setString('mPin', mpin!); //
    prefs.setString('cardMPin', cmpin!); //
    prefs.setBool('isRetSet', true!); //

    Navigator.pushAndRemoveUntil(
      context,
      MaterialPageRoute(builder: (context) => ZpeMain()),
          (route) => false, // Remove all routes in the stack
    );
  }

  @override
  void dispose() {
    super.dispose();
    _buttonSubscription?.cancel();
  }

  Future<void> _setLocale(Locale locale) async {
    await L10n.load(locale); // Load the corresponding JSON file
    setState(() {
      _selectedLocale = locale;
      ZpeApp.setLocale(context, _selectedLocale!);
    });
  }
}
