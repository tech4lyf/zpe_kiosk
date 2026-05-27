import 'package:flutter/material.dart';

class OTPDialog extends StatelessWidget {

  final VoidCallback onSubmit;
  final TextEditingController otpCon;

  OTPDialog({Key? key,required this.onSubmit, required this.otpCon}):super(key:key);

  @override
  Widget build(BuildContext context) {
    return AlertDialog(
      title: Text('Enter OTP'),
      content: Column(
        mainAxisSize: MainAxisSize.min,
        children: <Widget>[
          TextFormField(
            controller: otpCon,
            decoration: InputDecoration(
              labelText: 'OTP',
              hintText: 'Enter OTP here',
            ),
            keyboardType: TextInputType.number,
            maxLength: 6, // Set the maximum length of OTP
            textAlign: TextAlign.center,
            onChanged: (value) {
              // Handle OTP changes if needed
            },
          ),
        ],
      ),
      actions: <Widget>[
        ElevatedButton(
          onPressed: () {
            Navigator.of(context).pop(); // Close the dialog
          },
          child: Text('Cancel'),
        ),
        ElevatedButton(
          onPressed: () =>onSubmit(),
          child: Text('Submit'),
        ),
      ],
    );
  }
}
