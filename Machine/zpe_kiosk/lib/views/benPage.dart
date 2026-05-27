import 'package:flutter/material.dart';
import 'package:zpe_kiosk/helpers/apihandler.dart';
import 'package:zpe_kiosk/helpers/toast.dart';
import 'package:zpe_kiosk/views/txnSuccess.dart';

import '../constants/constants.dart';
import '../main.dart';

class BenPage extends StatefulWidget {
  final String sesToken;
  final Map<String,dynamic> benData;
  const BenPage({super.key, required this.sesToken, required this.benData});

  @override
  State<BenPage> createState() => _BenPageState();
}

class _BenPageState extends State<BenPage> {

  TextEditingController _amtCon=TextEditingController();
  TextEditingController _mpinCon=TextEditingController();

  Future<void> _showDeleteDialog(BuildContext context, dynamic beneficiary, Function onConfirm) async {
    return showDialog<void>(
      context: context,
      barrierDismissible: false, // User must tap a button
      builder: (BuildContext dialogContext) {
        return AlertDialog(
          title: Text('Delete Beneficiary'),
          content: Text('Are you sure you want to delete ${beneficiary['bene_name']}?'),
          actions: <Widget>[
            TextButton(
              child: Text('Cancel'),
              onPressed: () {
                Navigator.of(dialogContext).pop(); // Dismiss the dialog
              },
            ),
            ElevatedButton(
              child: Text('Delete'),
              style: ElevatedButton.styleFrom(
                backgroundColor: Colors.red, // Red color for delete
                foregroundColor: Colors.white
              ),
              onPressed: () {
                onConfirm(); // Perform delete action
                Navigator.of(dialogContext).pop(); // Dismiss the dialog
              },
            ),
          ],
        );
      },
    );
  }


  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        backgroundColor: AppColors.orange,
        title: Text("${widget.benData['bene_name']}"),
        actions: [
          IconButton(
            icon: Icon(Icons.delete),
            onPressed: () {
              _showDeleteDialog(context, widget.benData, () async {
                ApiHandler apiHandler=ApiHandler();
                // Map<String,dynamic> resp=await apiHandler.delBen(sessionToken: "RQ639580845", benId: widget.benData['bene_id']);
                Map<String,dynamic> resp=await apiHandler.delBen(sessionToken: widget.sesToken, benId: widget.benData['bene_id']);
                print("RESP::$resp");
                if(resp['status']==true) {
                  toast("Benefeciary Deleted");
                  Navigator.of(context).pushReplacement(
                    MaterialPageRoute(builder: (context) => ZpeMain()),
                  );
                }
                else{
                  dialog(msg: "${resp['status_desc']}", isError: true, context: context);

                }

              });
            },
          ),
        ],
      ),
      body: Padding(
        padding: const EdgeInsets.all(20.0),
        child: Column(
          children: [
            TextField(
              controller: _amtCon,
              keyboardType: TextInputType.numberWithOptions(),
                decoration: new InputDecoration(
                  hintText: "Amount",
                    enabledBorder: const OutlineInputBorder(
                      borderSide: const BorderSide(color: Colors.grey, width: 0.0),
                    ),
                    focusedBorder: const OutlineInputBorder(
                      borderSide: const BorderSide(color: Colors.grey, width: 0.0),
                    ),
                    border: const OutlineInputBorder(
                      borderSide: const BorderSide(color: Colors.grey, width: 0.0),
                    ),
                )

            ),
            SizedBox(height: 5,),
            TextField(
              controller: _mpinCon,
              keyboardType: TextInputType.number,
                obscureText: true,
                maxLength: 6,
                decoration: new InputDecoration(
                  hintText: "MPIN",
                    enabledBorder: const OutlineInputBorder(
                      borderSide: const BorderSide(color: Colors.grey, width: 0.0),
                    ),
                    focusedBorder: const OutlineInputBorder(
                      borderSide: const BorderSide(color: Colors.grey, width: 0.0),
                    ),
                    border: const OutlineInputBorder(
                      borderSide: const BorderSide(color: Colors.grey, width: 0.0),
                    ),
                )

            ),
            ElevatedButton(
                style: TextButton.styleFrom(
                  backgroundColor: AppColors.primaryColor,
                  foregroundColor: Colors.white
                ),
                onPressed: () async {

                  String mpin=_mpinCon.text;
                  String amt=_amtCon.text;
                  String benId=widget.benData['bene_id'];

                  ApiHandler apiHandler=ApiHandler();
                  Map<String,dynamic> resp=await apiHandler.transferBen(sessionToken: widget.sesToken, amount: amt, mpin: mpin, benId: benId);
                  // Map<String,dynamic> resp=await apiHandler.transferBen(sessionToken: "RQ639580845", amount: amt, mpin: mpin, benId: benId);
                  print("RESP::$resp");
                  if(resp['status']==true){
                    // dialog(msg: "${resp['status_desc']}", isError: false, context: context);
                    Navigator.push(context, MaterialPageRoute(builder: (context) =>
                        SuccessfulTransactionPage(
                          amt: amt, txnId: "", txnType: "",isWalTxn:false,wBal: "",)));

                  }
                  else{
                    dialog(msg: "${resp['status_desc']}", isError: true, context: context);
                  }

                }, child: Text("Submit"))

          ],
        ),
      ),
    );
  }
}
