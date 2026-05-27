import 'package:flutter/material.dart';
import 'package:zpe_kiosk/helpers/apihandler.dart';
import 'package:zpe_kiosk/helpers/toast.dart';
import 'package:zpe_kiosk/views/txnSuccess.dart';

import '../constants/constants.dart';
import '../main.dart';

class AddBenPage extends StatefulWidget {
  final String sesToken;
  const AddBenPage({super.key, required this.sesToken});

  @override
  State<AddBenPage> createState() => _AddBenPageState();
}

class _AddBenPageState extends State<AddBenPage> {

  TextEditingController _fNameCon=TextEditingController();
  TextEditingController _lNameCon=TextEditingController();
  TextEditingController _mobCon=TextEditingController();
  TextEditingController _accNoCon=TextEditingController();
  TextEditingController _ifscCon=TextEditingController();

  List bankList = [];
  String? selectedBank;

  @override
  void initState() {
    // TODO: implement initState
    super.initState();
    fetchBankList();
  }

  Future<void> fetchBankList() async {
    ApiHandler apiHandler=ApiHandler();
    Map<String,dynamic> resp=await apiHandler.fetchBanks(sessionToken: widget.sesToken);

    setState(() {
      bankList=resp['bank_list'];
    });
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        backgroundColor: AppColors.orange,
        title: Text("Add Benefeciary"),

      ),
      body: Padding(
        padding: const EdgeInsets.all(20.0),
        child: Column(
          children: [
            TextField(
              controller: _fNameCon,
              keyboardType: TextInputType.name,
                decoration: new InputDecoration(
                  hintText: "First Name",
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
              controller: _lNameCon,
              keyboardType: TextInputType.number,


                decoration: new InputDecoration(
                  hintText: "Last Name",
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
                controller: _mobCon,
                keyboardType: TextInputType.number,

                maxLength: 10,
                decoration: new InputDecoration(
                  hintText: "Mobile Number",
                  counterText: "",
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
                controller: _accNoCon,
                keyboardType: TextInputType.number,

                decoration: new InputDecoration(
                  hintText: "Account Number",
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
        SingleChildScrollView(
          child: Column(
            children: [
              Container(
                padding: EdgeInsets.symmetric(horizontal: 12),
                width: MediaQuery.of(context).size.width * 0.9, // Ensures it fits within the screen width
                child: DropdownButtonFormField<String>(
                  isExpanded: true, // Ensures dropdown expands to avoid text overflow
                  decoration: InputDecoration(
                    border: OutlineInputBorder(),
                    contentPadding: EdgeInsets.symmetric(vertical: 10, horizontal: 15),
                  ),
                  hint: Text('Select Bank'),
                  value: selectedBank,
                  items: bankList.map<DropdownMenuItem<String>>((bank) {
                    return DropdownMenuItem<String>(
                      value: bank['bank_name'], // Value for the dropdown
                      child: Text(
                        bank['bank_name'],
                        overflow: TextOverflow.ellipsis, // Ensures text does not overflow
                      ),
                    );
                  }).toList(),
                  onChanged: (String? newValue) {
                    setState(() {
                      selectedBank = newValue;
                    });
                  },
                ),
              ),
            ],
          ),
        ),
            SizedBox(height: 5,),
            TextField(
                controller: _ifscCon,
                decoration: new InputDecoration(
                  hintText: "IFSC Code",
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

                  String fName=_fNameCon.text;
                  String lName=_lNameCon.text;
                  String accNo=_accNoCon.text;
                  String ifsc=_ifscCon.text;
                  String mobile=_mobCon.text;
                  String bank=selectedBank!;
                  if(fName.isEmpty){
                    dialog(msg: "Enter First Name", isError: true, context: context);
                  }
                  else if(lName.isEmpty){
                    dialog(msg: "Enter Last Name", isError: true, context: context);
                  }
                  else if(mobile.isEmpty){
                    dialog(msg: "Enter Mobile Number", isError: true, context: context);
                  }
                  else if(accNo.isEmpty){
                    dialog(msg: "Enter Account Number", isError: true, context: context);
                  }
                  else if(bank.isEmpty){
                    dialog(msg: "Select Bank", isError: true, context: context);
                  }
                  else if(ifsc.isEmpty){
                    dialog(msg: "Enter IFSC Code", isError: true, context: context);
                  }
                  else{
                    ApiHandler apiHandler=ApiHandler();
                    Map<String,dynamic> resp=await apiHandler.benReg(sessionToken: widget.sesToken, firstName: fName, lastName: lName, mobile: mobile, accNo: accNo, bank: bank, ifsc: ifsc);
                    // Map<String,dynamic> resp=await apiHandler.benReg(sessionToken: "RQ639580845", firstName: fName, lastName: lName, mobile: mobile, accNo: accNo, bank: bank, ifsc: ifsc);
                    print("RESP::$resp");
                    if(resp['status']==true){
                      // dialog(msg: "${resp['status_desc']}", isError: false, context: context);
                      Navigator.pop(context, 'success');

                    }
                    else{
                      dialog(msg: "${resp['status_desc']}", isError: true, context: context);
                    }
                  }




                }, child: Text("Submit"))

          ],
        ),
      ),
    );
  }
}
