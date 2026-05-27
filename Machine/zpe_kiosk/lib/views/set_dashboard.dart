import 'package:flutter/material.dart';
import 'package:shared_preferences/shared_preferences.dart';
import 'package:zpe_kiosk/helpers/apihandler.dart';
import 'package:zpe_kiosk/helpers/toast.dart';
import 'package:zpe_kiosk/main.dart';
import 'package:zpe_kiosk/views/retailerWallet.dart';
import 'package:zpe_kiosk/views/settings.dart';

class SettingsHome extends StatefulWidget {
  const SettingsHome({super.key});

  @override
  State<SettingsHome> createState() => _SettingsHomeState();
}

class _SettingsHomeState extends State<SettingsHome> {
  @override
  Widget build(BuildContext context) {
    return Scaffold(
        appBar: AppBar(
        actions: [
        IconButton(onPressed: (){
          Navigator.of(context).pushAndRemoveUntil(MaterialPageRoute(builder: (context) =>
              ZpeMain()), (Route<dynamic> route) => false);
    }, icon: Icon(Icons.close))
    ],
    title: Text('Settings'),),
      body: Center(
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            SizedBox(
              height: 150,
              width: 300,
              child: InkWell(
                onTap: ()
                  {
                    _showAlertDialog(context);

                  },
                child: Card(
                  child: Padding(
                      padding: EdgeInsets.all(20),
                    child: Column(
                      children: [
                        Icon(Icons.wallet,size: 50,),
                        Text("Retailer Wallet")
                      ],
                    ),
                  ),
                ),
              ),
            ),
            SizedBox(
              height: 150,
              width: 300,
              child: InkWell(
                onTap: (){
                  Navigator.of(context).push(
                    MaterialPageRoute(builder: (context) =>
                        SettingsPage()),);
                },
                child: Card(
                  child: Padding(
                      padding: EdgeInsets.all(20),
                    child: Column(
                      children: [
                        Icon(Icons.settings,size: 50,),
                        Text("Retailer Settings")
                      ],
                    ),
                  ),
                ),
              ),
            )
          ],
        ),
      ),
    );
  }
  final TextEditingController phoneController = TextEditingController();
  final TextEditingController passwordController = TextEditingController();


  Future<String> getPhone()
  async {
    SharedPreferences prefs = await SharedPreferences.getInstance();
    return prefs.getString('rPhone') ?? "";
  }
  Future<void> _showAlertDialog(BuildContext context) async {
    String phone=await getPhone();
    phoneController.text=phone;
    showDialog(
      context: context,
      builder: (BuildContext context) {
        return AlertDialog(
          title: Text('Login'),
          content: Column(
            mainAxisSize: MainAxisSize.min,
            children: <Widget>[
              TextField(
                controller: phoneController,
                enabled: false,
                maxLength: 10,
                keyboardType: TextInputType.phone,
                decoration: InputDecoration(
                  counterText: "",
                  labelText: 'Phone',
                ),
              ),
              TextField(
                controller: passwordController,
                obscureText: true,
                keyboardType: TextInputType.number,
                decoration: InputDecoration(
                  labelText: 'MPIN',
                ),
              ),
            ],
          ),
          actions: <Widget>[
            TextButton(
              child: Text('Cancel'),
              onPressed: () {
                Navigator.of(context).pop();
              },
            ),
            TextButton(
              child: Text('Login'),
              onPressed: () async {
                String mobile = phoneController.text;
                String password = passwordController.text;
                // Handle the phone and password submission here
                print('Phone: $mobile, Password: $password');
                ApiHandler apiHandler=ApiHandler();
                var loginResp=await apiHandler.loginRetailer(mobile, password);
                print("LOGINRESP::$loginResp");
                Navigator.of(context).pop();

                if(loginResp['status']==true){
                  toast("Welcome ${loginResp['user_details']['user_name']}");
                  Navigator.of(context).push(MaterialPageRoute(builder: (context) =>
                      RetailerWalletScreen(balance_aeps: "${loginResp['retailer_balance']['balance_aeps']}", balance_main: "${loginResp['retailer_balance']['balance_main']}", session_token: '${loginResp["session_token"]}',mpin: password,)),);
                }
              },
            ),
          ],
        );
      },
    );
  }
}
