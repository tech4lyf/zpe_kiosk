import 'package:http/http.dart' as http;
import 'package:intl/intl.dart';



Future<void> sendTxnSMS(String phone,String amt,String txnId) async {
  DateTime now = DateTime.now();

  // Format the date and time as per the required format
  String formattedDate = DateFormat('MM/dd/yyyy-hh:00a').format(now);
  var request = http.Request('GET', Uri.parse(
      'http://panel.smsmessenger.in/api/mt/SendSMS?user=zpeatm&password=zpeatm&senderid=IZETPE&channel=Trans&DCS=0&flashsms=0&number=91$phone&text=Dear Customer, Thanks for using ZPEATM. Your transaction of Rs.$amt is done at ZPEATM on $formattedDate and your Transaction ID is $txnId - IZETPA&route=6##&peid=1701170322503844053##&DLTTemplateId=1707170650832992290.'));


  http.StreamedResponse response = await request.send();

  if (response.statusCode == 200) {
    print(await response.stream.bytesToString());
  }
  else {
  print(response.reasonPhrase);
  }
}

Future<void> sendBeSMS(String phone,String amt,String cardNo) async {
  DateTime now = DateTime.now();

  // Format the date and time as per the required format
  String formattedDate = DateFormat('MM/dd/yyyy-hh:00a').format(now);
  var request = http.Request('GET', Uri.parse(
      'http://panel.smsmessenger.in/api/mt/SendSMS?user=zpeatm&password=zpeatm&senderid=IZETPE&channel=Trans&DCS=0&flashsms=0&number=91$phone&text=Your%20Bank%20Account%20Balance%20Statement%20From%20A/c%20$cardNo%20to%20ZPe%20ATM%20A/c%20Balance%20INR.$amt%20Mob%20No.7845427878%20Never%20share%20OTP%20Not%20you?Call%209843898458%20-%20Izet&route=6##&peid=1701170322503844053##&DLTTemplateId=1707170901537221807.'));

  print("Your%20Bank%20Account%20Balance%20Statement%20From%20A/c%20$cardNo%20to%20ZPe%20ATM%20A/c%20Balance%20INR.$amt%20Mob%20No.7845427878%20Never%20share%20OTP%20Not%20you?Call%209843898458%20-%20Izet");


  http.StreamedResponse response = await request.send();

  if (response.statusCode == 200) {
    print(await response.stream.bytesToString());
  }
  else {
    print(response.reasonPhrase);
  }
}
