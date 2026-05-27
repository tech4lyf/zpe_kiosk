import 'dart:convert';

// Define a class to model the transaction data
class StatementList {
  final String transLogo;
  final String date;
  final String transType;
  final String transId;
  final double balOpen;
  final double credit;
  final double debit;
  final double balClose;
  final String remark;

  StatementList({
    required this.transLogo,
    required this.date,
    required this.transType,
    required this.transId,
    required this.balOpen,
    required this.credit,
    required this.debit,
    required this.balClose,
    required this.remark,
  });

  // Factory constructor to create an instance from a JSON map
  factory StatementList.fromJson(Map<String, dynamic> json) {
    return StatementList(
      transLogo: json['trans_logo'],
      date: json['date'],
      transType: json['trans_type'],
      transId: json['trans_id'],
      balOpen: json['bal_open'].toDouble(),
      credit: json['credit'].toDouble(),
      debit: json['debit'].toDouble(),
      balClose: json['bal_close'].toDouble(),
      remark: json['remark'],
    );
  }

  // Method to convert an instance to JSON format
  Map<String, dynamic> toJson() {
    return {
      'trans_logo': transLogo,
      'date': date,
      'trans_type': transType,
      'trans_id': transId,
      'bal_open': balOpen,
      'credit': credit,
      'debit': debit,
      'bal_close': balClose,
      'remark': remark,
    };
  }
}

// Example usage:
void main() {
  // Sample JSON data
  String jsonString = '''
  {
    "trans_logo": "https://atmzpe.com/Content/front/assets/images/logo.png",
    "date": "04-02-2024 08:26 PM",
    "trans_type": "AEPS TO MAIN",
    "trans_id": "RTL241324617785",
    "bal_open": 6600.0000,
    "credit": 0.0000,
    "debit": 6000.0000,
    "bal_close": 600.0000,
    "remark": "Debit Rs.6000.00 from AEPS Wallet and Transfer Rs.5999.00 into Main Wallet"
  }
  ''';

  // Decode the JSON string into a Map
  Map<String, dynamic> jsonMap = json.decode(jsonString);

  // Create an instance of TransactionModel
  StatementList transaction = StatementList.fromJson(jsonMap);

  // Print the values
  print('Transaction Logo: ${transaction.transLogo}');
  print('Date: ${transaction.date}');
  print('Transaction Type: ${transaction.transType}');
  print('Transaction ID: ${transaction.transId}');
  print('Opening Balance: ${transaction.balOpen}');
  print('Credit: ${transaction.credit}');
  print('Debit: ${transaction.debit}');
  print('Closing Balance: ${transaction.balClose}');
  print('Remark: ${transaction.remark}');
}
