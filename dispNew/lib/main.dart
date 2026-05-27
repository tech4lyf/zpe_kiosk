import 'package:flutter/material.dart';
import 'package:flutter/services.dart';

void main(){
  runApp(MaterialApp(home: MyApp(),));
}

class MyApp extends StatefulWidget {
  const MyApp({super.key});

  @override
  State<MyApp> createState() => _MyAppState();
}

class _MyAppState extends State<MyApp> {
  static const platform = MethodChannel('com.tech4lyf.dispnew');

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: Center(
        child: ElevatedButton(onPressed: (){
          dispense("1000");
        }, child: Text("Dispense")),
      ),
    );
  }

  Future<void> dispense(String amt) async {
    try {
      final String result = await platform.invokeMethod('dispense');
      print(result); // This will print the returned value from Kotlin
    } on PlatformException catch (e) {
      print("Failed to Dispense: '${e.message}'");
    }
  }
}
