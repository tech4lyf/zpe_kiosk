import 'package:flutter/material.dart';
import 'package:intl/intl.dart';
import 'package:zpe_retailer/constants/appConstants.dart';
import 'package:zpe_retailer/helpers/apiHandler.dart';
import 'package:zpe_retailer/models/retailer.dart';
import 'package:zpe_retailer/widgets/backButton.dart';

class TransactionPage extends StatefulWidget {
  final Retailer retailer;

  TransactionPage({required this.retailer});

  @override
  _TransactionPageState createState() => _TransactionPageState();
}

class _TransactionPageState extends State<TransactionPage> {
  late Retailer retailer;
  List<dynamic> walStmtList = [];
  List<dynamic> aepsStmtList = [];
  List<dynamic> wdStmtList = [];
  DateTimeRange? _selectedDateRange;

  final GlobalKey<_MainWalletState> _mainKey = GlobalKey();
  final GlobalKey<_AepsWalletState> _aepsKey = GlobalKey();

  String fromDate="";
  String toDate="";
  int _index=0;

  void _refreshData(String fromDate,String toDate) {
    _mainKey.currentState?.refreshData(fromDate,toDate);
    _aepsKey.currentState?.refreshData(fromDate,toDate);
  }

  @override
  void initState() {
    super.initState();
    retailer = widget.retailer;

    DateTime now = DateTime.now();
    DateTime tomorrow = now.add(Duration(days: 1));

    String formattedToday = DateFormat('dd-MM-yyyy').format(now);
    String formattedTomorrow = DateFormat('dd-MM-yyyy').format(tomorrow);

    fromDate=formattedToday;
    toDate=formattedTomorrow;

  }

  Future<void> _showDateRangeDialog(BuildContext context) async {
    final DateTimeRange? picked = await showDateRangePicker(
      context: context,
      firstDate: DateTime(2000),
      lastDate: DateTime(2101),
    );

    if (picked != null && picked != _selectedDateRange) {
      setState(() {
        _selectedDateRange = picked;
        setState(() {
          String formattedDate = DateFormat('dd-MMM-yyyy').format(_selectedDateRange!.start);
          String formattedDate1 = DateFormat('dd-MM-yyyy').format(_selectedDateRange!.end);
          print("SELDATERANGE::$_selectedDateRange");

          fromDate=formattedDate;
          toDate=formattedDate1;
          _refreshData(fromDate,toDate);

        });

      });
    }
  }

  void refreshData(){
    setState(() {

    });
  }
  @override
  Widget build(BuildContext context) {
    return DefaultTabController(
      length: 2,
      child: Builder(
        builder: (context) {
          final TabController tabController = DefaultTabController.of(context);
          tabController.addListener(() {
            print("Current tab index: ${tabController.index}");
            _index=tabController.index;
          });
          return Scaffold(
            appBar: AppBar(
              titleSpacing: 0,
              automaticallyImplyLeading: false,
              backgroundColor: Constants.primaryColor,
              title: BackBtn(title: "Transactions"),
              bottom: TabBar(
                indicatorColor: Constants.secondaryColor,
                unselectedLabelColor: Colors.white,
                labelColor: Colors.orange,
                tabs: [
                  Tab(text: 'Main Wallet'),
                  Tab(text: 'AEPS Wallet'),
                  // Tab(text: 'Withdraw'),
                ],
              ),
              actions: [
                IconButton(
                  onPressed: () {
                    _showDateRangeDialog(context);
                  },
                  icon: Icon(Icons.date_range, color: Colors.white),
                ),
              ],
            ),
            body: TabBarView(
              children: [
                MainWallet(retailer: retailer,fromDate: fromDate,toDate: toDate,key: _mainKey,),
                AepsWallet(retailer: retailer,fromDate: fromDate,toDate: toDate,key:_aepsKey),
                // ListView.builder(
                //   itemCount: 20,
                //   itemBuilder: (context, index) {
                //     return ListTile(
                //       title: Text('Item ${index + 1}'),
                //     );
                //   },
                // ),
              ],
            ),
          );
        }
      ),
    );
  }
}

class MainWallet extends StatefulWidget {

  final String fromDate;
  final String toDate;
  final Retailer retailer;

  const MainWallet({super.key, required this.retailer, required this.fromDate, required this.toDate});

  @override
  State<MainWallet> createState() => _MainWalletState();
}

class _MainWalletState extends State<MainWallet> {
  List walStmtList=[];

  ApiHandler apiHandler=ApiHandler();

  Future<void> getMainData() async {
    DateTime now = DateTime.now();
    DateTime tomorrow = now.add(Duration(days: 1));

    String formattedToday = DateFormat('dd-MM-yyyy').format(now);
    String formattedTomorrow = DateFormat('dd-MM-yyyy').format(tomorrow);

    // var mainData=await apiHandler.getMainWalletStatement(sessionToken: widget.retailer.sessionToken, dateFrom: "01-01-2024", dateTo: "30-04-2024", transId: "");
    var mainData=await apiHandler.getMainWalletStatement(sessionToken: widget.retailer.sessionToken, dateFrom: widget.fromDate, dateTo: widget.toDate, transId: "");
    print("AEPSDATA::$mainData");
    print("AEPSDATA::${mainData['statement_list']}");
    setState(() {
      if(mainData['status']==true) {
        walStmtList = mainData['statement_list'];
        print("STMT::${walStmtList[0]['credit']}");
      }
    });

  }

 @override
  void initState() {
    // TODO: implement initState
    super.initState();
    getMainData();
  }


  @override
  Widget build(BuildContext context) {
    return walStmtList.isEmpty?
    Center(
      child: Column(
        mainAxisAlignment: MainAxisAlignment.center,
        crossAxisAlignment: CrossAxisAlignment.center,
        children: [
          Icon(Icons.receipt_long,
            size: 100,
            color: Constants.secondaryColor,),
          Text(
            "No Transactions found",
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
      itemCount: walStmtList.length,
      itemBuilder: (context, index) {
        return ListTile(
          title: Text('${walStmtList[index]['credit']<=0?
          walStmtList[index]['debit']
          :walStmtList[index]['credit']}',
              style: TextStyle(

                  fontWeight: FontWeight.bold
              )
          ),
          subtitle: Text("${walStmtList[index]['date']}",
            style: TextStyle(
                fontSize: 12
            ),),
          // trailing: Text("+₹ 1",
          //   style: TextStyle(
          //       fontSize: 16
          //   ),),

          trailing: Icon(
              walStmtList[index]['credit']<0?
              Icons.north_east
                  :Icons.south_west
          ),
        );
      },
    );
  }

  Future<void> refreshData(String fromDate,String toDate) async {
    print("REFRESHING");
    var mainData=await apiHandler.getMainWalletStatement(sessionToken: widget.retailer.sessionToken, dateFrom: fromDate, dateTo: toDate, transId: "");
    print("AEPSDATA::$mainData");
    print("AEPSDATA::${mainData['statement_list']}");
    setState(() {
      if(mainData['status']==true) {
        walStmtList = mainData['statement_list'];
        print("STMT::${walStmtList[0]['credit']}");
      }
    });

  }
}


class AepsWallet extends StatefulWidget {
  final String fromDate;
  final String toDate;
  final Retailer retailer;

  const AepsWallet({super.key, required this.retailer, required this.fromDate, required this.toDate});

  @override
  State<AepsWallet> createState() => _AepsWalletState();
}

class _AepsWalletState extends State<AepsWallet> {
  List aepsStmtList=[];
  ApiHandler apiHandler=ApiHandler();


  Future<void> getAepsData() async {
    DateTime now = DateTime.now();
    DateTime tomorrow = now.add(Duration(days: 1));

    String formattedToday = DateFormat('dd-MM-yyyy').format(now);
    String formattedTomorrow = DateFormat('dd-MM-yyyy').format(tomorrow);

    // var aepsData=await apiHandler.getAepsWalletStatement(sessionToken: widget.retailer.sessionToken, dateFrom: "01-01-2024", dateTo: "30-04-2024", transId: "");
    var aepsData=await apiHandler.getAepsWalletStatement(sessionToken: widget.retailer.sessionToken, dateFrom: widget.fromDate, dateTo: widget.toDate, transId: "");
    print("AEPSDATA::$aepsData");
    print("AEPSDATA::${aepsData['statement_list']}");
    setState(() {
      if(aepsData['status']==true) {
        aepsStmtList = aepsData['statement_list'];
        print("STMT::${aepsStmtList[0]['credit']}");

      }
    });

  }
  @override
  void initState() {
    // TODO: implement initState
    super.initState();
    getAepsData();

  }

  @override
  Widget build(BuildContext context) {
    return aepsStmtList.isEmpty?
    Center(
      child: Column(
        mainAxisAlignment: MainAxisAlignment.center,
        crossAxisAlignment: CrossAxisAlignment.center,
        children: [
          Icon(Icons.receipt_long,
            size: 100,
            color: Constants.secondaryColor,),
          Text(
            "No Transactions found",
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
      itemCount: aepsStmtList.length,
      itemBuilder: (context, index) {
        return ListTile(
          title: Text('${aepsStmtList[index]['credit']<=0?
          aepsStmtList[index]['debit']:
          aepsStmtList[index]['credit']}',
              style: TextStyle(

                  fontWeight: FontWeight.bold
              )
          ),
          subtitle: Text("${aepsStmtList[index]['date']}",
            style: TextStyle(
                fontSize: 12
            ),),
          // trailing: Text("+₹ 1",
          //   style: TextStyle(
          //       fontSize: 16
          //   ),),

          trailing: Icon(
              aepsStmtList[index]['credit']<0?
              Icons.north_east
                  :Icons.south_west
          ),
        );
      },
    );
  }

  Future<void> refreshData(String fromDate,String toDate) async {
    print("REFRESHING");
    var mainData=await apiHandler.getAepsWalletStatement(sessionToken: widget.retailer.sessionToken, dateFrom: fromDate, dateTo: toDate, transId: "");
    print("AEPSDATA::$mainData");
    print("AEPSDATA::${mainData['statement_list']}");
    setState(() {
      if(mainData['status']==true) {
        aepsStmtList = mainData['statement_list'];
        print("STMT::${aepsStmtList[0]['credit']}");
      }
    });
  }
}

