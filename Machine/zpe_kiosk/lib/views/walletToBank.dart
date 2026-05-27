import 'package:flutter/material.dart';
import 'package:zpe_kiosk/helpers/apihandler.dart';
import 'package:zpe_kiosk/helpers/toast.dart';
import 'package:zpe_kiosk/views/txnSuccess.dart';
import 'package:zpe_kiosk/widgets/num_pads.dart';
import 'package:zpe_kiosk/widgets/num_pads_mob.dart';

class RemDetails{
  final String remitter_mobile;
  final String remitter_name;
  final String remitter_pincode;

  RemDetails({required this.remitter_mobile, required this.remitter_name, required this.remitter_pincode});
}

class BeneficiaryDetails {
  final String beneId;
  final String beneMobile;
  final String beneName;
  final String beneAccountNo;
  final String beneBankName;
  final String beneIfscCode;

  BeneficiaryDetails({
    required this.beneId,
    required this.beneMobile,
    required this.beneName,
    required this.beneAccountNo,
    required this.beneBankName,
    required this.beneIfscCode,
  });
}

class BeneficiaryList {
  final List<Beneficiary> beneficiaries;

  BeneficiaryList({required this.beneficiaries});

  factory BeneficiaryList.fromJson(List<dynamic> json) {
    List<Beneficiary> beneficiaries = json.map((e) => Beneficiary.fromJson(e)).toList();
    return BeneficiaryList(beneficiaries: beneficiaries);
  }

  List<Map<String, dynamic>> toJson() {
    return beneficiaries.map((e) => e.toJson()).toList();
  }
}

class Beneficiary {
  final String beneId;
  final String beneMobile;
  final String beneName;
  final String beneAccountNo;
  final String beneBankName;
  final String beneIfscCode;

  Beneficiary({
    required this.beneId,
    required this.beneMobile,
    required this.beneName,
    required this.beneAccountNo,
    required this.beneBankName,
    required this.beneIfscCode,
  });

  factory Beneficiary.fromJson(Map<String, dynamic> json) {
    return Beneficiary(
      beneId: json['bene_id'],
      beneMobile: json['bene_mobile'],
      beneName: json['bene_name'],
      beneAccountNo: json['bene_account_no'],
      beneBankName: json['bene_bank_name'],
      beneIfscCode: json['bene_ifsc_code'],
    );
  }

  Map<String, dynamic> toJson() {
    return {
      'bene_id': beneId,
      'bene_mobile': beneMobile,
      'bene_name': beneName,
      'bene_account_no': beneAccountNo,
      'bene_bank_name': beneBankName,
      'bene_ifsc_code': beneIfscCode,
    };
  }
}

class WalToBankScreen extends StatefulWidget {
  final String sesToken;
  final List<dynamic> beneficiaryList;
  final Map<String,dynamic> remDetails;
  final String balance;
  final bool isMobile;
  final bool isPax;
  const WalToBankScreen({super.key, required this.beneficiaryList, required this.remDetails, required this.sesToken, required this.isMobile, required this.isPax, required this.balance});


  @override
  State<WalToBankScreen> createState() => _WalToBankScreenState();
}

class _WalToBankScreenState extends State<WalToBankScreen> {
  Map<String,dynamic> ben={};
  Map<String,dynamic> selBen={};
  List<String> benName=[];
  ApiHandler apiHandler = ApiHandler();
  List<Map<String,dynamic>> benList=[];
  String amount = '';
  TextEditingController amtCon = TextEditingController();
  String? benId="";
  String? _benName="";
  String bName='Select beneficiary';
  String? benPhone="";
  List<String> bankNames=[];
  String selBank="";

  final TextEditingController firstNameController = TextEditingController();
  final TextEditingController lastNameController = TextEditingController();
  final TextEditingController mobileController = TextEditingController();
  final TextEditingController accountNoController = TextEditingController();
  final TextEditingController bankNameController = TextEditingController();
  final TextEditingController ifscCodeController = TextEditingController();
  @override
  void initState() {
    // TODO: implement initState
    super.initState();

    fetchBanks();
    benName.insert(0,"Select beneficiary");

    for(var bene in widget.beneficiaryList)
      {
        benName.add("${bene['bene_name']}"+"-"+"${bene['bene_account_no']}");
        benList.add(bene);

      }
    print("BEN::$benName");
    print("BENLIST::$benList");

    Set<String> resultSet = {};
    List<String> uniqueList = [];

    for (var beneficiary in benName) {
      if (resultSet.add(beneficiary)) {
        uniqueList.add(beneficiary);
      }
    }

    benName=uniqueList;
    print(uniqueList);

  }

  Future<void> fetchBanks() async {
    var bankResp=await apiHandler.getBanks(widget.sesToken);
    print(bankResp);

    for(var bank in bankResp['bank_list'])
    {
      bankNames.add("${bank['bank_name']}");


    }
    selBank=bankNames[0];
    print("BANKLIST::${bankNames}");

  }

  @override
  Widget build(BuildContext context) {

    return Scaffold(
      appBar: AppBar(
        title: Text("Transfer ${widget.remDetails['remitter_name']}"),
      ),
      body: Container(
        decoration: BoxDecoration(
          image: DecorationImage(
            image: AssetImage('assets/images/new_ui/main_bg.png',),
            fit: BoxFit.cover,
          ),
        ),
        child: SingleChildScrollView(
          child: Column(
            mainAxisAlignment: MainAxisAlignment.center,
            children: [
          Center(
            child: Card(
              child: Padding(
                padding: EdgeInsets.all(20),
                child: Column(
                  mainAxisAlignment: MainAxisAlignment.center,
                  children: [
                    DropdownButton<String>(
                  value: bName, // Initial value
                    onChanged: (String? newValue) {
                    setState(() {
                      // Handle dropdown value change
                      print(newValue!.split('-').first);
                      _benName=newValue!.split('-').first;
                      benId=getAccountNoByName(benList, newValue!.split('-').first);
                      benPhone=getPhoneNoByName(benList, newValue!.split('-').first);
                      print(benId);
                      print(_benName);
                      bName=newValue;
                      print(bName);
                      print(benName);
                      // print(benList['bene_name']);
                      // int index=benList.indexOf("PAMILA G")
                      // print(benList.indexOf("PAMILA G"));
                    });
                    },
                    items: benName
                        .map<DropdownMenuItem<String>>((String value) {
                      return DropdownMenuItem<String>(
                        value: value,
                        child: Text(value),
                      );
                    }).toList(),
                  ),
                    GestureDetector(
                      onTap: (){
                        showDialog(
                          context: context,
                          builder: (BuildContext context) {
                            return AlertDialog(
                              title: Text('Fill Beneficiary Data'),
                              content: Column(
                                mainAxisSize: MainAxisSize.min,
                                children: [
                                  TextFormField(
                                    controller: firstNameController,
                                    decoration: InputDecoration(labelText: 'First Name'),
                                  ),
                                  TextFormField(
                                    controller: lastNameController,
                                    decoration: InputDecoration(labelText: 'Last Name'),
                                  ),
                                  TextFormField(
                                    controller: mobileController,
                                    decoration: InputDecoration(labelText: 'Mobile'),
                                  ),
                                  TextFormField(
                                    controller: accountNoController,
                                    decoration: InputDecoration(labelText: 'Account No'),
                                  ),
                                  // TextFormField(
                                  //   controller: bankNameController,
                                  //   decoration: InputDecoration(labelText: 'Bank Name'),
                                  // ),
                                  DropdownButton<String>(
                                    isExpanded:true,
                                    value: selBank, // Initial value
                                    onChanged: (String? newValue) {
                                      // Handle dropdown value change
                                      setState(() {
                                        selBank=newValue!;
                                        print("SELBANK:${selBank}");
                                      });

                                      // print(benList['bene_name']);
                                      // int index=benList.indexOf("PAMILA G")
                                      // print(benList.indexOf("PAMILA G"));

                                    },
                                    items: bankNames
                                        .map<DropdownMenuItem<String>>((String value) {
                                      return DropdownMenuItem<String>(
                                        value: value,
                                        child: Text(value),
                                      );
                                    }).toList(),
                                  ),
                                  TextFormField(
                                    controller: ifscCodeController,
                                    decoration: InputDecoration(labelText: 'IFSC Code'),
                                  ),
                                ],
                              ),
                              actions: [
                                TextButton(
                                  onPressed: () {
                                    Navigator.of(context).pop();
                                  },
                                  child: Text('Cancel'),
                                ),
                                ElevatedButton(
                                  onPressed: () {
                                    printFormData();
                                    // Navigator.of(context).pop();
                                  },
                                  child: Text('Save'),
                                ),
                              ],
                            );
                          },
                        );
                      },
                      child: Card(
                        child:Padding(
                          padding: EdgeInsets.all(20),
                          child: Row(
                            mainAxisAlignment: MainAxisAlignment.center,
                            children: [

                              Icon(Icons.person_add),
                              SizedBox(width: 10,),
                              Text("Add Benefeciary"),
                            ],
                          ),
                        )
                      ),
                    )
                  ],
                ),
              ),
            ),

          ),
              Column(
                  children: [
                    TextField(
                      textAlign: TextAlign.center,
                      style: TextStyle(
                        fontSize: 40,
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
                    widget.isMobile?
                    NumPadMob(
                        isPax:widget.isPax,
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
                          //   // toast(
                          //   //     "Amount should be greater than 200 & lesser than 5000 ");
                          //   dialog(msg: "Amount should be greater than 100 & lesser than 10000", isError: true, context: context);
                          // }
                          // else {
                            // if (int.parse(amount) % 10 == 0) {
                              // toast('$amount is a round-off of 100'); // If the remainder is 0, it's a round-off
                              // startTxn();
                              // _openMatmActivity(amount);
                              transfer(benId!,_benName!,amount);

                            // } else {
                              // toast('$amount is not a round-off of 10');
                              // dialog(msg: "$amount is not a round-off of 10", isError: true, context: context);
                            // }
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
                    })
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
                            //   // toast(
                            //   //     "Amount should be greater than 200 & lesser than 5000 ");
                            //   dialog(msg: "Amount should be greater than 100 & lesser than 10000", isError: true, context: context);
                            // }
                            // else {
                              // if (int.parse(amount) % 10 == 0) {
                                // toast('$amount is a round-off of 100'); // If the remainder is 0, it's a round-off
                                // startTxn();
                                // _openMatmActivity(amount);
                                transfer(benId!,_benName!,amount);

                              // } else {
                              //   // toast('$amount is not a round-off of 10');
                              //   dialog(msg: "$amount is not a round-off of 10", isError: true, context: context);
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
                    ),
                  ])
            ],
          ),
        ),
      ),
    );
  }

  Future<void> transfer(String benId,String benName,String amt)
  async {
    showLoadingDialog(context: context, onCancel: (){});
    print("BENMOB:$benPhone");
    Map<String,dynamic> transMap=await apiHandler.payoutTransaction(widget.remDetails['remitter_mobile'], widget.sesToken, benPhone!,_benName!, benId, amt);
    print(transMap);
    dismissLoadingDialog(context);
    if(transMap['trans_status']=="SUCCESS")
      {
        Navigator.push(context, MaterialPageRoute(builder: (context)=>SuccessfulTransactionPage(amt:amount,txnId: "${transMap['trans_id']}",txnType: "Bank Transfer/Wallet",isWalTxn: true,wBal: widget.balance,)));
      }
    else{
      dialog(msg: "Transaction Failed!\n${transMap['status_desc']}", isError: true, context: context);
    }
  }

  String? getAccountNoByName(List<Map<String, dynamic>> list, String name) {
    for (int i = 0; i < list.length; i++) {
      if (list[i]['bene_name'] == name) {
        return list[i]['bene_id'];
      }
    }
    return null; // If not found
  }

  String? getPhoneNoByName(List<Map<String, dynamic>> list, String name) {
    for (int i = 0; i < list.length; i++) {
      if (list[i]['bene_name'] == name) {
        return list[i]['bene_mobile'];
      }
    }
    return null; // If not found
  }
  Future<void> printFormData() async {

    String fName=firstNameController.text;
    String lName=lastNameController.text;
    String mobile=mobileController.text;
    String acNo=accountNoController.text;
    String bName=bankNameController.text;
    String ifsc=ifscCodeController.text;
    if(fName.isEmpty){
      dialog(msg: "Please Enter First Name", isError: true, context: context);
      // toast("Please Enter First Name");
    }
    else if(lName.isEmpty){
      dialog(msg: "Please Enter Last Name", isError: true, context: context);
      // toast("Please Enter First Name");
    }
    else if(mobile.isEmpty){
      dialog(msg: "Please Enter Mobile Number", isError: true, context: context);
      // toast("Please Enter First Name");
    }
    else if(acNo.isEmpty){
      dialog(msg: "Please Enter Account Number", isError: true, context: context);
      // toast("Please Enter First Name");
    }
    else if(selBank.isEmpty){
      dialog(msg: "Please Select Bank Name", isError: true, context: context);
      // toast("Please Enter First Name");
    }
    else if(ifsc.isEmpty){
      dialog(msg: "Please Enter IFSC Code", isError: true, context: context);
      // toast("Please Enter First Name");
    }
    else{
      print('First Name: ${firstNameController.text}');
      print('Last Name: ${lastNameController.text}');
      print('Mobile: ${mobileController.text}');
      print('Account No: ${accountNoController.text}');
      print('Bank Name: ${bankNameController.text}');
      print('IFSC Code: ${ifscCodeController.text}');

      var benRegData=await apiHandler.registerBenefeciary(widget.remDetails!['remitter_mobile'], widget.sesToken, fName, lName, mobile, selBank, ifsc, acNo);
      print(benRegData);
      if(benRegData['status']==true)
        {
          dialog(msg: "Beneficiary Added Succesfully", isError: false, context: context);
          Future.delayed(Duration(milliseconds: 5000));
          Navigator.pop(context);

        }
      else
        {
          dialog(msg: "${benRegData['status_desc']}", isError: true, context: context);
        }
    }



  }
}
