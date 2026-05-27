import 'dart:convert';

import 'package:flutter/material.dart';
import 'package:zpe_retailer/constants/appConstants.dart';
import 'package:zpe_retailer/helpers/apiHandler.dart';
import 'package:zpe_retailer/models/retailer.dart';
import 'package:zpe_retailer/widgets/backButton.dart';

class MyQRScreen extends StatefulWidget {

  final Retailer retailer;
  const MyQRScreen({super.key, required this.retailer});

  @override
  State<MyQRScreen> createState() => _MyQRScreenState();
}

class _MyQRScreenState extends State<MyQRScreen> {

  String qr="";
  String mobile="";
  String shopName="";
  String agentName="";
  @override
  void initState() {
    // TODO: implement initState
    super.initState();
    getQR();

  }

  ApiHandler apiHandler=ApiHandler();
  Future<void> getQR() async {

    var qrData=await apiHandler.getQR(retailer:widget.retailer);
    print("QRDATA::$qrData");
    print("QRDATA::${qrData['upi_qr']}");
    setState(() {
      if(qrData['status']==true) {
        qr = qrData['upi_qr']??"";
        mobile = qrData['retailer_details']['mobile']??"";
        agentName = qrData['retailer_details']['name']??"";
        shopName = qrData['retailer_details']['shop_name']??"";

      }
    });

  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        automaticallyImplyLeading: false,
        titleSpacing: 0,
        backgroundColor: Constants.primaryColor,
        title: BackBtn(title: "ZPe QR",),
      ),
      body: Center(child: Column(
        mainAxisAlignment: MainAxisAlignment.center,
        children: [

          SizedBox(
            height: 250,
            width: 250,
            child: Card(
              shape: RoundedRectangleBorder(
                borderRadius: BorderRadius.circular(20.0),
              ),
              color: Colors.white,
              elevation: 0.3,
              child: Container(
                padding: const EdgeInsets.all(10.0),
                width: double.infinity,
                child: qr.isEmpty?CircularProgressIndicator():imageFromBase64String(qr.split("base64,").last),
              ),),
            // child: Card(
            //   child: qr.isEmpty?CircularProgressIndicator():imageFromBase64String(qr.split("base64,").last),
            // ),
          ),
          Padding(
            padding: const EdgeInsets.all(8.0),
            child: Column(
              children: [
                Text("${agentName}",style: TextStyle(
                fontSize: 14,
                fontWeight: FontWeight.bold
            )),
                Text("${mobile}",style: TextStyle(
                    fontSize: 14,
                    fontWeight: FontWeight.w600
                )),
              ],
            ),
          )

        ],
      )),

    );
  }

  Image imageFromBase64String(String base64String) {
    return Image.memory(base64Decode(base64String));
  }
}
