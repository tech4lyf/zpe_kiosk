import 'package:flutter/material.dart';
import 'package:flutter/services.dart';
import 'package:shared_preferences/shared_preferences.dart';
import 'package:zpe_kiosk/constants/constants.dart';
import 'package:zpe_kiosk/helpers/EmbeddedHelper.dart';
import 'package:zpe_kiosk/helpers/disp_errors.dart';
import 'package:zpe_kiosk/helpers/dispenser.dart';
import 'package:zpe_kiosk/helpers/toast.dart';
import 'package:zpe_kiosk/views/set_dashboard.dart';

class PinPage extends StatefulWidget {
  @override
  _PinPageState createState() => _PinPageState();
}

class _PinPageState extends State<PinPage> {
  String enteredPin = '';
  String _rPin = '';






  Future<void> getSP() async {
    SharedPreferences prefs = await SharedPreferences.getInstance();
    setState(() {
      _rPin = prefs.getString('mPin') ?? ''; // Provide a default value if key is not present
      print("RPIN::$_rPin");
    });
  }

  void _checkPinAndNavigate(BuildContext context) {
    // For simplicity, assuming the correct PIN is '1234'
    if (enteredPin == '$_rPin') {
      Navigator.pushReplacement(
        context,
        MaterialPageRoute(builder: (context) => SettingsHome()),
      );
    } else {
      // Show an error message or handle incorrect PIN
      ScaffoldMessenger.of(context).showSnackBar(
        SnackBar(
          content: Text('Incorrect PIN. Please try again.'),
        ),
      );
    }
  }

  @override
  void initState() {
    // TODO: implement initState
    super.initState();
    getSP();
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: Text('Enter PIN'),
      ),
      body: Scaffold(
        body: Center(

          child: Column(
            crossAxisAlignment: CrossAxisAlignment.center,
            mainAxisAlignment: MainAxisAlignment.center,
            children: [
              Text("Enter PIN"),
              SizedBox(
                width: 400,
                child: TextField(
                  obscureText: true,
                  keyboardType: TextInputType.number,
                  textAlign: TextAlign.center,
                  maxLength: 6,
                  onChanged: (value) {
                    setState(() {
                      enteredPin = value;
                    });
                  },
                ),
              ),
              SizedBox(height: 20),
              ElevatedButton(
                onPressed: () => _checkPinAndNavigate(context),
                child: Text('Submit'),
              ),
            ],
          ),
        ),
      ),
    );
  }
}

class SettingsPage extends StatefulWidget {
  const SettingsPage({super.key});

  @override
  State<SettingsPage> createState() => _SettingsPageState();
}

class _SettingsPageState extends State<SettingsPage> {
  String? selectedOption;


  Future<void> _loadSavedOption() async {
    SharedPreferences prefs = await SharedPreferences.getInstance();
    setState(() {
      selectedOption = prefs.getString('selected_option') ?? 'Morefun'; // Default to PAX
    });
  }

  Future<void> _saveOption(String option) async {
    SharedPreferences prefs = await SharedPreferences.getInstance();
    await prefs.setString('selected_option', option);
  }
  TextEditingController _paxIpCon=TextEditingController();

  @override
  void initState() {
    // TODO: implement initState
    super.initState();
    _loadSavedOption();
  }


  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      debugShowCheckedModeBanner: false,
      home: DefaultTabController(
        length: 4, // Number of tabs
        child: Scaffold(
          appBar: AppBar(
            actions: [
              IconButton(onPressed: (){
                Navigator.pop(context);
              }, icon: Icon(Icons.close))
            ],
            title: Text('Settings'),
            bottom: TabBar(
              tabs: [
                Tab(text: 'Dispenser Settings'),
                Tab(text: 'Acceptor Settings'),
                Tab(text: 'Door Lock Settings'),
                Tab(text: 'Card Settings'),
              ],
            ),
          ),
          body: TabBarView(
            children: [
              // Content for Tab 1
              Center(
                child: DispenserSetup(),
              ),
              // Content for Tab 2
              Center(
                child: AcceptorSetup(),
              ),
              // Content for Tab 3
              Center(
                child: LockScreen(),
              ),
              Center(

                child: Column(
                  children: [

                    TextField(
                        controller: _paxIpCon,
                      keyboardType: TextInputType.number,
                      decoration: InputDecoration(
                        label: Text("Pax IP"),
                      ),
                        ),

                    Column(
                      children: <Widget>[
                        RadioListTile<String>(
                          title: const Text('Morefun'),
                          value: 'Morefun',
                          groupValue: selectedOption,
                          onChanged: (String? value) {
                            setState(() {
                              selectedOption = value;
                              _saveOption(value!);
                            });
                          },
                        ),
                        RadioListTile<String>(
                          title: const Text('Wiseasy'),
                          value: 'Wiseasy',
                          groupValue: selectedOption,
                          onChanged: (String? value) {
                            setState(() {
                              selectedOption = value;
                              _saveOption(value!);
                            });
                          },
                        ),
                      ],
                    ),


                    ElevatedButton(onPressed: () async {
                      if(_paxIpCon.text!="") {
                        SharedPreferences prefs = await SharedPreferences
                            .getInstance();
                        prefs.setString('paxIp', _paxIpCon.text!);
                      }
                      else{
                        toast("Enter PAX IP");
                      }

                    }, child: Text("Set Pax IP"))



                  ],
                ),
              ),
            ],
          ),
        ),
      ),
    );
  }
}


class DispenserSetup extends StatefulWidget {
  @override
  _DispenserSetupState createState() => _DispenserSetupState();
}

class _DispenserSetupState extends State<DispenserSetup> {
  String selectedCurrency = '100';
  String rPin = '';
  int upperDenomination = 0;
  int lowerDenomination = 0;
  int numberOfUpperNotes = 0;
  int numberOfLowerNotes = 0;
  int minVal = 0;
  int total = 0;

  @override
  void initState() {
    // TODO: implement initState
    super.initState();

    getSP();
  }


    Future<void> getSP() async {
      SharedPreferences prefs = await SharedPreferences.getInstance();
      setState(() {
        numberOfUpperNotes = prefs.getInt('numberOfUpperNotes') ?? 0; // Provide a default value if key is not present
        numberOfLowerNotes = prefs.getInt('numberOfLowerNotes') ?? 0; // Provide a default value if key is not present
        upperDenomination = prefs.getInt('upperDen') ?? 0; // Provide a default value if key is not present
        lowerDenomination = prefs.getInt('lowerDen') ?? 0; // Provide a default value if key is not present
        print("UD:$upperDenomination||LD:$lowerDenomination");
        minVal = prefs.getInt('minVal') ?? 0; // Provide a default value if key is not present
        total = prefs.getInt('total') ?? 0; // Provide a default value if key is not present
        rPin = prefs.getString('mPin') ?? ''; // Provide a default value if key is not present
      });

  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: Text('Settings'),
      ),
      body: SingleChildScrollView(
        child: Padding(
          padding: const EdgeInsets.all(16.0),
          child: Column(
            children:[ Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                Row(
                  mainAxisAlignment: MainAxisAlignment.center,
                  crossAxisAlignment: CrossAxisAlignment.center,
                  children: [
                    Text("Withdraw Setup",style: TextStyle(fontSize: 20,fontWeight: FontWeight.bold),),
                  ],
                ),
                Text(
                  'Upper Denomination',
                  style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold),
                ),
                DropdownButtonFormField<String>(
                  value: upperDenomination.toString(),
                  onChanged: (value) {
                    setState(() {
        
                      selectedCurrency = value!;
                      upperDenomination = int.parse(value);
                    });
                  },
                  items: ['0','100', '200', '500']
                      .map((currency) => DropdownMenuItem(
                    value: currency,
                    child: Text(currency),
                  ))
                      .toList(),
                ),
                SizedBox(height: 20),
            Text(
              'No. of Notes($numberOfUpperNotes)',
              style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold),
            ),
            TextFormField(
              keyboardType: TextInputType.number,
              onChanged: (value) {
                setState(() {
                  numberOfUpperNotes = int.tryParse(value) ?? 0;
                });
              },
              decoration: InputDecoration(
                hintText: 'Enter number of notes',
              ),
            ),
                SizedBox(height: 20),
                Text(
                  'Total Upper Amount',
                  style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold),
                ),
                Text(
                  'Total: \₹${upperDenomination * numberOfUpperNotes }',
                  style: TextStyle(fontSize: 16),
                ),
                Divider(height: 50,),
                SizedBox(height: 20),
                Text(
                  'Lower Denomination',
                  style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold),
                ),
                DropdownButtonFormField<int>(
                  value: lowerDenomination,
                  onChanged: (value) {
                    setState(() {
                      lowerDenomination = value!;
                    });
                  },
                  items: [0,100,200,500]
                      .map((denomination) => DropdownMenuItem(
                    value: denomination,
                    child: Text('$denomination'),
                  ))
                      .toList(),
                ),
                SizedBox(height: 20),
                Text(
                  'No. of Notes ($numberOfLowerNotes)',
                  style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold),
                ),
                TextFormField(
                  keyboardType: TextInputType.number,
                  onChanged: (value) {
                    setState(() {
                      numberOfLowerNotes = int.tryParse(value) ?? 0;
                    });
                  },
                  decoration: InputDecoration(
                    hintText: 'Enter number of notes',
                  ),
                ),
                SizedBox(height: 20),
                Text(
                  'Total Lower Amount',
                  style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold),
                ),
        
                Text(
                  'Total: \₹${lowerDenomination  * numberOfLowerNotes}',
                  style: TextStyle(fontSize: 16),
                ),
                SizedBox(height: 20),
                Divider(height: 50,),
                SizedBox(height: 20),
                Text(
                  'Break-Off Amount',
                  style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold),
                ),
                TextFormField(
                  keyboardType: TextInputType.number,
                  onChanged: (value) {
                    setState(() {
                      minVal = int.tryParse(value) ?? 0;
                    });
                  },
                  decoration: InputDecoration(
                    hintText: 'Enter Break-Off Amount',
                  ),
                ),
                Text(
                  'Over All Amount',
                  style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold),
                ),
                Text(
                  'Total: \₹${total}',
                  style: TextStyle(fontSize: 16),
                ),
        
                Center(child: ElevatedButton(onPressed: () async {
                  SharedPreferences prefs = await SharedPreferences.getInstance();
                  setState(() {
                    total=(upperDenomination * numberOfUpperNotes)+(lowerDenomination*numberOfLowerNotes);
                     prefs.setInt('upperDen',upperDenomination); // Provide a default value if key is not present
                     prefs.setInt('numberOfUpperNotes',numberOfUpperNotes); // Provide a default value if key is not present
                     prefs.setInt('lowerDen',lowerDenomination); // Provide a default value if key is not present
                     prefs.setInt('numberOfLowerNotes',numberOfLowerNotes); // Provide a default value if key is not present
                     prefs.setInt('minVal',minVal); // Provide a default value if key is not present
                     prefs.setInt('total',total); // Provide a default value if key is not present
                  });
        
                }, child: Text("Set"))),

                Row(
                  children: [
                    ElevatedButton(onPressed: (){
                      DispenseHelper dispenseHelper=DispenseHelper(callback: (String fb){
                        print("DISPFB::$fb");
                        if(fb!="31"){
                          dialog(msg: getErrorFromCode(fb), isError: true, context: context);
                        }

                      });
                      dispenseHelper.dispense("700");

                    }, child: Text("Dispense")),
                    ElevatedButton(onPressed: (){
                      writeDispError("");
                      toast("Dispenser Error Reset Done");
                    }, child: Text("Reset ERROR")),
                  ],
                )

              ],
            ),
              SizedBox(
                height: 20,
              ),
            Column(
              children: [
                Row(
                  mainAxisAlignment: MainAxisAlignment.center,
                  crossAxisAlignment: CrossAxisAlignment.center,
                  children: [
                    Text("Deposit Setup",style: TextStyle(fontSize: 20,fontWeight: FontWeight.bold),),
                  ],
                ),
        
              ],
            )
            ]
          ),
        ),
      ),
    );
  }
}

class AcceptorSetup extends StatefulWidget {
  const AcceptorSetup({super.key});

  @override
  State<AcceptorSetup> createState() => _AcceptorSetupState();
}

class _AcceptorSetupState extends State<AcceptorSetup> {

  int count500=0;
  int count100=0;
  int count200=0;
  int countTot=0;
  int countTotAmt=0;
  bool walletDepositSwitch=false;
  bool isSwitched = false;

  @override
  void initState() {
    // TODO: implement initState
    super.initState();
    getSP();
  }
  Future<void> toggleSwitch(bool value) async {
    SharedPreferences prefs = await SharedPreferences.getInstance();
    prefs.setBool('walletDepositSwitch', !isSwitched); //
    setState(() {
      isSwitched = value;
      print('Switch is now1 ${isSwitched ? "ON" : "OFF"}');

    });
  }
  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: Column(
        mainAxisAlignment: MainAxisAlignment.center,
        crossAxisAlignment: CrossAxisAlignment.center,
        children: [

      Padding(
      padding: const EdgeInsets.all(0),
      child: Column(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          Center(
            child: Text(
              'Denomination',
              style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold),
            ),
          ),
          SizedBox(height: 10),
          Center(
            child: DataTable(
              columns: [
                DataColumn(label: Text('Denomination')),
                DataColumn(label: Text('Count of Notes')),
                DataColumn(label: Text('Amount')),
              ],
              rows: [
                DataRow(cells: [
                  DataCell(Text('100')),
                  DataCell(
                    Text("$count100")
                  ),
                  DataCell(
                      Text("${count100*100}")
                  ),
                ]),
                DataRow(cells: [
                  DataCell(Text('200')),
                  DataCell(
                      Text("$count200")
                  ),
                  DataCell(
                      Text("${count200*200}")
                  ),
                ]),
                DataRow(cells: [
                  DataCell(Text('500')),
                  DataCell(
                      Text("$count500")
                  ),
                  DataCell(
                      Text("${count500*500}")
                  ),
                ]),
                DataRow(cells: [
                  DataCell(Text('Total')),
                  DataCell(
                      Text("$countTot")
                  ),
                  DataCell(
                      Text("${count100*100+count200*200+count500*500}")
                  ),
                ]),
              ],
            ),
          ),
          SizedBox(height: 20,),
          Center(child: ElevatedButton(onPressed: () async {
            SharedPreferences prefs = await SharedPreferences.getInstance();
            prefs.setInt('acTotal', 0); // Provide a default value if key is not present
            prefs.setInt('tot500', 0); // Provide a default value if key is not present
            prefs.setInt('tot200', 0); // Provide a default value if key is not present
            prefs.setInt('tot100', 0); // Provide a default value if key is not present

          }, child: Text("Reset"))),
          Center(
            child: Row(
              mainAxisAlignment: MainAxisAlignment.center,
              crossAxisAlignment: CrossAxisAlignment.center,
              children: [
                Switch(
                  value: isSwitched,
                  onChanged: toggleSwitch,
                    // =walletDepositSwitch;
                ),Text("${isSwitched==false?"Disable":"Enable"} Wallet Deposit")
              ],
            ),
          )
        ],
      ),
      )

        ],
      ),
    );
  }

  Future<void> getSP() async {
    SharedPreferences prefs = await SharedPreferences.getInstance();
    setState(() {
      count500 = prefs.getInt('tot500') ?? 0; // Provide a default value if key is not present
      count200 = prefs.getInt('tot200') ?? 0; // Provide a default value if key is not present
      count100 = prefs.getInt('tot100') ?? 0; // Provide a default value if key is not present
      walletDepositSwitch = prefs.getBool('walletDepositSwitch') ?? false; // Provide a default value if key is not present
      countTot=count100+count200+count500;
      countTotAmt=(count500*500)+(count200*200)+(count100*100);
      setState(() {
        isSwitched=walletDepositSwitch;

      });
    });

  }
}

class LockScreen extends StatefulWidget {
  const LockScreen({super.key});

  @override
  State<LockScreen> createState() => _LockScreenState();
}

class _LockScreenState extends State<LockScreen> {
  static const platform = MethodChannel('com.tech4lyf.zpe_kiosk');
  bool lockFlag=false;
  bool isOpen=false;

  late EmbeddedHelper embed;

  @override
  void initState() {
    // TODO: implement initState
    super.initState();
    embed=EmbeddedHelper(callback: (String fb) {
      print("FEEDBACK::$fb");
    });
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: Column(
        
        mainAxisAlignment: MainAxisAlignment.center,
        children: [
    //       ElevatedButton(onPressed: () async {
    //         lockFlag=!lockFlag;
    //         try {
    //           final String result = await platform.invokeMethod('lockCmd',{'swFlag': lockFlag});
    //         } on PlatformException catch (e) {
    //           print('Error: ${e.message}');
    //         }
    //
    // }, child: Text("Lock"))
          Center(
            child: GestureDetector(
              onTap: () async {
                setState(() {
                  isOpen=!isOpen;

                });

                try {
                  // final String result = await platform.invokeMethod('lockCmd',{'swFlag': isOpen});
                  embed.sendCmd("*F1AA#");

                } on PlatformException catch (e) {
                  print('Error: ${e.message}');
                }
            
              },
              child: Column(
                children: [Container(
                    decoration:BoxDecoration(
                      borderRadius: BorderRadius.circular(2000.0),
                      color: AppColors.orange,
                    ),
                    child: Padding(
                      padding: EdgeInsets.all(20),
                        child: Icon(
                          isOpen?Icons.lock_open_outlined:Icons.lock_outline
                          ,size: 200,color: AppColors.primaryColor,))),
                  SizedBox(height: 20,),
                  Text("Please to ${isOpen?"Open":"Close"} the door",style: TextStyle(
                    fontSize: 20,
                    fontWeight: FontWeight.bold
                  ),)

                ]
              ),
              // child: Image.asset(
              //     isOpen?"assets/images/door_open.png":"assets/images/door_close.png", height: 700, fit: BoxFit.fill,),
            ),
          ),
        ],
      ),
    );
  }
}

