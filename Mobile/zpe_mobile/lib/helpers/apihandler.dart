import 'dart:convert';
import 'package:http/http.dart' as http;

class ApiHandler {
  static const String baseUrl = 'https://dayatms.com/webapi/ictuser/';
  static const String qrbaseUrl = 'https://dayatms.com/webapi/ictupi/';
  static const String _baseUrl = 'https://atmzpe.com/users_atm/outlet/';
  static const String _baseUrl1 = 'https://atmzpe.com/users_atm/';

  String ip="0.0.0.0";
  String mac="00:00:00:00";
  String lat="0.0";
  String lng="0.0";

  Map<String, String> headers ={
  'Content-Type': 'application/json; charset=UTF-8',
  'ATM-RetailerID':'ZRT3324867',
  'ATM-EncryptID':'ad8c987zeptb47b6a13eatmu43a1chn4',
  'ATM-Encrypt-Passcode':'wzr1223pq6y11u452iw400a798pua909a34547aqw97281wwin'
  };


  Future<Map<String, dynamic>> getUser(String mobile, String ipAddress) async {
    final String apiUrl = baseUrl + 'getuser';

    Map<String, dynamic> requestData = {
      "mobile": mobile,
      "ipaddress": ipAddress,
    };

    try {
      var response = await http.post(
        Uri.parse(apiUrl),
        headers: <String, String>{
          'Content-Type': 'application/json; charset=UTF-8',
        },
        body: jsonEncode(requestData),
      );

      if (response.statusCode == 200) {
        // Successfully got the data
        Map<String, dynamic> data = json.decode(response.body);
        return data;
      } else {
        // Request failed
        print('Request failed with status: ${response.statusCode}.');
        return {}; // Return empty map or handle error as needed
      }
    } catch (e) {
      // Exception occurred during API call
      print('Exception: $e');
      return {}; // Return empty map or handle error as needed
    }
  }

  Future<Map<String, dynamic>> checkUser(String mobile, String ipAddress) async {
    final String apiUrl = _baseUrl + 'login/user_check/login_initiate';

    Map<String, dynamic> requestData = {
      "user_mobile": mobile,
      "ip_address": ip,
      "mac_address":mac,
      "latitude":lat,
      "longitude":lng
    };

    try {
      var response = await http.post(
        Uri.parse(apiUrl),
        headers: <String, String>{
          'Content-Type': 'application/json; charset=UTF-8',
          'ATM-RetailerID':'ZRT3324867',
          'ATM-EncryptID':'ad8c987zeptb47b6a13eatmu43a1chn4',
          'ATM-Encrypt-Passcode':'wzr1223pq6y11u452iw400a798pua909a34547aqw97281wwin'
        },
        body: jsonEncode(requestData),
      );

      if (response.statusCode == 200) {
        // Successfully got the data
        Map<String, dynamic> data = json.decode(response.body);
        return data;
      } else {
        // Request failed
        print('Request failed with status: ${response.statusCode}.');
        return {}; // Return empty map or handle error as needed
      }
    } catch (e) {
      // Exception occurred during API call
      print('Exception: $e');
      return {}; // Return empty map or handle error as needed
    }
  }

  Future<Map<String, dynamic>> loginUser(String mobile,String mpin, String ipAddress) async {
    final String apiUrl = _baseUrl + 'login/user_check/login_validate';

    Map<String, dynamic> requestData = {
      "user_mobile": mobile,
      "user_mpin": mpin,
      "ip_address": ip,
      "mac_address":mac,
      "latitude":lat,
      "longitude":lng
    };

    try {
      var response = await http.post(
        Uri.parse(apiUrl),
        headers: headers,
        body: jsonEncode(requestData),
      );

      if (response.statusCode == 200) {
        // Successfully got the data
        Map<String, dynamic> data = json.decode(response.body);
        return data;
      } else {
        // Request failed
        print('Request failed with status: ${response.statusCode}.');
        return {}; // Return empty map or handle error as needed
      }
    } catch (e) {
      // Exception occurred during API call
      print('Exception: $e');
      return {}; // Return empty map or handle error as needed
    }
  }
  Future<Map<String, dynamic>> registerUserInit(String mobile,String mpin, String ipAddress) async {
    final String apiUrl = _baseUrl + 'login/user_check/register_initiate';

    Map<String, dynamic> requestData = {
      "user_mobile": mobile,
      "user_pincode":"638006",
      "user_mpin": mpin,
      "ip_address": ip,
      "mac_address":mac,
      "latitude":lat,
      "longitude":lng
    };

    try {
      var response = await http.post(
        Uri.parse(apiUrl),
        headers: headers,
        body: jsonEncode(requestData),
      );

      if (response.statusCode == 200) {
        // Successfully got the data
        Map<String, dynamic> data = json.decode(response.body);
        return data;
      } else {
        // Request failed
        print('Request failed with status: ${response.statusCode}.');
        return {}; // Return empty map or handle error as needed
      }
    } catch (e) {
      // Exception occurred during API call
      print('Exception: $e');
      return {}; // Return empty map or handle error as needed
    }
  }
  Future<Map<String, dynamic>> registerUserValidate(String mobile,String mpin, String rId, String ipAddress) async {
    final String apiUrl = _baseUrl + 'login/user_check/register_validate';

    Map<String, dynamic> requestData = {
      "user_mobile": mobile,
      "user_pincode":"638006",
      "user_mpin": mpin,
      "ip_address": ip,
      "mac_address":mac,
      "latitude":lat,
      "longitude":lng,
      "otpcheck":"122333",
      "requestid":rId,

    };

    try {
      var response = await http.post(
        Uri.parse(apiUrl),
        headers: headers,
        body: jsonEncode(requestData),
      );

      if (response.statusCode == 200) {
        // Successfully got the data
        Map<String, dynamic> data = json.decode(response.body);
        return data;
      } else {
        // Request failed
        print('Request failed with status: ${response.statusCode}.');
        return {}; // Return empty map or handle error as needed
      }
    } catch (e) {
      // Exception occurred during API call
      print('Exception: $e');
      return {}; // Return empty map or handle error as needed
    }
  }

  Future<Map<String, dynamic>> getBalance(String sessionToken) async {
    final String apiUrl = _baseUrl1 + 'user/user_wallet/balance';

    Map<String, dynamic> requestData = {
      "session_token": sessionToken,
    };

    try {
      var response = await http.post(
        Uri.parse(apiUrl),
        headers: headers,
        body: jsonEncode(requestData),
      );

      if (response.statusCode == 200) {
        // Successfully got the data
        Map<String, dynamic> data = json.decode(response.body);
        return data;
      } else {
        // Request failed
        print('Request failed with status: ${response.statusCode}.');
        return {}; // Return empty map or handle error as needed
      }
    } catch (e) {
      // Exception occurred during API call
      print('Exception: $e');
      return {}; // Return empty map or handle error as needed
    }
  }

  Future<Map<String, dynamic>> depositAmountInit(String sessionToken,String amt) async {
    final String apiUrl = _baseUrl1 + 'user/user_wallet/amount_deposit_initiate';

    Map<String, dynamic> requestData = {
      "session_token": sessionToken,
      "deposit_amount":amt
    };

    try {
      var response = await http.post(
        Uri.parse(apiUrl),
        headers: headers,
        body: jsonEncode(requestData),
      );

      if (response.statusCode == 200) {
        // Successfully got the data
        Map<String, dynamic> data = json.decode(response.body);
        return data;
      } else {
        // Request failed
        print('Request failed with status: ${response.statusCode}.');
        return {}; // Return empty map or handle error as needed
      }
    } catch (e) {
      // Exception occurred during API call
      print('Exception: $e');
      return {}; // Return empty map or handle error as needed
    }
  }
  Future<Map<String, dynamic>> depositAmountValidate(String sessionToken,String amt,String otp,String rId) async {
    final String apiUrl = _baseUrl1 + 'user/user_wallet/amount_deposit_validate';

    Map<String, dynamic> requestData = {
      "session_token": sessionToken,
      "deposit_amount":amt,
      "otpcheck":otp,
      "requestid":rId,
    };

    try {
      var response = await http.post(
        Uri.parse(apiUrl),
        headers: headers,
        body: jsonEncode(requestData),
      );

      if (response.statusCode == 200) {
        // Successfully got the data
        Map<String, dynamic> data = json.decode(response.body);
        return data;
      } else {
        // Request failed
        print('Request failed with status: ${response.statusCode}.');
        return {}; // Return empty map or handle error as needed
      }
    } catch (e) {
      // Exception occurred during API call
      print('Exception: $e');
      return {}; // Return empty map or handle error as needed
    }
  }

  Future<Map<String, dynamic>> withdrawAmountInit(String sessionToken,String amt) async {
    final String apiUrl = _baseUrl1 + 'user/user_wallet/amount_withdraw_initiate';

    Map<String, dynamic> requestData = {
      "session_token": sessionToken,
      "withdraw_amount":amt
    };
    print(apiUrl);
    print(requestData);

    try {
      var response = await http.post(
        Uri.parse(apiUrl),
        headers: headers,
        body: jsonEncode(requestData),
      );

      if (response.statusCode == 200) {
        // Successfully got the data
        Map<String, dynamic> data = json.decode(response.body);
        return data;
      } else {
        // Request failed
        print('Request failed with status: ${response.statusCode}.');
        return {}; // Return empty map or handle error as needed
      }
    } catch (e) {
      // Exception occurred during API call
      print('Exception: $e');
      return {}; // Return empty map or handle error as needed
    }
  }
  Future<Map<String, dynamic>> withdrawAmountValidate(String sessionToken,String amt,String otp,String rId) async {
    final String apiUrl = _baseUrl1 + 'user/user_wallet/amount_withdraw_validate';

    Map<String, dynamic> requestData = {
      "session_token": sessionToken,
      "withdraw_amount":amt,
      "otpcheck":otp,
      "requestid":rId,
    };

    print(requestData);
    try {
      var response = await http.post(
        Uri.parse(apiUrl),
        headers: headers,
        body: jsonEncode(requestData),
      );

      if (response.statusCode == 200) {
        // Successfully got the data
        Map<String, dynamic> data = json.decode(response.body);
        return data;
      } else {
        // Request failed
        print('Request failed with status: ${response.statusCode}.');
        return {}; // Return empty map or handle error as needed
      }
    } catch (e) {
      // Exception occurred during API call
      print('Exception: $e');
      return {}; // Return empty map or handle error as needed
    }
  }


  Future<Map<String, dynamic>> verifyUser(String mobile, String ipAddress, String otp) async {
    final String apiUrl = baseUrl + 'verifyuser';

    Map<String, dynamic> requestData = {
      "mobile": mobile,
      "ipaddress": ipAddress,
      "otp": otp,
    };

    try {
      var response = await http.post(
        Uri.parse(apiUrl),
        headers: <String, String>{
          'Content-Type': 'application/json; charset=UTF-8',
        },
        body: jsonEncode(requestData),
      );

      if (response.statusCode == 200) {
        // Successfully verified the user
        Map<String, dynamic> data = json.decode(response.body);
        return data;
      } else {
        // Verification failed
        print('Verification failed with status: ${response.statusCode}.');
        return {}; // Return empty map or handle error as needed
      }
    } catch (e) {
      // Exception occurred during API call
      print('Exception: $e');
      return {}; // Return empty map or handle error as needed
    }
  }

  Future<Map<String, dynamic>> makeQrTransaction(double amount, String userId) async {
    final String apiUrl = qrbaseUrl + 'atmtransaction';

    Map<String, dynamic> requestData = {
      "amount": amount,
      "userid": userId,
    };

    print("DATA:${requestData}");

    try {
      var response = await http.post(
        Uri.parse(apiUrl),
        headers: <String, String>{
          'Content-Type': 'application/json; charset=UTF-8',
        },
        body: jsonEncode(requestData),
      );

      if (response.statusCode == 200) {
        // Successfully made the QR transaction
        Map<String, dynamic> data = json.decode(response.body);
        return data;
      } else {
        // Transaction failed
        print('Transaction failed with status: ${response.statusCode}.');
        return {}; // Return empty map or handle error as needed
      }
    } catch (e) {
      // Exception occurred during API call
      print('Exception: $e');
      return {}; // Return empty map or handle error as needed
    }
  }

  Future<Map<String, dynamic>> checkTransaction(String refId) async {
    final String apiUrl = qrbaseUrl + 'atmtxnstatus';

    Map<String, dynamic> requestData = {
      "refId": refId,
    };

    try {
      var response = await http.post(
        Uri.parse(apiUrl),
        headers: <String, String>{
          'Content-Type': 'application/json; charset=UTF-8',
        },
        body: jsonEncode(requestData),
      );

      if (response.statusCode == 200) {
        // Successfully fetched the transaction status
        Map<String, dynamic> data = json.decode(response.body);
        return data;
      } else {
        // Transaction status check failed
        print('Transaction status check failed with status: ${response.statusCode}.');
        return {}; // Return empty map or handle error as needed
      }
    } catch (e) {
      // Exception occurred during API call
      print('Exception while checking transaction status: $e');
      return {}; // Return empty map or handle error as needed
    }
  }

  Future<Map<String, dynamic>> getUserBalance(String mobile, String ipAddress) async {
    final String apiUrl = baseUrl + 'getbalance';
    print(apiUrl);

    Map<String, dynamic> requestData = {
      "mobile": mobile,
      "ipaddress": ipAddress,
    };

    try {
      var response = await http.post(
        Uri.parse(apiUrl),
        headers: <String, String>{
          'Content-Type': 'application/json; charset=UTF-8',
        },
        body: jsonEncode(requestData),
      );

      if (response.statusCode == 200) {
        // Successfully fetched the user balance
        Map<String, dynamic> data = json.decode(response.body);
        print("RESP::${response.body}");
        // return data['response'] as Map<String, dynamic>;
        return data;
      } else {
        // User balance request failed
        print('User balance request failed with status: ${response.statusCode}.');
        return {}; // Return empty map or handle error as needed
      }
    } catch (e) {
      // Exception occurred during API call
      print('Exception while fetching user balance: $e');
      return {}; // Return empty map or handle error as needed
    }
  }

  Future<Map<String, dynamic>> amountDepositRequest({
    required String mobile,
    required String ipAddress,
    required String amount,
    required int debit,
    required String remark,
    required String userId,
  }) async {
    final String apiUrl = baseUrl + 'amountdeposit';

    Map<String, dynamic> requestData = {
      "mobile": mobile,
      "ipaddress": ipAddress,
      "amount": amount,
      "debit": debit,
      "remark": remark,
      "userid": userId,
    };

    try {
      var response = await http.post(
        Uri.parse(apiUrl),
        headers: <String, String>{
          'Content-Type': 'application/json; charset=UTF-8',
        },
        body: jsonEncode(requestData),
      );

      if (response.statusCode == 200) {
        // Successfully deposited amount
        Map<String, dynamic> data = json.decode(response.body);
        return data;
      } else {
        // Amount deposit request failed
        print('Amount deposit request failed with status: ${response.statusCode}.');
        return {}; // Return empty map or handle error as needed
      }
    } catch (e) {
      // Exception occurred during API call
      print('Exception while depositing amount: $e');
      return {}; // Return empty map or handle error as needed
    }
  }

  Future<Map<String, dynamic>> amountWithdrawVerifyRequest({
    required String mobile,
    required String ipAddress,
    required String debit,
    required int otp,
    required String transId,
    required String remark,
    required String userId,
  }) async {
    final String apiUrl = baseUrl + 'amountwithdrawverify';

    Map<String, dynamic> requestData = {
      "mobile": mobile,
      "ipaddress": ipAddress,
      "debit": debit,
      "otp": otp,
      "transid": transId,
      "remark": remark,
      "userid": userId,
    };

    try {
      var response = await http.post(
        Uri.parse(apiUrl),
        headers: <String, String>{
          'Content-Type': 'application/json; charset=UTF-8',
        },
        body: jsonEncode(requestData),
      );

      if (response.statusCode == 200) {
        // Successfully verified amount withdrawal
        Map<String, dynamic> data = json.decode(response.body);
        return data;
      } else {
        // Amount withdrawal verification failed
        print('Amount withdrawal verification failed with status: ${response.statusCode}.');
        return {}; // Return empty map or handle error as needed
      }
    } catch (e) {
      // Exception occurred during API call
      print('Exception while verifying amount withdrawal: $e');
      return {}; // Return empty map or handle error as needed
    }
  }

  Future<Map<String, dynamic>> amountCrDrRequest({
    required String mobile,
    required String ipAddress,
    required String credit,
    required String debit,
    required String remark,
    required String userId,
  }) async {
    final String apiUrl = baseUrl + 'amountcrdr';

    Map<String, dynamic> requestData = {
      "mobile": mobile,
      "ipaddress": ipAddress,
      "credit": credit,
      "debit": debit,
      "remark": remark,
      "userid": userId,
    };

    print(requestData);

    try {
      var response = await http.post(
        Uri.parse(apiUrl),
        headers: <String, String>{
          'Content-Type': 'application/json; charset=UTF-8',
        },
        body: jsonEncode(requestData),
      );

      if (response.statusCode == 200) {
        // Successfully performed amount credit/debit
        Map<String, dynamic> data = json.decode(response.body);
        return data;
      } else {
        // Amount credit/debit request failed
        print('Amount credit/debit request failed with status: ${response.statusCode}.');
        return {}; // Return empty map or handle error as needed
      }
    } catch (e) {
      // Exception occurred during API call
      print('Exception while performing amount credit/debit: $e');
      return {}; // Return empty map or handle error as needed
    }
  }
}
