import 'dart:convert';
import 'dart:io';

import 'package:flutter/cupertino.dart';
import 'package:flutter/material.dart';
import 'package:flutter/services.dart';

void main()
{
  runApp(MaterialApp(home: MyApp(),debugShowCheckedModeBanner: false,));
}

class MyApp extends StatefulWidget {
  const MyApp({super.key});

  @override
  State<MyApp> createState() => _MyAppState();
}

class _MyAppState extends State<MyApp> {

  bool isCon=false;
  Socket? _clientSocket;

  static const platform = const MethodChannel('com.tech4lyf.zpe_matm');
  Map receivedMessage = {}; // Variable to hold received message

  @override
  void initState() {
    // TODO: implement initState
    super.initState();
    connect();

    platform.setMethodCallHandler((call) async {
      print("METHOD::${call.method}");
      if (call.method == 'matmResponse') {
        Map receivedData = call.arguments;
        print("ARGS1::${call.arguments}");
          receivedMessage = receivedData ?? {};
          // print("MATMRESP::${int.parse(receivedMessage['message']) > 0}");
          print("ISCON::$isCon");
          if(isCon){
            print("Sending..");
            String response = receivedMessage.toString();
            _clientSocket!.write(response);
            _clientSocket!.flush();
          }

      }

    });

  }

  @override
  Widget build(BuildContext context) {


    SystemChrome.setEnabledSystemUIMode(SystemUiMode.leanBack);

    return Scaffold(
      appBar: AppBar(
        actions: [
          IconButton(onPressed: (){

          }, icon: Icon(Icons.refresh)),

        ],
      ),
      body: Column(
        mainAxisAlignment: MainAxisAlignment.center,
        children: [
          Icon(Icons.signal_wifi_4_bar_outlined,color: isCon?Colors.green:Colors.red,size: 40,),
          GestureDetector(
              onTap: (){
                print("Sending");
                _clientSocket!.write("Hi");
                _clientSocket!.flush();
                // startAtm("0", "ZRT5042010", "0", "ZPETXN000002");
              },
              child: Image.asset("assets/images/zpe_new_atm_logo.png")),
          // Text("Device Disonnected",style: TextStyle(fontSize: 20,fontWeight: FontWeight.bold),)
        ],
      ),
    );
  }
  // Future<void> connect() async {
  //   try {
  //     // Connect to the server
  //     Socket socket = await Socket.connect('192.168.0.155', 12345);
  //     // Send data to the server
  //     Map<String,dynamic> atmData={
  //       "amount":100,
  //       "rId":''
  //     };
  //
  //     String dataToSend = atmData.toString();
  //     print(dataToSend);
  //     socket.write(dataToSend);
  //     await socket.flush();
  //     await socket.close();
  //
  //     print('Data sent to server.');
  //   } catch (e) {
  //     print('Error: $e');
  //   }
  // }

  Future<void> connect() async {
    try {
      // Create a server socket
      ServerSocket serverSocket = await ServerSocket.bind('0.0.0.0', 12345);
      print('Server started. Waiting for clients...');

      // Listen for incoming connections
      serverSocket.listen((Socket clientSocket) {
        print('Client connected: ${clientSocket.remoteAddress.address}:${clientSocket.remotePort}');
        setState(() {
          isCon=true;
          _clientSocket=clientSocket;
        });

        // Handle data received from the client
        // clientSocket.transform(utf8.decoder).listen((String data) {
        //   print('Received from client: $data');
        // });

        clientSocket.listen((List<int> data) {
          // Decode the byte list
          String decodedData = utf8.decoder.convert(data);
          print('Received from client: $decodedData');
try {
  List<String> keyValuePairs = decodedData.replaceAll("{", "").replaceAll(
      "}", "").split(", ");

  Map<String, dynamic> _data = {};
  for (String pair in keyValuePairs) {
    List<String> keyValue = pair.split(": ");
    _data[keyValue[0]] = keyValue[1];
  }

  // var _data=jsonEncode(decodedData);
  startAtm(_data['type'], _data['rId'], _data['amount'], _data['txnId']);
}catch(e){
  print("INVALID DATA${e.toString()}");
}
        },onDone: (){
          print('Client disconnected: ${clientSocket.remoteAddress.address}:${clientSocket.remotePort}');
          setState(() {
            isCon=false;
          });
        });
      });
    } catch (e) {
      print('Error: $e');
    }
  }

  Future<void> startAtm(String type,String rId,String amt,String txnId)
  async {
    try{
      print("MATMCALL");
      final String result = await platform.invokeMethod('openMatmActivity',{'type': type,'retId':rId,'amt':amt,'txnId':txnId});
      print('Received message from MATMActivity: $result');
    } on PlatformException catch (e) {
      print('Error: ${e.message}');
    }
  }


}
