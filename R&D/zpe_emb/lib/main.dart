import 'package:flutter/cupertino.dart';
import 'package:flutter/material.dart';
import 'package:flutter/widgets.dart';
import 'package:fluttertoast/fluttertoast.dart';
import 'package:zpe_emb/EmbeddedHelper.dart';
import 'package:zpe_emb/dispenser.dart';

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

String feedBack="";
String fb="";

  late EmbeddedHelper embed;
  refreshUI(String _fb){
    print("REFRESHING");
    setState(() {
      fb=fb+"\n"+_fb;
    });
  }

  @override
  void initState() {
    // TODO: implement initState
    super.initState();
    embed=EmbeddedHelper(callback: (String fb) {
      print("FEEDBACK::$fb");
      refreshUI(fb);

    });

  }

  TextEditingController _amCon=TextEditingController();
  TextEditingController _amCon1=TextEditingController();
  @override
  Widget build(BuildContext context) {
    return Scaffold(

      appBar: AppBar(
        actions: [
          IconButton(onPressed: (){
            setState(() {
              fb="";
            });
          }, icon: Icon(Icons.delete),


          ),
        ],
      ),
      body: Padding(
        padding: EdgeInsets.all(20),
        child: Column(
          children: [
            Expanded(child: SingleChildScrollView(child: Text(fb))),
            Expanded(
              child: Column(
                children: [
                  ElevatedButton(onPressed: (){
                    embed.connect();
                  }, child: Text("Connect")),
                  ElevatedButton(onPressed: (){
                    embed.sendCmd("*F1AA#");
                  }, child: Text("DOOR 1 UNLOCK")),
                  TextField(
                    controller: _amCon1,
                    keyboardType: TextInputType.number,
                    decoration: InputDecoration(
                        hintText: 'Amount in Rs',
                        hintStyle: TextStyle(
                            color: Colors.white
                        )
                    ),
                  ),
                  TextField(
                    controller: _amCon,
                    keyboardType: TextInputType.number,
                    decoration: InputDecoration(
                        hintText: 'No.of Notes',
                        hintStyle: TextStyle(
                            color: Colors.white
                        )
                    ),
                  ),
                  ElevatedButton(onPressed: (){


                    if(_amCon.text==""){
                      toast("Enter Amount!");
                    }
                    else{
                      int amt=int.parse(_amCon.text);
                      if(amt<10) {
                        embed.sendCmd("*F20${_amCon.text}#");
                        refreshUI("*F20${_amCon.text}#");
                        Future.delayed(Duration(seconds: 1)).then((value){
                          embed.sendCmd("*F2ST#");
                        });
                        DispenseHelper disp=DispenseHelper();
                        disp.dispense("200);

                      }
                      else{
                        embed.sendCmd("*F2${_amCon.text}#");
                        refreshUI("*F2${_amCon.text}#");
                        Future.delayed(Duration(seconds: 1)).then((value){
                          embed.sendCmd("*F2ST#");
                        });
                      }
                    }

                  }, child: Text("DISPENSE")),
                  Row(
                    mainAxisAlignment: MainAxisAlignment.center,
                    children: [
                      ElevatedButton(onPressed: (){
                        embed.sendCmd("*F3FR#");
                      }, child: Text("DOOR 2 OPEN")),
                      ElevatedButton(onPressed: (){
                        embed.sendCmd("*F3RE#");
                      }, child: Text("DOOR 2 CLOSE"))
                    ],
                  ),
                ],
              ),
            ),



          ],
        ),
      ),
    );
  }

void toast(String msg) {
  Fluttertoast.showToast(
      msg: msg,
      toastLength: Toast.LENGTH_LONG,
      timeInSecForIosWeb: 1);
}
}
