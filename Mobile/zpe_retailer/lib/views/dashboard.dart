import 'dart:convert';

import 'package:flutter/cupertino.dart';
import 'package:flutter/material.dart';
import 'package:flutter/widgets.dart';
import 'package:intl/intl.dart';
import 'package:zpe_retailer/constants/appConstants.dart';
import 'package:zpe_retailer/helpers/apiHandler.dart';
import 'package:zpe_retailer/helpers/navigator.dart';
import 'package:zpe_retailer/models/retailer.dart';
import 'package:zpe_retailer/models/statement_list.dart';
import 'package:zpe_retailer/views/myqr.dart';
import 'package:zpe_retailer/views/transactionsPage.dart';

class DashboardScreen extends StatefulWidget {
  final Retailer retailer;
  const DashboardScreen({super.key, required this.retailer});

  @override
  State<DashboardScreen> createState() => _DashboardScreenState();
}

class _DashboardScreenState extends State<DashboardScreen> {

  late Retailer retailer;
  List<dynamic> stmtList=[];

  @override
  void initState() {
    // TODO: implement initState
    super.initState();

    retailer=widget.retailer;
    getAepsData();

  }

  ApiHandler apiHandler=ApiHandler();

  double getTodayAmount(var stmtList){
    double total=0;
    for(var stmt in stmtList){
      if(stmt['credit']!=0) {
        print("STMT1::$stmt");
        total=stmt['credit']+total;
      }
    }
    return total;
  }
  Future<void> getAepsData() async {
    DateTime now = DateTime.now();
    DateTime tomorrow = now.add(Duration(days: 1));

    String formattedToday = DateFormat('dd-MM-yyyy').format(now);
    String formattedTomorrow = DateFormat('dd-MM-yyyy').format(tomorrow);

    var aepsData=await apiHandler.getAepsWalletStatement(sessionToken: retailer.sessionToken, dateFrom: formattedToday, dateTo: formattedTomorrow, transId: "");
    // var aepsData=await apiHandler.getWalletStatement(sessionToken: retailer.sessionToken, dateFrom: formattedToday, dateTo: formattedTomorrow, transId: "");
    print("AEPSDATA::$aepsData");
    print("AEPSDATA::${aepsData['statement_list']}");
    setState(() {
      if(aepsData['status']==true) {
        stmtList = aepsData['statement_list'];
        print("STMT::${stmtList[0]['credit']}");

      }
    });

  }

  List<StatementList> parseTransactions(String jsonString) {
    final parsed = json.decode(jsonString);
    return (parsed['statement_list'] as List)
        .map<StatementList>((json) => StatementList.fromJson(json))
        .toList();
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: Colors.white,
      body: CustomScrollView(
        slivers: <Widget>[
          SliverAppBar(
            backgroundColor: Constants.primaryColor,
            expandedHeight: 200.0,
            floating: false,
            pinned: true,
            flexibleSpace: LayoutBuilder(
              builder: (BuildContext context, BoxConstraints constraints) {
                var top = constraints.biggest.height;
                return FlexibleSpaceBar(
                    titlePadding: EdgeInsets.only(left: 16.0, bottom: 16.0),
                    title: top <= 100 ?Text('${widget.retailer.userName}'):null,
                    background: Container(
                      color: Constants.primaryColor,
                      child: Column(
                        mainAxisAlignment: MainAxisAlignment.center,
                        children: [
                          Image.asset("assets/images/aqpe_logo_trans.png",width: 200,),


                        ],
                      ),
                    )
                );
              }

            ),
          ),
          // SliverList(
          //   delegate: SliverChildBuilderDelegate(
          //         (BuildContext context, int index) {
          //       return Column(
          //         children: [
          //           ListTile(
          //             title: Text('Item #$index'),
          //           ),
          //         ],
          //       );
          //     },
          //     childCount: 50, // Number of items in the list
          //   ),
          // ),
      SliverToBoxAdapter(
        child: Container(
          decoration: BoxDecoration(
            color: Colors.white,
            borderRadius: BorderRadius.vertical(top: Radius.circular(20.0)),
          ),
          child: Padding(
            padding: const EdgeInsets.all(10.0),
            child: Column(
              mainAxisAlignment: MainAxisAlignment.center,
              crossAxisAlignment: CrossAxisAlignment.start,
              children: <Widget>[
                // Any additional widgets can go here
                SizedBox(height: 16.0),
                Column(
                  mainAxisAlignment: MainAxisAlignment.center,
                  crossAxisAlignment: CrossAxisAlignment.center,
                  children: [
                    Text('₹ ${getTodayAmount(stmtList)}', style: TextStyle(
                      fontSize: 24,
                      fontWeight: FontWeight.bold
                    )),
                    Text('Received today', style: TextStyle(
                        fontSize: 10,

                    )),
                  ],
                ),
                // SizedBox(height: 16.0),
                // ElevatedButton(
                //   onPressed: () {},
                //   child: Text('Click Me'),
                // ),
                SizedBox(height: 16.0),
                Container(
                  height: 300.0, // Fixed height for the ListView
                  child: stmtList.isEmpty?
                  Center(
                    child: Column(
                      mainAxisAlignment: MainAxisAlignment.center,
                      crossAxisAlignment: CrossAxisAlignment.center,
                      children: [
                        Icon(Icons.receipt_long,
                          size: 100,
                          color: Constants.secondaryColor,),
                        Text(
                            "No Transactions for today",
                          style: TextStyle(
                            fontSize: 20,
                            color: Constants.primaryColor,
                            fontWeight: FontWeight.bold
                          ),
                        )
                      ],
                    ),
                  )
                  :ListView.builder(
                    shrinkWrap: true,
                    physics: NeverScrollableScrollPhysics(),
                    itemCount: stmtList.length, // Number of items in the list
                    itemBuilder: (BuildContext context, int index) {
                      return ListTile(
                        title: Text('${stmtList[index]['credit']}',
                            style: TextStyle(
                            fontWeight: FontWeight.bold
                        )
                        ),
                        subtitle: Text("${stmtList[index]['date']}",
                          style: TextStyle(
                          fontSize: 12
                        ),),
                        // trailing: Text("+₹ 1",
                        //   style: TextStyle(
                        //       fontSize: 16
                        //   ),),

                        trailing: Icon(
                            stmtList[index]['credit']<=0?
                            Icons.north_east
                                :Icons.south_west
                        ),
                      );
                    },
                  ),
                ),

                SizedBox(height: 16.0),
                Center(
                  child: ElevatedButton(
                    style: ElevatedButton.styleFrom(
                        backgroundColor: Constants.secondaryColor,
                        foregroundColor: Constants.primaryColor
                    ),
                    onPressed: () {
                      navigate(context, TransactionPage(retailer: retailer,), true);
                    },
                    child: Text('View all Payments'),
                  ),
                ),
                // Text('More Content Below', style: TextStyle(fontSize: 24)),
                // Add more widgets as needed
                Padding(
                  padding: const EdgeInsets.all(10.0),
                  child: Column(
                    mainAxisAlignment: MainAxisAlignment.start,
                    crossAxisAlignment: CrossAxisAlignment.start,
                    children: [
                      Text("Quick Links",
                          style: TextStyle(
                              fontSize: 16,
                              fontWeight: FontWeight.bold
                          )
                      ),
                      Row(
                        children: [
                          Expanded(
                            child: Column(
                              children: [
                                InkWell(
                                  onTap:(){
                  navigate(context, MyQRScreen(retailer: retailer,), true);
                },
                                  child: Card(
                                    color:Constants.secondaryColor,
                                    child: Padding(
                                      padding: const EdgeInsets.all(8.0),
                                      child: Icon(Icons.qr_code,color: Constants.primaryColor,),
                                    ),
                                  ),
                                ),
                                Text("My QR Code",
                                    style: TextStyle(
                                    fontSize: 16,
                                ))
                              ],
                            ),
                          ),
                          Expanded(
                            child: Column(
                              children: [
                                Card(
                                  color:Constants.secondaryColor,
                                  child: Padding(
                                    padding: const EdgeInsets.all(8.0),
                                    child: Icon(Icons.support_agent,color: Constants.primaryColor,),
                                  ),
                                ),
                                Text("Support")
                              ],
                            ),
                          ),
                          Expanded(
                            child: Column(
                              children: [
                                Card(
                                  color:Constants.secondaryColor,
                                  child: Padding(
                                    padding: const EdgeInsets.all(8.0),
                                    child: Icon(Icons.help_outline,color: Constants.primaryColor,),
                                  ),
                                ),
                                Text("Help")
                              ],
                            ),
                          ),
                        ],
                      )
                    ],
                  ),
                )
              ],
            ),
          ),
        ),
      ),


        ],
      ),
    );
  }
}
