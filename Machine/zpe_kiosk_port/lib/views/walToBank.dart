import 'package:flutter/material.dart';
import 'package:zpe_kiosk/constants/constants.dart';

import '../l10n/l10n.dart';



class BeneficiaryPage extends StatefulWidget {
  @override
  _BeneficiaryPageState createState() => _BeneficiaryPageState();
}

class _BeneficiaryPageState extends State<BeneficiaryPage> {
  TextEditingController amountController = TextEditingController();
  TextEditingController mpinController = TextEditingController();
  String selectedBeneficiary = '';

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        backgroundColor: AppColors.primaryColor,
        title: Text('Beneficiary Page',style: TextStyle(color: Colors.white),),
      ),
      body: Padding(
        padding: EdgeInsets.all(16.0),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.center,
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            Image.asset(
                "assets/images/zpe_mbag.png", height: 200, fit: BoxFit.fill),
            Text("Wallet to Bank",style: TextStyle(fontSize:30,fontWeight: FontWeight.bold ),),
            Row(
              mainAxisAlignment: MainAxisAlignment.spaceBetween,
              children: [
                Expanded(
                  flex: 4,
                  child: DropdownButtonFormField<String>(
                    value: selectedBeneficiary,
                    onChanged: (newValue) {
                      setState(() {
                        selectedBeneficiary = newValue!;
                      });
                    },
                    items: <String>['','Kumar Indian Bank', 'Mohan ICICI', 'Beneficiary 3'] // Add your beneficiaries here
                        .map<DropdownMenuItem<String>>((String value) {
                      return DropdownMenuItem<String>(
                        value: value,
                        child: Text(value),
                      );
                    }).toList(),
                    decoration: InputDecoration(
                      // labelText: 'Select Beneficiary',
                      border: OutlineInputBorder(),
                    ),
                  ),
                ),
                Expanded(
                  flex: 1,
                  child: IconButton(
                    onPressed: () {
                      // Implement logic for add new beneficiary
                      // This function can be used to navigate to a new screen or perform other actions
                      print('Add new beneficiary');
                      _showAddBeneficiaryDialog(context);
                    },
                    icon: Icon(Icons.add),
                  ),
                ),
              ],
            ),
            SizedBox(height: 20.0),
            TextFormField(
              controller: amountController,
              keyboardType: TextInputType.number,
              decoration: InputDecoration(
                labelText: L10n.translate('Enter Amount'),
                border: OutlineInputBorder(),
              ),
            ),
            SizedBox(height: 20.0),
            TextFormField(
              keyboardType: TextInputType.number,
              controller: mpinController,
              obscureText: true,
              decoration: InputDecoration(
                labelText: L10n.translate('Enter MPIN'),
                border: OutlineInputBorder(),
              ),
            ),
            SizedBox(height: 20.0),
            ElevatedButton(
              style: TextButton.styleFrom(
                backgroundColor: AppColors.primaryColor
              ),
              onPressed: () {
                // Implement submit logic here
                print('Selected Beneficiary: $selectedBeneficiary');
                print('Entered Amount: ${amountController.text}');
                print('Entered MPIN: ${mpinController.text}');
                // You can perform actions like sending data to backend, etc.
              },
              child: Text(L10n.translate('Submit'),style: TextStyle(color: Colors.white),),
            ),
          ],
        ),
      ),
    );
  }

  Future<void> _showAddBeneficiaryDialog(BuildContext context) async {
    return showDialog(
      context: context,
      builder: (BuildContext context) {
        return AlertDialog(
          title: Text('Add New Beneficiary'),
          content: SingleChildScrollView(
            child: ListBody(
              children: [
                TextField(
                  decoration: InputDecoration(
                    labelText: 'Enter Beneficiary Name',
                    border: OutlineInputBorder(),
                  ),
                ),
                SizedBox(height: 20.0),
                TextField(
                  decoration: InputDecoration(
                    labelText: 'Enter Account Number',
                    border: OutlineInputBorder(),
                  ),
                ),
                SizedBox(height: 20.0),
                TextField(
                  decoration: InputDecoration(
                    labelText: 'Enter IFSC Number',
                    border: OutlineInputBorder(),
                  ),
                ),
              ],
            ),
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
                // Add logic to save new beneficiary
                // You can get values from TextFields and perform necessary actions
                print('New Beneficiary added');
                Navigator.of(context).pop();
              },
              child: Text('Save'),
            ),
          ],
        );
      },
    );
  }
}
