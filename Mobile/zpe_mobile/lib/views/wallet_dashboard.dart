import 'package:flutter/material.dart';
import 'package:flutter/services.dart';
import 'package:shared_preferences/shared_preferences.dart';
import 'package:zpe_kiosk/constants/constants.dart';
import 'package:zpe_kiosk/helpers/apihandler.dart';
import 'package:zpe_kiosk/helpers/toast.dart';
import 'package:zpe_kiosk/main.dart';
import 'package:zpe_kiosk/views/txnSuccess.dart';
import 'package:zpe_kiosk/views/walToBank.dart';
import 'package:zpe_kiosk/views/wal_wd.dart';

class WalletDashboard extends StatefulWidget {
  const WalletDashboard({super.key});

  @override
  State<WalletDashboard> createState() => _WalletDashboardState();
}

class _WalletDashboardState extends State<WalletDashboard> {

  static const platform = const MethodChannel('com.tech4lyf.zpe_kiosk');
  ApiHandler apiHandler = ApiHandler();
  String receivedMessage = ''; // Variable to hold received message
  @override
  void initState() {
    // TODO: implement initState
    super.initState();
    getPhone().then((value) {
      print("PHONE::${phone}");
      getBal();

      platform.setMethodCallHandler((call) async {
        if (call.method == 'sendDataToFlutter') {
          String receivedData = call.arguments;
          setState(() {
            receivedMessage = receivedData ?? 'No message received';
            print("STATUS::${int.parse(receivedMessage) > 0}");
            if (int.parse(receivedMessage) > 0) {
              creditToWallet(receivedMessage);
            }
            else {
              // creditToWallet("100");
              toast("Something went Wrong!");
            }
          });
        }
      });
    });
  }

  Future<void> getBal() async {
    Map<String, dynamic> balData = await apiHandler.getBalance(sesToken);
    print(balData);
    setState(() {
      print(balData['user_balance']);
      bal = balData['user_balance']['balance_main'];
    });
  }


  String phone = "";
  String sesToken = "";
  double bal = 0.0;
  double rBal = 0.0;

  Future<void> getPhone() async {
    SharedPreferences prefs = await SharedPreferences.getInstance();
    String? stringValue = prefs.getString(
        'phone'); // Replace 'your_key' with your SharedPreferences key
    String? stringValue1 = prefs.getString(
        'sessionId'); // Replace 'your_key' with your SharedPreferences key
    double? doubleValue = prefs.getDouble(
        'retailer_balance'); // Replace 'your_key' with your SharedPreferences key

    setState(() {
      phone = stringValue!;
      sesToken = stringValue1!;
      rBal=doubleValue!;
    });

    print('Retrieved String: $phone');
    print('Retrieved String: $sesToken');
    print('Retrieved Double: $rBal');
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        backgroundColor: AppColors.primaryColor,
        actions: <Widget>[

          // Text(receivedMessage),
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
                Icon(Icons.home_outlined,color: Colors.white,),
                SizedBox(width: 8.0),
                Text('Back to Home',style: TextStyle(fontWeight: FontWeight.bold,color: Colors.white)),
              ],
            ),
          ),
          Padding(
            padding: const EdgeInsets.only(right: 16.0),
            child: InkWell(
              onTap: () {
                // Perform action when the custom image is tapped
                // For example, you can navigate to another screen or trigger a function.
                print('Custom image tapped!');
                getBal();
              },
              child: Row(
                  children: [Image.asset(
                    'assets/images/zpe_mbag.png',
                    // Replace this with your image path
                    width: 50, // Set width as per your image size
                    height: 50, // Set height as per your image size
                  ),
                    Text("₹ ${bal}", style: TextStyle(color: Colors.white))
                  ]
              ),
            ),
          ),
        ],
      ),

      body: Center(
        child: Container(
          decoration: BoxDecoration(
            image: DecorationImage(
              image: AssetImage('assets/images/new_ui/main_bg.png',),
              fit: BoxFit.cover,
            ),
          ),

          child: Column(
            children: [
              SizedBox(height: 200,),
              Image.asset(

                  "assets/images/new_ui/zpe_new_atm_logo.png", height: 200, fit: BoxFit.fill),
              Padding(
                padding: EdgeInsets.only(right: 100, left: 100),
                child: InkWell(
                  onTap: () {
                    print("CASH DEPOSIT");
                    if(rBal>5000) {
                      _openAcceptActivity();
                    }
                    else{
                      toast("Retailer Wallet Balance less than 5000");
                    }
                  },
                  child: Card(
                    color: Colors.white,
                    shape: RoundedRectangleBorder(
                      borderRadius: BorderRadius.circular(
                          50.0), // Adjust the value as needed
                    ),
                    elevation: 4, // Adjust the shadow if needed
                    child: Padding(
                      padding: const EdgeInsets.all(16.0),
                      child: Row(
                        crossAxisAlignment: CrossAxisAlignment.center,
                        mainAxisAlignment: MainAxisAlignment.start,
                        children: [
                          // Left side: Image
                          Container(
                            width: 80,
                            height: 80,
                            decoration: BoxDecoration(

                              image: DecorationImage(
                                image: AssetImage(
                                    'assets/images/new_ui/wallet_dep.png'), // Replace with your image path

                              ),
                            ),
                          ),
                          SizedBox(width: 16),
                          // Add spacing between image and text
                          // Right side: Text
                          Text(
                            'Wallet Deposit',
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
              Padding(
                padding: EdgeInsets.only(right: 100, left: 100),
                child: InkWell(
                  onTap: () {
                    print("CASH WITHDRAW");
                    Navigator.push(context,
                        MaterialPageRoute(builder: (context) => WalWithdraw()));
                  },
                  child: Card(
                    color: Colors.white,
                    shape: RoundedRectangleBorder(
                      borderRadius: BorderRadius.circular(
                          50.0), // Adjust the value as needed
                    ),
                    elevation: 4, // Adjust the shadow if needed
                    child: Padding(
                      padding: const EdgeInsets.all(16.0),
                      child: Row(
                        crossAxisAlignment: CrossAxisAlignment.center,
                        mainAxisAlignment: MainAxisAlignment.start,
                        children: [
                          // Left side: Image
                          Container(
                            width: 80,
                            height: 80,
                            decoration: BoxDecoration(

                              image: DecorationImage(
                                image: AssetImage(
                                    'assets/images/new_ui/wallet_wd.png'), // Replace with your image path

                              ),
                            ),
                          ),
                          SizedBox(width: 16),
                          // Add spacing between image and text
                          // Right side: Text
                          Text(
                            'Wallet Withdrawal',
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
              Padding(
                padding: EdgeInsets.only(right: 100, left: 100),
                child: InkWell(
                  onTap: () {
                    print("CASH WITHDRAW");
                    Navigator.push(context, MaterialPageRoute(
                        builder: (context) => BeneficiaryPage()));
                  },
                  child: Card(
                    color: Colors.white,
                    shape: RoundedRectangleBorder(
                      borderRadius: BorderRadius.circular(
                          50.0), // Adjust the value as needed
                    ),
                    elevation: 4, // Adjust the shadow if needed
                    child: Padding(
                      padding: const EdgeInsets.all(16.0),
                      child: Row(
                        crossAxisAlignment: CrossAxisAlignment.center,
                        mainAxisAlignment: MainAxisAlignment.start,
                        children: [
                          // Left side: Image
                          Container(
                            width: 80,
                            height: 80,
                            decoration: BoxDecoration(

                              image: DecorationImage(
                                image: AssetImage(
                                    'assets/images/new_ui/wallet_tobank.png'), // Replace with your image path

                              ),
                            ),
                          ),
                          SizedBox(width: 16),
                          // Add spacing between image and text
                          // Right side: Text
                          Text(
                            'Wallet to Bank',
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
            ],
          ),
        ),
      ),

    );
  }

  Future<void> _openAcceptActivity() async {
    try {
      final String result = await platform.invokeMethod('openAcceptActivity');
      print('Received message from AcceptActivity: $result');
    } on PlatformException catch (e) {
      print('Error: ${e.message}');
    }
  }



  Future<void> creditToWallet(String amt) async {
    print("CREDITING TO WALLET");
    // Map<String, dynamic> crData = await apiHandler.amountDepositRequest(
    //     mobile: phone,
    //     ipAddress: "0.0.0.0",
    //     amount: amt,
    //     debit: 0,
    //     remark: "Amount Added",
    //     userId: "DAY0565961");

    Map<String, dynamic> crData = await apiHandler.depositAmountInit(
        sesToken, amt);

    print(crData);

    if (crData['status'] == true) {
      Map<String, dynamic> crValData = await apiHandler.depositAmountValidate(
          sesToken, amt, "122333", crData['requestid']);
      print(crValData);

      setState(() {
        bal = crValData['user_balance']['balance_main'];
      });

      print(crData);
      if (crValData["status"] == true) {
        Navigator.push(context, MaterialPageRoute(
            builder: (context) => SuccessfulTransactionPage()));
      }
    }
    else {
      toast("Something Went Wrong!");
    }
  }
}
