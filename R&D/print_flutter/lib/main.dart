import 'package:flutter/cupertino.dart';
import 'package:flutter/material.dart';
import 'package:flutter/services.dart';

void main()
{
  runApp(MaterialApp(home: PrintTest()));
}

class PrintTest extends StatefulWidget {
  const PrintTest({super.key});

  @override
  State<PrintTest> createState() => _PrintTestState();
}

class _PrintTestState extends State<PrintTest> {

  static const platform = const MethodChannel('com.tech4lyf.print_flutter');

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: Text("Print Test"),
      ),
      body: Column(
        children: [
          ElevatedButton(onPressed: () async {
              try {
                String amt="100";
                final String result = await platform.invokeMethod('printReceipt',{'amt': amt});

                print('Received message from AcceptActivity: $result');
              } on PlatformException catch (e) {
                print('Error: ${e.message}');
              }

          }, child: Text("Print"))
        ],
      ),
    );
  }
}
