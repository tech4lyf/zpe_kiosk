import 'package:flutter/cupertino.dart';
import 'package:flutter/material.dart';
import 'package:shared_preferences/shared_preferences.dart';
import 'package:zpe_kiosk/constants/constants.dart';
import 'package:zpe_kiosk/helpers/apihandler.dart';
import 'package:zpe_kiosk/helpers/toast.dart';
import 'package:zpe_kiosk/views/txnSuccess.dart';
import 'package:zpe_kiosk/widgets/num_pads.dart';
import 'package:zpe_kiosk/widgets/num_pads_mob.dart';

import '../l10n/l10n.dart';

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
  String bName=L10n.translate('Select beneficiary');
  String? benPhone="";
  List<String> bankNames=[];
  String selBank="";

  String acNo="";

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
    benName.insert(0,L10n.translate("Select beneficiary"));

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
          child: Row(
            mainAxisAlignment: MainAxisAlignment.center,
            children: [
          Expanded(
            child: Column(
              mainAxisAlignment: MainAxisAlignment.center,
              crossAxisAlignment: CrossAxisAlignment.center,
              children: [
                Center(
                  child: Padding(
                    padding: const EdgeInsets.all(8.0),
                    child: Card(
                      child: Padding(
                        padding: EdgeInsets.all(20),
                        child: Column(
                          mainAxisAlignment: MainAxisAlignment.center,
                          children: [
                            Row(
                              mainAxisAlignment: MainAxisAlignment.center,
                              children: [
                                DropdownButton<String>(
                                                          value: bName, // Initial value
                                onChanged: (String? newValue) {
                                setState(() {
                                  // Handle dropdown value change
                                  print(newValue!.split('-').first);
                                  _benName=newValue!.split('-').first;
                                  acNo=newValue;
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
                                    print("${_benName=acNo.split('-').last}");
                                    print("${benId=getAccountNoByName(benList, acNo!.split('-').first)}");
                                    print("${benList[0]}");


                                    var beneficiary = benList.firstWhere(
                                          (bene) => bene["bene_id"] == benId,
                                      orElse: () => {},
                                    );

                                    print("${beneficiary}");

                                    if(beneficiary.isNotEmpty) {
                                      showBeneficiaryDialog(
                                          context, beneficiary);
                                    }
                                    else{
                                      dialog(msg: "Please select Beneficiary", isError: true, context: context);
                                    }

                                  },
                                  child: Card(
                                    color: AppColors.orange,
                                    child: Padding(
                                      padding: const EdgeInsets.all(8.0),
                                      child: Row(
                                        children: [
                                          Icon(Icons.info),
                                          Text("View Details",style: TextStyle(
                                            color:  AppColors.primaryColor,
                                          ),),
                                      ]),
                                    ),
                                  ),
                                ),

                              ],
                            ),
                            GestureDetector(
                              onTap: (){
                                showDialog(
                                  context: context,
                                  builder: (BuildContext context) {
                                    return AlertDialog(
                                      title: Text(L10n.translate('Fill Beneficiary Data')),
                                      content: Column(
                                        mainAxisSize: MainAxisSize.min,
                                        children: [
                                          TextFormField(
                                            controller: firstNameController,
                                            decoration: InputDecoration(labelText: L10n.translate('First Name')),
                                          ),
                                          TextFormField(
                                            controller: lastNameController,
                                            decoration: InputDecoration(labelText: L10n.translate('Last Name')),
                                          ),
                                          TextFormField(
                                            controller: mobileController,
                                            decoration: InputDecoration(labelText: L10n.translate('Mobile')),
                                          ),
                                          TextFormField(
                                            controller: accountNoController,
                                            decoration: InputDecoration(labelText: L10n.translate('Account No')),
                                          ),
                                          // TextFormField(
                                          //   controller: bankNameController,
                                          //   decoration: InputDecoration(labelText: 'Bank Name'),
                                          // ),
                                          // DropdownButton<String>(
                                          //   isExpanded:true,
                                          //   value: selBank, // Initial value
                                          //   onChanged: (String? newValue) {
                                          //     // Handle dropdown value change
                                          //     setState(() {
                                          //       selBank=newValue!;
                                          //       print("SELBANK:${selBank}");
                                          //     });
                                          //
                                          //     // print(benList['bene_name']);
                                          //     // int index=benList.indexOf("PAMILA G")
                                          //     // print(benList.indexOf("PAMILA G"));
                                          //
                                          //   },
                                          //   items: bankNames
                                          //       .map<DropdownMenuItem<String>>((String value) {
                                          //     return DropdownMenuItem<String>(
                                          //       value: value,
                                          //       child: Text(value),
                                          //     );
                                          //   }).toList(),
                                          // ),
                                          Autocomplete<String>(
                                            optionsBuilder: (TextEditingValue textEditingValue) {
                                              if (textEditingValue.text.isEmpty) {
                                                return const Iterable<String>.empty();
                                              }
                                              return bankNames.where((String bank) {
                                                return bank.toLowerCase().contains(textEditingValue.text.toLowerCase());
                                              });
                                            },
                                            onSelected: (String selection) {
                                              setState(() {
                                                selBank = selection;
                                              });
                                              print("Selected Bank: $selBank");
                                            },
                                            fieldViewBuilder: (BuildContext context, TextEditingController textEditingController, FocusNode focusNode, VoidCallback onFieldSubmitted) {
                                              return TextFormField(
                                                controller: textEditingController,
                                                focusNode: focusNode,
                                                decoration: InputDecoration(
                                                  labelText: 'Select Bank',
                                                  border: OutlineInputBorder(),
                                                ),
                                              );
                                            },
                                            optionsViewBuilder: (BuildContext context, AutocompleteOnSelected<String> onSelected, Iterable<String> options) {
                                              return Align(
                                                alignment: Alignment.topLeft,
                                                child: Material(
                                                  elevation: 4.0,
                                                  child: Container(
                                                    width: MediaQuery.of(context).size.width - 32, // Full width of parent with padding
                                                    child: ListView.builder(
                                                      padding: EdgeInsets.all(8.0),
                                                      itemCount: options.length,
                                                      itemBuilder: (BuildContext context, int index) {
                                                        final String option = options.elementAt(index);
                                                        return GestureDetector(
                                                          onTap: () {
                                                            onSelected(option);
                                                          },
                                                          child: ListTile(
                                                            title: Text(option),
                                                          ),
                                                        );
                                                      },
                                                    ),
                                                  ),
                                                ),
                                              );
                                            },
                                          ),
                                          TextFormField(
                                            controller: ifscCodeController,
                                            decoration: InputDecoration(labelText: L10n.translate('IFSC Code')),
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

                ),
                TextField(
                  textAlign: TextAlign.center,
                  style: TextStyle(
                      fontSize: 20,
                      color: Colors.white
                  ),
                  enabled: false,
                  controller: amtCon,
                  decoration: InputDecoration(
                      hintText: L10n.translate('Enter Amount'),
                      hintStyle: TextStyle(
                          color: Colors.white
                      )
                  ),
                ),

              ],
            ),
          ),

              Expanded(child:Column(
                  children: [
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
                              if (int.parse(amount) < 100 || int.parse(amount) > 100000) {
                                // toast(
                                //     "Amount should be greater than 200 & lesser than 5000 ");
                                dialog(msg: L10n.translate('Amount should be greater than 100 & lesser than 100000'), isError: true, context: context);
                              }
                              else {
                                // if (int.parse(amount) % 100 == 0) {
                                  // toast('$amount is a round-off of 100'); // If the remainder is 0, it's a round-off
                                  // startTxn();
                                  // _openMatmActivity(amount);
                                  showLoadingDialog(context: context, onCancel: (){});
                                  transfer(benId!,_benName!,amount);

                                // } else {
                                //   // toast('$amount is not a round-off of 100');
                                //   dialog(msg: "$amount is not a round-off of 100", isError: true, context: context);
                                // }
                              }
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
                            if (int.parse(amount) < 100 || int.parse(amount) > 100000) {
                              // toast(
                              //     "Amount should be greater than 200 & lesser than 5000 ");
                              dialog(msg: L10n.translate('Amount should be greater than 100 & lesser than 100000'), isError: true, context: context);
                            }
                            else {
                              // if (int.parse(amount) % 100 == 0) {
                                // toast('$amount is a round-off of 100'); // If the remainder is 0, it's a round-off
                                // startTxn();
                                // _openMatmActivity(amount);
                                showLoadingDialog(context: context, onCancel: (){});
                                transfer(benId!,_benName!,amount);

                              // } else {
                              //   // toast('$amount is not a round-off of 100');
                              //   dialog(msg: "$amount is not a round-off of 100", isError: true, context: context);
                              // }
                            }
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
                  ]) )
            ],
          ),
        ),
      ),
    );
  }

  Future<void> transfer(String benId,String benName,String amt)
  async {

    Future.delayed(Duration(seconds: 1)).then((value) async {
      print("BENMOB:$benPhone");
      Map<String,dynamic> transMap=await apiHandler.payoutTransaction(widget.remDetails['remitter_mobile'], widget.sesToken, benPhone!,_benName!, benId, amt);
      print(transMap);
      if(transMap['trans_status']=="SUCCESS")
      {
        dismissLoadingDialog(context);
        Navigator.push(context, MaterialPageRoute(builder: (context)=>SuccessfulTransactionPage(amt:amount,txnId: "${transMap['trans_id']}",txnType: "Bank Transfer/Wallet",isWalTxn: true,wBal: widget.balance,)));
      }
      else{
        dismissLoadingDialog(context);
        dialog(msg: "Transaction Failed!\n${transMap['status_desc']}", isError: true, context: context);
      }
    });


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
  void showBeneficiaryDialog(BuildContext context, var beneficiary) {
    showDialog(
      context: context,
      builder: (BuildContext context) {
        return AlertDialog(
          title: Text('Beneficiary Details'),
          content: Column(
            mainAxisSize: MainAxisSize.min,
            children: [
              // _buildDialogRow('ID', '${beneficiary['bene_id']}'),
              _buildDialogRow('Name', '${beneficiary['bene_name']}'),
              _buildDialogRow('Mobile', '${beneficiary['bene_mobile']}'),
              _buildDialogRow('Account No.', '${beneficiary['bene_account_no']}'),
              _buildDialogRow('Bank Name', '${beneficiary['bene_bank_name']}'),
              _buildDialogRow('IFSC Code', '${beneficiary['bene_ifsc_code']}'),
            ],
          ),
          actions: [
            GestureDetector(
              onTap: () async {
                Navigator.pop(context);
                final SharedPreferences prefs = await SharedPreferences.getInstance();
                final keys = prefs.getKeys();
                for (String key in keys) {
                  final value = prefs.get(key);
                  print('SharedPreferences: $key = $value'); // Logs each key-value pair
                }
                print("PHONE::${prefs.getString("phone")}");
                var resp=await apiHandler.delRemitter(prefs.getString("phone")!, widget.sesToken, beneficiary['bene_id']);
                if(resp['status']==true){
                  toast("Benefeciary Deleted Succesfully");
                  Navigator.pop(context);

                }
                else{
                  dialog(msg: "${resp['status_desc']}", isError: true, context: context);
                }
              },
              child: Card(
                child: Padding(
                  padding: const EdgeInsets.all(10.0),
                  child: Row(
                    mainAxisSize: MainAxisSize.min,
                    children: [
                      Icon(Icons.delete,color: Colors.red,),
                      Text('Delete',style: TextStyle(
                        color: Colors.red
                      ),),
                    ],
                  ),
                ),
              ),
            ),
            TextButton(
              onPressed: () async {
                Navigator.of(context).pop();

              },
              
              child: Text('Close'),
            ),
          ],
        );
      },
    );
  }
  Widget _buildDialogRow(String title, String value) {
    return Padding(
      padding: const EdgeInsets.symmetric(vertical: 4.0),
      child: Row(
        children: [
          Expanded(
            flex: 1,
            child: Text(
              '$title:',
              style: TextStyle(fontWeight: FontWeight.bold),
            ),
          ),
          Expanded(
            flex: 2,
            child: Text(value),
          ),
        ],
      ),
    );
  }
}
