import 'package:flutter/material.dart';
import 'package:zpe_kiosk/helpers/apihandler.dart';
import 'package:zpe_kiosk/helpers/toast.dart';
import 'package:zpe_kiosk/views/transactionHistory.dart';

class RetailerWalletScreen extends StatefulWidget {
  final String balance_main;
  final String balance_aeps;
  final String mpin;
  final String session_token;

  const RetailerWalletScreen({super.key, required this.balance_main, required this.balance_aeps, required this.session_token, required this.mpin, });

  @override
  State<RetailerWalletScreen> createState() => _RetailerWalletScreenState();
}

class _RetailerWalletScreenState extends State<RetailerWalletScreen> {

  TextEditingController _amCon=TextEditingController();

  @override
  Widget build(BuildContext context) {
    return Scaffold(
        appBar: AppBar(
        actions: [
        IconButton(onPressed: (){
      Navigator.pop(context);
    }, icon: Icon(Icons.close))
    ],
    title: Text('Retailer Wallet'),),
      body: Center(
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            Row(
              children: [
                Expanded(child: SizedBox(
                  height: 150,
                  width: 300,
                  child: InkWell(
                    onTap: (){
                      Navigator.of(context).push(MaterialPageRoute(builder: (context) =>
                          TxnHistory(type: 1, ses_token: widget.session_token)
                      ),);
                    },
                    child: Card(
                      child: Padding(
                        padding: EdgeInsets.all(20),
                        child: Column(
                          children: [
                            Icon(Icons.wallet,size: 50,),
                            Text("₹${widget.balance_main}",style: TextStyle(
                              fontSize: 20,
                              fontWeight: FontWeight.bold
                            ),),
                            Text("Main Wallet")
                          ],
                        ),
                      ),
                    ),
                  ),
                )),
                Expanded(child: SizedBox(
                  height: 150,
                  width: 300,
                  child: InkWell(
                    onTap: (){
                      Navigator.of(context).push(MaterialPageRoute(builder: (context) =>
                          TxnHistory(type: 0, ses_token: widget.session_token)
                      ),);
                    },
                    child: Card(
                      child: Padding(
                        padding: EdgeInsets.all(20),
                        child: Column(
                          children: [
                            Icon(Icons.wallet,size: 50,),
                            Text("₹${widget.balance_aeps}",style: TextStyle(
                              fontSize: 20,
                              fontWeight: FontWeight.bold
                            ),),
                            Text("AEPS Wallet")
                          ],
                        ),
                      ),
                    ),
                  ),
                )),
              ],
            ),
            SizedBox(
                width: 400,
                child: TextField(
                  keyboardType: TextInputType.number,
                  controller: _amCon,

                )),
            ElevatedButton(onPressed: () async {
              if(_amCon.text.isNotEmpty) {
                ApiHandler apiHandler = ApiHandler();
                var txResp = await apiHandler.transferToMainWallet(
                    sessionToken: widget.session_token,
                    amount: _amCon.text,
                    mpin: widget.mpin);
                print("TXNRESP::${txResp}");
                toast("${txResp['status_desc']}");
                if(txResp['status']==true) {
                  Navigator.pop(context);
                }
              }
              else{
                toast("Amount should not be empty");
              }
            }, child: Text("Transfer to Main Wallet"))
          ],

        ),
      ),
    );
  }
}
