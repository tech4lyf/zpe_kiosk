import 'dart:convert';
import 'package:http/http.dart' as http;
import 'package:shared_preferences/shared_preferences.dart';

class ApiHandler {

  ApiHandler()
  {
    getRetInfo();
  }
  static const String baseUrl = 'https://dayatms.com/webapi/ictuser/';
  // static const String qrbaseUrl = 'https://dayatms.com/webapi/ictupi/';
  static const String qrbaseUrl = 'https://atmzpe.com/users_atm/financials/user_upi/';
  static const String _baseUrl = 'https://atmzpe.com/users_atm/outlet/';
  static const String _rBaseUrl = 'https://atmzpe.com/agents_mobile/outlet/';
  static const String _rBaseUrl1 = 'https://atmzpe.com/agents_mobile/';
  static const String _baseUrl1 = 'https://atmzpe.com/users_atm/';
  static const String payoutBaseUrl = 'https://atmzpe.com/users_atm/financials/user_payout/';
  static const String aepsBaseUrl = 'https://atmzpe.com/users_atm/financials/user_aeps/';
  static const String matmBaseUrl = 'https://atmzpe.com/users_atm/financials/user_matm/';


  static const String aepswalletStatementEndpoint = 'transactions/agent_wallet/wallet_statement_aeps';
  static const String mainwalletStatementEndpoint = 'transactions/agent_wallet/wallet_statement_main';
  static const String tranferMainwalletEndpoint = 'transfer/agent_wallet/transfer_request_submit';
  static const String remCheckEndpoint = 'financials/agent_payout/remitter_check';
  static const String transferBenEndpoint = 'financials/agent_payout/transaction_cib';
  static const String delBenEndpoint = 'financials/agent_payout/bene_delete';
  static const String fetchBanksEndpoint = 'financials/agent_payout/bank_list';
  static const String benRegEndpoint = 'financials/agent_payout/bene_reg';

  String ip="0.0.0.0";
  String mac="00:00:00:00";
  String lat="0.0";
  String lng="0.0";
  static String retId="";

  Future<void> getRetInfo()
  async {
    SharedPreferences prefs = await SharedPreferences.getInstance();
    retId = prefs.getString('rId') ?? "";
  }

  Map<String, String> headers ={
  'Content-Type': 'application/json; charset=UTF-8',
  'ATM-RetailerID':retId,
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
  Future<Map<String, dynamic>> checkRemitter(String mobile, String sesToken) async {
    final String apiUrl = payoutBaseUrl + 'remitter_check';
    print(apiUrl);

    Map<String, String> headers ={
      'Content-Type': 'application/json; charset=UTF-8',
      'ATM-RetailerID':retId,
      'ATM-EncryptID':'ad8c987zeptb47b6a13eatmu43a1chn4',
      'ATM-Encrypt-Passcode':'wzr1223pq6y11u452iw400a798pua909a34547aqw97281wwin'
    };
    Map<String, dynamic> requestData = {
      "remitter_mobile": mobile,
      "session_token": sesToken,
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
  Future<Map<String, dynamic>> getBanks( String sesToken) async {
    final String apiUrl = payoutBaseUrl + 'bank_list';
    print(apiUrl);

    Map<String, String> headers ={
      'Content-Type': 'application/json; charset=UTF-8',
      'ATM-RetailerID':retId,
      'ATM-EncryptID':'ad8c987zeptb47b6a13eatmu43a1chn4',
      'ATM-Encrypt-Passcode':'wzr1223pq6y11u452iw400a798pua909a34547aqw97281wwin'
    };
    Map<String, dynamic> requestData = {

      "session_token": sesToken,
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

  Future<Map<String, dynamic>> getAepsBanks( String sesToken) async {
    final String apiUrl = aepsBaseUrl + 'bank_list';
    print(apiUrl);

    Map<String, String> headers ={
      'Content-Type': 'application/json; charset=UTF-8',
      'ATM-RetailerID':retId,
      'ATM-EncryptID':'ad8c987zeptb47b6a13eatmu43a1chn4',
      'ATM-Encrypt-Passcode':'wzr1223pq6y11u452iw400a798pua909a34547aqw97281wwin'
    };
    Map<String, dynamic> requestData = {

      "session_token": sesToken,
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
  Future<Map<String, dynamic>> registerRemitter(String mobile, String sesToken,String fName,String lName,String pinCode) async {
    final String apiUrl = payoutBaseUrl + 'remitter_reg';

    Map<String, dynamic> requestData = {
      "remitter_mobile": mobile,
      "session_token": sesToken,
      "remitter_first_name": fName,
      "remitter_last_name": lName,
      "remitter_pincode": pinCode,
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
  Future<Map<String, dynamic>> verifyRemitter(String mobile, String sesToken,String fName,String lName,String pinCode,String rId,String otp) async {
    final String apiUrl = payoutBaseUrl + 'remitter_verify';

    Map<String, dynamic> requestData = {
      "remitter_mobile": mobile,
      "session_token": sesToken,
      "remitter_first_name": fName,
      "remitter_last_name": lName,
      "remitter_pincode": pinCode,
      "request_id": rId,
      "verify_otp": otp,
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
  Future<Map<String, dynamic>> registerBenefeciary(String mobile, String sesToken,String fName,String lName,String benMob,String benBankName,String benBankIfsc,String benAcNo) async {
    final String apiUrl = payoutBaseUrl + 'bene_reg';

    Map<String, dynamic> requestData = {
      "remitter_mobile": mobile,
      "session_token": sesToken,
      "bene_first_name": fName,
      "bene_last_name": lName,
      "bene_mobile": benMob,
      "bene_account_no": benAcNo,
      "bene_bank_name": benBankName,
      "bene_ifsc_code": benBankIfsc,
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
  Future<Map<String, dynamic>> payoutTransaction(String mobile, String sesToken,String benMob,String bName,String benId,String amt) async {
    final String apiUrl = payoutBaseUrl + 'transaction_cib';

    Map<String, dynamic> requestData = {
      "session_token": sesToken,
      "remitter_mobile": mobile,
      "latitude": lat,
      "longitude": lng,
      "ip_address": ip,
      "bene_mobile": mobile,
      "bene_name": bName,
      "bene_id": benId,
      "trans_amount": amt,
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
  Future<Map<String, dynamic>> payoutStatus(String tId, String sesToken) async {
    final String apiUrl = payoutBaseUrl + 'bene_reg';

    Map<String, dynamic> requestData = {
      "session_token": sesToken,
      "trans_id": tId,
      "ip_address": ip,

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
          'ATM-RetailerID':retId,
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

  Future<Map<String, dynamic>> getMatmTid(String sesToken, String amt,String mobile) async {
    final String apiUrl = matmBaseUrl+ 'get_trans_id';

    Map<String, dynamic> requestData = {

      "session_token":sesToken,
      "ip_address":ip,
      "trans_amount":amt,
      "mobile_no":mobile
    };

    try {
      var response = await http.post(
        Uri.parse(apiUrl),
        headers: <String, String>{
          'Content-Type': 'application/json; charset=UTF-8',
          'ATM-RetailerID':retId,
          'ATM-EncryptID':'ad8c987zeptb47b6a13eatmu43a1chn4',
          'ATM-Encrypt-Passcode':'wzr1223pq6y11u452iw400a798pua909a34547aqw97281wwin'
        },
        body: jsonEncode(requestData),
      );

      if (response.statusCode == 200) {
        // Successfully got the data
        Map<String, dynamic> data = json.decode(response.body);
        print("MATMDATA::$data");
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
  Future<Map<String, dynamic>> verifyRetailer(String retailer_id, String retailer_mpin) async {
    final String apiUrl = _baseUrl + 'mpin/user_check/mpin_retailer';

    Map<String, dynamic> requestData = {
      "retailer_id": retailer_id,
      "retailer_mpin": retailer_mpin
    };

    try {
      var response = await http.post(
        Uri.parse(apiUrl),
        headers: <String, String>{
          'Content-Type': 'application/json; charset=UTF-8',
          'ATM-RetailerID':retId,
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
  Future<Map<String, dynamic>> getMATMInfo(String sessionToken) async {
    final String apiUrl = _baseUrl1 + 'financials/user_matm/get_user_detail';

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
  Future<Map<String, dynamic>> walToWalCheck(String sessionToken,String bPhone) async {
    final String apiUrl = _baseUrl1 + 'user/user_wallet/amount_transfer_check';

    Map<String, dynamic> requestData = {
      "session_token": sessionToken,
      "transfer_user_mobile":bPhone,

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
  Future<Map<String, dynamic>> walToWalTransfer(String sessionToken,String bPhone,String pin,String amt) async {
    final String apiUrl = _baseUrl1 + 'user/user_wallet/amount_transfer_validate';

    Map<String, dynamic> requestData = {
      "session_token": sessionToken,
      "transfer_user_mobile":bPhone,
      "transfer_amount": amt,
      "user_mpin":pin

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

  Future<Map<String, dynamic>> makeQrTransaction(double amount) async {
    // final String apiUrl = qrbaseUrl + 'atmtransaction';
    final String apiUrl = qrbaseUrl + 'generate_qr_code';

    Map<String, dynamic> requestData = {
      // "session_token":"$sessionToken",
      "ip_address":"0.0.0.0",
      "trans_amount":amount,
      "latitude":"0.0",
      "longitude":"0.0",
      // "user_mpin":userMpin
    };

    print("DATA:${requestData}");

    try {
      var response = await http.post(
        Uri.parse(apiUrl),
        headers: <String, String>{
          'Content-Type': 'application/json; charset=UTF-8',
          'ATM-RetailerID':retId,
          'ATM-EncryptID':'ad8c987zeptb47b6a13eatmu43a1chn4',
          'ATM-Encrypt-Passcode':'wzr1223pq6y11u452iw400a798pua909a34547aqw97281wwin'
        },
        body: jsonEncode(requestData),
      );

      if (response.statusCode == 200) {
        // Successfully made the QR transaction
        Map<String, dynamic> data = json.decode(response.body);
        print(data);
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

  Future<Map<String, dynamic>> checkTransaction(String tId) async {
    final String apiUrl = qrbaseUrl + 'check_status';

    Map<String, dynamic> requestData = {
      // "session_token":sId,
      "trans_id":tId
    };
    print("TID::$tId");

    try {
      var response = await http.post(
        Uri.parse(apiUrl),
        headers: <String, String>{
          'Content-Type': 'application/json; charset=UTF-8',
          'ATM-RetailerID':retId,
          'ATM-EncryptID':'ad8c987zeptb47b6a13eatmu43a1chn4',
          'ATM-Encrypt-Passcode':'wzr1223pq6y11u452iw400a798pua909a34547aqw97281wwin'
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

  Future<Map<String, dynamic>> loginRetailer(String mobile, String password) async {
    final String apiUrl = _rBaseUrl + 'agent_login/validate';

    Map<String, dynamic> requestData = {
      "user_mobile": mobile,
      "user_mpin":password,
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
          'ATM-RetailerID':retId,
          'AGENT-MApp-EncryptID':'ad8w4796zeptb45b64145ertlmob3a2chn5',
          'AGENT-MApp-Encrypt-Passcode':'wzr4529rtl15u52wr200a426zet10147857mob45236wwin'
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
  Future<Map<String, dynamic>> getAepsWalletStatement({
    required String sessionToken,
    required String dateFrom,
    required String dateTo,
    required String transId,
  }) async {
    final url = Uri.parse('$_rBaseUrl1$aepswalletStatementEndpoint');

    final Map<String, dynamic> requestBody = {
      'session_token': sessionToken,
      'date_from': dateFrom,
      'date_to': dateTo,
      'trans_id': transId,
    };

    try {
      final response = await http.post(
        url,
        headers: <String, String>{
          'Content-Type': 'application/json; charset=UTF-8',
          'ATM-RetailerID':retId,
          'AGENT-MApp-EncryptID':'ad8w4796zeptb45b64145ertlmob3a2chn5',
          'AGENT-MApp-Encrypt-Passcode':'wzr4529rtl15u52wr200a426zet10147857mob45236wwin'
        },
        body: json.encode(requestBody),
      );

      if (response.statusCode == 200) {
        final Map<String, dynamic> responseBody = json.decode(response.body);
        return responseBody;
      } else {
        return {
          'status': false,
          'status_desc': 'Error: ${response.statusCode}',
        };
      }
    } catch (e) {
      return {
        'status': false,
        'status_desc': 'Exception: $e',
      };
    }
  }

  Future<Map<String, dynamic>> getMainWalletStatement({
    required String sessionToken,
    required String dateFrom,
    required String dateTo,
    required String transId,
  }) async {
    final url = Uri.parse('$_rBaseUrl1$mainwalletStatementEndpoint');

    final Map<String, dynamic> requestBody = {
      'session_token': sessionToken,
      'date_from': dateFrom,
      'date_to': dateTo,
      'trans_id': transId,
    };

    try {
      final response = await http.post(
        url,
        headers: <String, String>{
          'Content-Type': 'application/json; charset=UTF-8',
          'ATM-RetailerID':retId,
          'AGENT-MApp-EncryptID':'ad8w4796zeptb45b64145ertlmob3a2chn5',
          'AGENT-MApp-Encrypt-Passcode':'wzr4529rtl15u52wr200a426zet10147857mob45236wwin'
        },
        body: json.encode(requestBody),
      );

      if (response.statusCode == 200) {
        final Map<String, dynamic> responseBody = json.decode(response.body);
        return responseBody;
      } else {
        return {
          'status': false,
          'status_desc': 'Error: ${response.statusCode}',
        };
      }
    } catch (e) {
      return {
        'status': false,
        'status_desc': 'Exception: $e',
      };
    }
  }

  Future<Map<String, dynamic>> transferToMainWallet({
    required String sessionToken,
    required String amount,
    required String mpin,
  }) async {
    final url = Uri.parse('$_rBaseUrl1$tranferMainwalletEndpoint');

    final Map<String, dynamic> requestBody = {
      'session_token': sessionToken,
      'ip_address': "0.0.0.0",
      'amount': amount,
      'mpin': mpin,
    };

    try {
      final response = await http.post(
        url,
        headers: <String, String>{
          'Content-Type': 'application/json; charset=UTF-8',
          'ATM-RetailerID':retId,
          'AGENT-MApp-EncryptID':'ad8w4796zeptb45b64145ertlmob3a2chn5',
          'AGENT-MApp-Encrypt-Passcode':'wzr4529rtl15u52wr200a426zet10147857mob45236wwin'
        },
        body: json.encode(requestBody),
      );

      if (response.statusCode == 200) {
        final Map<String, dynamic> responseBody = json.decode(response.body);
        return responseBody;
      } else {
        return {
          'status': false,
          'status_desc': 'Error: ${response.statusCode}',
        };
      }
    } catch (e) {
      return {
        'status': false,
        'status_desc': 'Exception: $e',
      };
    }
  }

  Future<Map<String, dynamic>> remCheck({
    required String sessionToken,
  }) async {
    final url = Uri.parse('$_rBaseUrl1$remCheckEndpoint');

    final Map<String, dynamic> requestBody = {
      'session_token': sessionToken,
    };

    try {
      final response = await http.post(
        url,
        headers: <String, String>{
          'Content-Type': 'application/json; charset=UTF-8',
          'ATM-RetailerID':retId,
          'AGENT-MApp-EncryptID':'ad8w4796zeptb45b64145ertlmob3a2chn5',
          'AGENT-MApp-Encrypt-Passcode':'wzr4529rtl15u52wr200a426zet10147857mob45236wwin'
        },
        body: json.encode(requestBody),
      );

      if (response.statusCode == 200) {
        final Map<String, dynamic> responseBody = json.decode(response.body);
        return responseBody;
      } else {
        return {
          'status': false,
          'status_desc': 'Error: ${response.statusCode}',
        };
      }
    } catch (e) {
      return {
        'status': false,
        'status_desc': 'Exception: $e',
      };
    }
  }

  Future<Map<String, dynamic>> transferBen({
    required String sessionToken,
    required String amount,
    required String mpin,
    required String benId,
  }) async {
    final url = Uri.parse('$_rBaseUrl1$transferBenEndpoint');

    final Map<String, dynamic> requestBody = {
      'session_token': sessionToken,
      'latitude': lat,
      'longitude': lng,
      'ip_address': ip,
      'user_mpin': mpin,
      'bene_id': benId,
      'trans_amount': amount,
    };

    print("BODY::$requestBody");

    try {
      final response = await http.post(
        url,
        headers: <String, String>{
          'Content-Type': 'application/json; charset=UTF-8',
          'ATM-RetailerID':retId,
          'AGENT-MApp-EncryptID':'ad8w4796zeptb45b64145ertlmob3a2chn5',
          'AGENT-MApp-Encrypt-Passcode':'wzr4529rtl15u52wr200a426zet10147857mob45236wwin'
        },
        body: json.encode(requestBody),
      );

      if (response.statusCode == 200) {
        final Map<String, dynamic> responseBody = json.decode(response.body);
        return responseBody;
      } else {
        return {
          'status': false,
          'status_desc': 'Error: ${response.statusCode}',
        };
      }
    } catch (e) {
      return {
        'status': false,
        'status_desc': 'Exception: $e',
      };
    }
  }

  Future<Map<String, dynamic>> delBen({
    required String sessionToken,
    required String benId,
  }) async {
    final url = Uri.parse('$_rBaseUrl1$delBenEndpoint');

    final Map<String, dynamic> requestBody = {
      'session_token': sessionToken,
      'bene_id': benId,
    };

    print("BODY::$requestBody");

    try {
      final response = await http.post(
        url,
        headers: <String, String>{
          'Content-Type': 'application/json; charset=UTF-8',
          'ATM-RetailerID':retId,
          'AGENT-MApp-EncryptID':'ad8w4796zeptb45b64145ertlmob3a2chn5',
          'AGENT-MApp-Encrypt-Passcode':'wzr4529rtl15u52wr200a426zet10147857mob45236wwin'
        },
        body: json.encode(requestBody),
      );

      if (response.statusCode == 200) {
        final Map<String, dynamic> responseBody = json.decode(response.body);
        return responseBody;
      } else {
        return {
          'status': false,
          'status_desc': 'Error: ${response.statusCode}',
        };
      }
    } catch (e) {
      return {
        'status': false,
        'status_desc': 'Exception: $e',
      };
    }
  }

  Future<Map<String, dynamic>> fetchBanks({
    required String sessionToken,
  }) async {
    final url = Uri.parse('$_rBaseUrl1$fetchBanksEndpoint');

    final Map<String, dynamic> requestBody = {
      'session_token': sessionToken,
    };

    print("BODY::$requestBody");

    try {
      final response = await http.post(
        url,
        headers: <String, String>{
          'Content-Type': 'application/json; charset=UTF-8',
          'ATM-RetailerID':retId,
          'AGENT-MApp-EncryptID':'ad8w4796zeptb45b64145ertlmob3a2chn5',
          'AGENT-MApp-Encrypt-Passcode':'wzr4529rtl15u52wr200a426zet10147857mob45236wwin'
        },
        body: json.encode(requestBody),
      );

      if (response.statusCode == 200) {
        final Map<String, dynamic> responseBody = json.decode(response.body);
        return responseBody;
      } else {
        return {
          'status': false,
          'status_desc': 'Error: ${response.statusCode}',
        };
      }
    } catch (e) {
      return {
        'status': false,
        'status_desc': 'Exception: $e',
      };
    }
  }

  Future<Map<String, dynamic>> benReg({
    required String sessionToken,
    required String firstName,
    required String lastName,
    required String mobile,
    required String accNo,
    required String bank,
    required String ifsc,
  }) async {
    final url = Uri.parse('$_rBaseUrl1$benRegEndpoint');

    final Map<String, dynamic> requestBody = {
      'session_token': sessionToken,
      'bene_first_name': firstName,
      'bene_last_name': lastName,
      'bene_mobile': mobile,
      'bene_account_no': accNo,
      'bene_bank_name': bank,
      'bene_ifsc_code': ifsc,
    };

    print("BODY::$requestBody");

    try {
      final response = await http.post(
        url,
        headers: <String, String>{
          'Content-Type': 'application/json; charset=UTF-8',
          'ATM-RetailerID':retId,
          'AGENT-MApp-EncryptID':'ad8w4796zeptb45b64145ertlmob3a2chn5',
          'AGENT-MApp-Encrypt-Passcode':'wzr4529rtl15u52wr200a426zet10147857mob45236wwin'
        },
        body: json.encode(requestBody),
      );

      if (response.statusCode == 200) {
        final Map<String, dynamic> responseBody = json.decode(response.body);
        return responseBody;
      } else {
        return {
          'status': false,
          'status_desc': 'Error: ${response.statusCode}',
        };
      }
    } catch (e) {
      return {
        'status': false,
        'status_desc': 'Exception: $e',
      };
    }
  }



}
