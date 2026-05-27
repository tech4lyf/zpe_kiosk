import 'package:flutter/material.dart';
import 'package:intl/intl.dart';
import 'package:zpe_kiosk/helpers/apihandler.dart';

class TxnHistory extends StatefulWidget {
  final int type;
  final String ses_token;
  const TxnHistory({super.key, required this.type, required this.ses_token});

  @override
  State<TxnHistory> createState() => _TxnHistoryState();
}

class _TxnHistoryState extends State<TxnHistory> {

  String fromDate="";
  String toDate="";
  List aepsStmtList=[];

  ApiHandler apiHandler=ApiHandler();

  @override
  void initState() {

    // TODO: implement initState
    super.initState();

    DateTime now = DateTime.now();
    DateTime tomorrow = now.add(Duration(days: 1));
    String formattedToday = DateFormat('dd-MM-yyyy').format(now);
    String formattedTomorrow = DateFormat('dd-MM-yyyy').format(tomorrow);
    fromDate=formattedToday;
    toDate=formattedTomorrow;

    fetchTxn(widget.type,fromDate,toDate);


  }

  DateTimeRange? selectedDateRange;

  Future<void> _selectDateRange(BuildContext context) async {
    final DateTimeRange? picked = await showDateRangePicker(
      context: context,
      firstDate: DateTime(2000),
      lastDate: DateTime(2101),
      initialDateRange: selectedDateRange,
    );
    if (picked != null && picked != selectedDateRange)

        selectedDateRange = picked;
        print("selectedDateRange$selectedDateRange");
        String fd=DateFormat('dd-MM-yyyy').format(selectedDateRange!.start);
        String td=DateFormat('dd-MM-yyyy').format(selectedDateRange!.end);
        fetchTxn(widget.type, fd, td);
      // });
  }
  
  Future<void> fetchTxn(int type,String fromDate,String toDate) async {
    if(type==0){
      //AEPS
      var txnResp=await apiHandler.getAepsWalletStatement(sessionToken: widget.ses_token, dateFrom: fromDate, dateTo: toDate, transId: "");
      print("TXNREQ::${fromDate}::${toDate}");
      setState(() {
        aepsStmtList = txnResp['statement_list'];
      });
      print("TXNDATA::${txnResp}");
    }
    else{
      //MAIN
      var txnResp=await apiHandler.getMainWalletStatement(sessionToken: widget.ses_token, dateFrom: fromDate, dateTo: toDate, transId: "");
      print("TXNDATA::${txnResp}");

      setState(() {
        if(txnResp['status']==true)
        aepsStmtList = txnResp['statement_list'];
      });
    }

  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      floatingActionButton: FloatingActionButton(onPressed: (){
        _selectDateRange(context);

      },child: Icon(Icons.calendar_month),),
      appBar: AppBar(
        actions: [
          IconButton(onPressed: (){
            Navigator.pop(context);
          }, icon: Icon(Icons.close))
        ],
        title: Text('Retailer Wallet'),),

      body: Center(
        child: aepsStmtList.isEmpty?Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            Icon(Icons.receipt_long,size: 100,),
            Text("No transaction found")
          ],
        ):ListView.builder(
        itemCount: aepsStmtList.length,
          itemBuilder: (context, index) {
            return ListTile(
              title: Text('${aepsStmtList[index]['credit']<=0?
              aepsStmtList[index]['debit']:
              aepsStmtList[index]['credit']}',

                  style: TextStyle(
                      color: aepsStmtList[index]['credit']<=0?Colors.red:Colors.green,
                      fontWeight: FontWeight.bold
                  )
              ),
              subtitle:
            Text("${aepsStmtList[index]['remark']}",
              style: TextStyle(
                  fontSize: 12
              ),),

              leading: Icon(
                  aepsStmtList[index]['credit']<=0?
                  Icons.north_east
                      :Icons.south_west,
                  color: aepsStmtList[index]['credit']<=0?Colors.red:Colors.green
              ),
              // trailing: Text("+₹ 1",
              //   style: TextStyle(
              //       fontSize: 16
              //   ),),

              trailing: Text("${aepsStmtList[index]['date']}",
                              style: TextStyle(
                                  fontSize: 12
                              ),),
              //
              // Text("${aepsStmtList[index]['remark']}",
              //   style: TextStyle(
              //       fontSize: 12
              //   ),),

            );
          },
        )
      ),
    );
  }
}
