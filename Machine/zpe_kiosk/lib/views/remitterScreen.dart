import 'package:flutter/material.dart';
import 'package:zpe_kiosk/constants/constants.dart';
import 'package:zpe_kiosk/helpers/apihandler.dart';
import 'package:zpe_kiosk/helpers/toast.dart';
import 'package:zpe_kiosk/views/addBenPage.dart';
import 'package:zpe_kiosk/views/benPage.dart';


class RemitterScreen extends StatefulWidget {
  final String sesToken;
  const RemitterScreen({super.key, required this.sesToken});

  @override
  State<RemitterScreen> createState() => _RemitterScreenState();
}

class _RemitterScreenState extends State<RemitterScreen> {

  List<dynamic> benList=[];

  @override
  void initState() {
    // TODO: implement initState
    super.initState();
    checkRem();

  }

  Future<void> checkRem() async {
    ApiHandler apiHandler=ApiHandler();
    Map<String,dynamic> resp=await apiHandler.remCheck(sessionToken: widget.sesToken);
    // Map<String,dynamic> resp=await apiHandler.remCheck(sessionToken: "RQ639580845");
    if(resp['status']==true){
      setState(() {
        benList=resp['bene_list'];
        print(benList);

      });


    }
    else{
      toast("Remitter not found!");
      Navigator.pop(context);
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        backgroundColor: AppColors.orange,
        title: Text("Beneficiary List"),
        actions: [
          IconButton(
            icon: Icon(Icons.search),
            onPressed: () {
              showSearch(
                context: context,
                delegate: BeneficiarySearchDelegate(benList),
              );
            },
          ),
        ],
      ),
      body: ListView.builder(
          itemCount: benList.length,
          itemBuilder: (context,index){
          return ListTile(
            onTap: (){
              Navigator.push(context, MaterialPageRoute(builder: (context)=>BenPage(sesToken: widget.sesToken,benData: benList[index],)));
            },
            title: Text("${benList[index]['bene_name']}"),
            subtitle: Text("${benList[index]['bene_account_no']} - ${benList[index]['bene_bank_name']}"),
            leading: CircleAvatar(
              child: Text("${benList[index]['bene_name'][0]}"),
            ),
            trailing: Icon(Icons.arrow_right),
          );
      }),
      floatingActionButton: FloatingActionButton.extended(onPressed: (){
        // Navigator.push(context, MaterialPageRoute(builder: (context)=>AddBenPage(sesToken: "RQ639580845")));
        _navigateToAddPage();
      }, label: Row(
        children: [
          Icon(Icons.person_add_alt_1),
          SizedBox(width: 5,),
          Text("Add benefeciary"),
        ],
      ),),
    );
  }

  void _navigateToAddPage() async {
    final result = await Navigator.push(
      context,
      // MaterialPageRoute(builder: (context) => AddBenPage(sesToken: "RQ639580845")),
      MaterialPageRoute(builder: (context) => AddBenPage(sesToken: widget.sesToken)),
    );

    // If the result is 'success', refresh the list
    if (result == 'success') {
      checkRem();
    }
  }
}




class BeneficiarySearchDelegate extends SearchDelegate {
  final List<dynamic> benList;

  BeneficiarySearchDelegate(this.benList);

  @override
  List<Widget>? buildActions(BuildContext context) {
    // Clear the search field
    return [
      IconButton(
        icon: Icon(Icons.clear),
        onPressed: () {
          query = '';
        },
      ),
    ];
  }

  @override
  Widget? buildLeading(BuildContext context) {
    // Back button to close the search
    return IconButton(
      icon: Icon(Icons.arrow_back),
      onPressed: () {
        close(context, null);
      },
    );
  }

  @override
  Widget buildResults(BuildContext context) {
    // Filtering the list based on the search query
    final List<dynamic> filteredList = benList.where((bene) {
      return bene['bene_name'].toLowerCase().contains(query.toLowerCase()) ||
          bene['bene_mobile'].contains(query) ||
          bene['bene_account_no'].contains(query);
    }).toList();

    // If no result found
    if (filteredList.isEmpty) {
      return Center(child: Text("No Results Found"));
    }

    // Displaying the filtered results in a ListView
    return ListView.builder(
      itemCount: filteredList.length,
      itemBuilder: (context, index) {
        var bene = filteredList[index];
        return ListTile(
          title: Text(bene['bene_name']),
          subtitle: Text(bene['bene_bank_name']),
        );
      },
    );
  }

  @override
  Widget buildSuggestions(BuildContext context) {
    // Show the filtered suggestions as the user types
    final List<dynamic> suggestions = benList.where((bene) {
      return bene['bene_name'].toLowerCase().contains(query.toLowerCase()) ||
          bene['bene_mobile'].contains(query) ||
          bene['bene_account_no'].contains(query);
    }).toList();

    return ListView.builder(
      itemCount: suggestions.length,
      itemBuilder: (context, index) {
        var bene = suggestions[index];
        return ListTile(
          title: Text(bene['bene_name']),
          subtitle: Text(bene['bene_bank_name']),
          onTap: () {
            query = bene['bene_name'];
            showResults(context);
          },
        );
      },
    );
  }
}

