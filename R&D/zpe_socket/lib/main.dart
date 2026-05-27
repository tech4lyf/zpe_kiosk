import 'dart:convert';
import 'dart:io';
import 'dart:math';

import 'package:flutter/cupertino.dart';
import 'package:flutter/material.dart';
import 'package:zpe_socket/toast.dart';

void main(){
  runApp(MaterialApp(home:MyApp()));
}

class MyApp extends StatefulWidget {
  const MyApp({super.key});

  @override
  State<MyApp> createState() => _MyAppState();
}

class _MyAppState extends State<MyApp> {

  Socket? _socket;
  TextEditingController ipCon=TextEditingController();
  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(),
      body: Center(
        child: Column(
          children: [
            TextField(
              controller: ipCon,
            ),
            ElevatedButton(

              child: Text("Connect"),
              onPressed: (){
                connect(ipCon.text);
              },
            ),
            ElevatedButton(

              child: Text("Start"),
              onPressed: (){
                // connect(ipCon.text);
                int _randomNumber = 0;
                final Random _random = Random();
                int txnId=_random.nextInt(100);
                sendData("1", "ZRT5042010", "100", "$txnId");
              },
            ),
          ],
        ),
      ),
    );
  }

  Future<void> sendData(String type,String rId,String amt,String txnId)
  async {
    print("MATMTID1::$txnId");
    Map<String,dynamic> atmData={
      "amount":amt,
      "rId":rId,
      "type":type,
      "txnId":txnId
    };
    // String response = atmData.toString();
    // _clientSocket!.write(response);
    // _clientSocket!.flush();

    _socket!.write(atmData.toString());
    // await _socket!.flush();
    // await _socket!.close();
    _socket!.listen((List<int> data) {
      // Decode the byte list
      String decodedData = utf8.decoder.convert(data);
      print('Received from Server: $decodedData');

      try {
        List<String> keyValuePairs = decodedData.replaceAll("{", "").replaceAll(
            "}", "").split(", ");

        Map<String, dynamic> _data = {};
        for (String pair in keyValuePairs) {
          List<String> keyValue = pair.split(": ");
          _data[keyValue[0]] = keyValue[1];
        }

        // var _data=jsonEncode(decodedData);
        // startAtm(_data['type'], _data['rId'], _data['amount'], _data['txnId']);
        if(_data['tType']=='balance'){
          if(_data['flag']=='success') {
            dialog(msg: "Your Available Balance is ${_data['bAmt']}",
                isError: false,
                context: context);
            // Future.delayed(Duration(seconds: 5)).then((value) {
            //   Navigator.of(context).pushAndRemoveUntil(
            //       MaterialPageRoute(builder: (context) =>
            //           ZpeMain()), (Route<dynamic> route) => false);
            // });
          }
          else{
            dialog(msg: "${_data['msg ']}",
                isError: true,
                context: context);
            // Future.delayed(Duration(seconds: 5)).then((value) {
            //   Navigator.of(context).pushAndRemoveUntil(
            //       MaterialPageRoute(builder: (context) =>
            //           ZpeMain()), (Route<dynamic> route) => false);
            // });
          }
        }
        else if(_data['tType']=='cash'){
          if(_data['flag']=='success') {
            // if (isMobile) {
            //   // creditToWallet(amount);
            // }
            // else {
              // DispenseHelper dispenseHelper=DispenseHelper(callback: (String fb){
              //
              // });
              // // dispenseHelper.dispense((receivedMessage['TRANS_AMOUNT'].toInt()).toString());
              // doorCmd(amount);
              // Future.delayed(Duration(seconds: 2)).then((value) {
              //   dispenseHelper.dispense(amount);
              //
              // });
              // Navigator.push(context, MaterialPageRoute(builder: (context) =>
              //     SuccessfulTransactionPage(
              //       amt: amount, txnId: refId, txnType: "CARDWD",isWalTxn: false,wBal: "",)));
            // }
          }
          else{
            dialog(msg: "${_data['msg']}",
                isError: true,
                context: context);
            // Future.delayed(Duration(seconds: 5)).then((value) {
            //   Navigator.of(context).pushAndRemoveUntil(
            //       MaterialPageRoute(builder: (context) =>
            //           ZpeMain()), (Route<dynamic> route) => false);
            // });
          }
        }
      }catch(e){
        print("INVALID DATA${e.toString()}");
      }

    });
  }

  Future<void> connect(String ip) async {
    try {
      //PAX IP
      // Connect to the server
      // Socket socket = await Socket.connect('192.168.0.156', 12345);
      print("PAXIP::$ip");
      Socket socket = await Socket.connect('$ip', 12345);
      // Send data to the server
      _socket=socket;
      String dataToSend = "{}";
      socket.write(dataToSend);
      // await socket.flush();
      // await socket.close();
      print('Data sent to server.');
      // socket.listen((List<int> data) {
      //   String decodedData = utf8.decoder.convert(data);
      //   print('Received from Server: $decodedData');
      // });
    } catch (e) {
      print('Error: $e');
    }
  }

}
