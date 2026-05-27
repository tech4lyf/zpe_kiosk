import 'package:flutter/material.dart';
import 'package:shared_preferences/shared_preferences.dart';
import 'package:zpe_kiosk/helpers/apihandler.dart';
import 'package:zpe_kiosk/helpers/toast.dart';
import 'package:zpe_kiosk/main.dart';
import 'package:zpe_kiosk/views/txnSuccess.dart';
import 'package:zpe_kiosk/widgets/num_pads.dart';
import 'package:zpe_kiosk/widgets/num_pads_mob.dart';

class WalDepMob extends StatefulWidget {
  final String sesToken;
  final bool isMobile;
  final String balance;
  final bool isPax;
  const WalDepMob({super.key, required this.isMobile, required this.sesToken, required this.isPax, required this.balance});

  @override
  State<WalDepMob> createState() => _WalDepMobState();
}


class _WalDepMobState extends State<WalDepMob> {
  TextEditingController _mpinController = TextEditingController();

  String sesToken="";
  ApiHandler apiHandler = ApiHandler();
  bool isMobile=false;
  TextEditingController amtCon = TextEditingController();
  String amount = '';
  int avBal=0;

  String mpin="";

  Future<void> getPin() async {
    SharedPreferences prefs = await SharedPreferences.getInstance();
    String? stringValue = prefs.getString(
        'mPin'); // Replace 'your_key' with your SharedPreferences key

    setState(() {
      mpin = stringValue!;
      // sesToken = stringValue1!;
    });

    print('Retrieved String: $mpin');


  }

  @override
  void initState() {
    // TODO: implement initState
    super.initState();
    getPin();
  }
  @override
  Widget build(BuildContext context) {
    sesToken=widget.sesToken;
    isMobile=widget.isMobile;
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
      body: SafeArea(
        child: Container(
          decoration: BoxDecoration(
            image: DecorationImage(
              image: AssetImage('assets/images/new_ui/main_bg.png',),
              fit: BoxFit.cover,
            ),
          ),

          child: SingleChildScrollView(
            child: Container(

              child: Column(
                children: [
                  SizedBox(height: 100,),
                  Image.asset(
                      "assets/images/zpe_mbag.png", height: 200, fit: BoxFit.fill),
                  SizedBox(height: 20,),
                  Padding(
                    padding: isMobile?EdgeInsets.only(left: 10, right: 10):EdgeInsets.only(left: 150, right: 150),
                    child: Column(
                        children: [
                          TextField(
                            textAlign: TextAlign.center,
                            style: TextStyle(
                                fontSize: isMobile?20:40,
                                color: Colors.white
                            ),
                            enabled: false,
                            controller: amtCon,
                            decoration: InputDecoration(
                                hintText: 'Enter Amount',
                                hintStyle: TextStyle(
                                    color: Colors.white
                                )
                            ),
                          ),
                        ]),
                  ),
                  isMobile?
                  NumPadMob(
                    isPax:widget.isPax,
                    backgroundColor: Colors.transparent,
                    onTap: (val) {
                      if (val == 99) {
                        if (amount.isNotEmpty) {
                          setState(() {
                            amount = amount.substring(0, amount.length - 1);
                          });
                        }
                      }
                      else if (val == 101) {
                        if (amount.isNotEmpty) {
                          // if (int.parse(amount) < 100 || int.parse(amount) > 10000) {
                          //   toast(
                          //       "Amount should be greater than 100 & lesser than 10000 ");
                          // }
                          // else {
                          //   if (int.parse(amount) % 10 == 0) {
                              // toast('$amount is a round-off of 100'); // If the remainder is 0, it's a round-off
                              // startTxn();
                              // _openMatmActivity(amount);
                              if(isMobile){

                                showDialog(
                                  context: context,
                                  builder: (BuildContext context) {
                                    return AlertDialog(
                                      title: Text('Enter MPIN'),
                                      content: TextField(
                                        controller: _mpinController,
                                        keyboardType: TextInputType.number,
                                        obscureText: true, // To hide the entered MPIN
                                        maxLength: 6, // Set the length of MPIN
                                        decoration: InputDecoration(
                                          counterText: "",
                                          hintText: 'Enter your MPIN',
                                        ),
                                      ),
                                      actions: <Widget>[
                                        TextButton(
                                          onPressed: () {
                                            Navigator.of(context).pop(); // Close the dialog
                                          },
                                          child: Text('Cancel'),
                                        ),
                                        ElevatedButton(
                                          onPressed: () {
                                            String mpin = _mpinController.text;
                                            // Process the MPIN here, e.g., validate it
                                            // For demonstration, we will just print it
                                            print('Entered MPIN: $mpin');
                                            if(mpin==""){
                                              toast("Please enter MPIN");
                                            }
                                            else if(mpin.length<6){
                                              toast("MPIN must be 6 Digits");
                                            }
                                            else{
                                              if(mpin==this.mpin){
                                                toast("Verified MPIN");
                                                creditToWallet(amount, sesToken);
                                              }
                                              else{
                                                toast("Invalid MPIN");
                                              }
                                            }
                                            // Navigator.of(context).pop(); // Close the dialog
                                          },
                                          child: Text('Submit'),
                                        ),
                                      ],
                                    );
                                  },
                                );
                                //

                              }
                              else{
                                if(avBal<int.parse(amount)) {
                                  toast("Cash not available! Contact Retailer");
                                }
                                else{

                                }
                              }
                            // } else {
                            //   toast('$amount is not a round-off of 10');
                            // }
                          // }
                        }
                      }
                      else {
                        setState(() {
                          amount += "$val";
                        });
                      }
                      print(amount);

                      setState(() {
                        amtCon.text = amount;
                      });
                      print("Amount:${amtCon.text}");
                    },
                  )
                      :NumPad(

                    backgroundColor: Colors.transparent,
                    onTap: (val) {
                      if (val == 99) {
                        if (amount.isNotEmpty) {
                          setState(() {
                            amount = amount.substring(0, amount.length - 1);
                          });
                        }
                      }
                      else if (val == 101) {
                        if (amount.isNotEmpty) {
                          // if (int.parse(amount) < 100 || int.parse(amount) > 10000) {
                          //   toast(
                          //       "Amount should be greater than 100 & lesser than 10000 ");
                          // }
                          // else {
                            if (int.parse(amount) % 10 == 0) {
                              // toast('$amount is a round-off of 100'); // If the remainder is 0, it's a round-off
                              // startTxn();
                              // _openMatmActivity(amount);
                              if(isMobile)
                              {

                              }else {
                                if (avBal < int.parse(amount)) {
                                  toast("Cash not available! Contact Retailer");
                                }
                                else {

                                }
                              }
                            } else {
                              toast('$amount is not a round-off of 10');
                            }
                          }
                        // }
                      }
                      else {
                        setState(() {
                          amount += "$val";
                        });
                      }
                      print(amount);

                      setState(() {
                        amtCon.text = amount;
                      });
                      print("Amount:${amtCon.text}");
                    },
                  )
                  // NumPad(textEditingController: pinController,onChange: (){
                  //   print("CLICK: ${pinController.text}");
                  // },)
                  // KeyPad(
                  //   pinController: pinController,
                  //   isPinLogin: false,
                  //   onChange: (String phone) {
                  //
                  //       print(phone);
                  //
                  //
                  //   },
                  //   onSubmit: (String phone) {
                  //     print("FINAL:${phone}");
                  //
                  //   },
                  // ),
                ],
              ),
            ),
          ),
        ),
      ),

    );
  }

  Future<void> creditToWallet(String amt,String sesToken) async {
    showLoadingDialog(context: context, onCancel: (){});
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

    dismissLoadingDialog(context);
    if (crData['status'] == true) {
      Map<String, dynamic> crValData = await apiHandler.depositAmountValidate(
          sesToken, amt, "122333", crData['requestid']);
      print(crValData);
      print(crValData['trans_id']);

      // setState(() {
      //   bal = crValData['user_balance']['balance_main'];
      // });

      print(crData);
      if (crValData["status"] == true) {
        Navigator.push(context, MaterialPageRoute(
            builder: (context) => SuccessfulTransactionPage(amt: amount,txnId: crValData['trans_id'],txnType: "Deposit/Wallet",isWalTxn:true,wBal: widget.balance,)));
      }
    }
    else {
      toast("Something Went Wrong!");
    }
  }
}
