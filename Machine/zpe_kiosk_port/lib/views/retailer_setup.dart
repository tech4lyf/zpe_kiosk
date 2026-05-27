import 'package:flutter/material.dart';

class RetailerInfoPage extends StatefulWidget {
  @override
  _RetailerInfoPageState createState() => _RetailerInfoPageState();
}

class _RetailerInfoPageState extends State<RetailerInfoPage> {
  final TextEditingController _retailerNameController = TextEditingController();
  final TextEditingController _machineIdController = TextEditingController();
  final TextEditingController _mpinController = TextEditingController();

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: Text('Retailer Information'),
      ),
      body: Padding(
        padding: EdgeInsets.all(16.0),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Text(
              'Retailer Name:',
              style: TextStyle(fontSize: 16.0),
            ),
            TextFormField(
              controller: _retailerNameController,
              decoration: InputDecoration(
                hintText: 'Enter retailer name',
              ),
            ),
            SizedBox(height: 20.0),
            Text(
              'Machine ID:',
              style: TextStyle(fontSize: 16.0),
            ),
            TextFormField(
              controller: _machineIdController,
              decoration: InputDecoration(
                hintText: 'Enter machine ID',
              ),
            ),
            SizedBox(height: 20.0),
            TextFormField(
              controller: _machineIdController,
              decoration: InputDecoration(
                hintText: 'Enter Retailer Phone',
              ),
            ),
            SizedBox(height: 20.0),
            Text(
              'MPIN:',
              style: TextStyle(fontSize: 16.0),
            ),
            TextFormField(
              controller: _mpinController,
              obscureText: true,
              decoration: InputDecoration(
                hintText: 'Enter MPIN',
              ),
            ),
            SizedBox(height: 40.0),
            Center(
              child: ElevatedButton(
                onPressed: () {
                  // Process the retailer information here
                  String retailerName = _retailerNameController.text;
                  String machineId = _machineIdController.text;
                  String mpin = _mpinController.text;
                  // Do something with the data, like saving it to a database
                  print('Retailer Name: $retailerName');
                  print('Machine ID: $machineId');
                  print('MPIN: $mpin');
                },
                child: Text('Save'),
              ),
            ),
          ],
        ),
      ),
    );
  }

  @override
  void dispose() {
    _retailerNameController.dispose();
    _machineIdController.dispose();
    _mpinController.dispose();
    super.dispose();
  }
}
