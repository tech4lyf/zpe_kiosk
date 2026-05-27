import 'dart:convert';
import 'package:http/http.dart' as http;
import 'package:zpe_retailer/models/retailer.dart';

class ApiHandler {
  static const String baseUrl = 'https://atmzpe.com/agents_mobile/';
  static const String qrBaseUrl = 'https://atmzpe.com/users_atm/';
  static const String loginEndpoint = 'outlet/agent_login/validate';
  static const String qrEndpoint = 'financials/user_upi/generate_qr_static';
  static const String aepswalletStatementEndpoint = 'transactions/agent_wallet/wallet_statement_aeps';
  static const String mainwalletStatementEndpoint = 'transactions/agent_wallet/wallet_statement_main';


  String ipAddress="0.0.0.0";
  String macAddress="00:00:00:00";
  String latitude="0.0";
  String longitude="0.0";

  static Map<String, String> getHeaders() {
    return {
      'Content-Type': 'application/json',
      'AGENT-MApp-EncryptID': 'ad8w4796zeptb45b64145ertlmob3a2chn5',
      'AGENT-MApp-Encrypt-Passcode': 'wzr4529rtl15u52wr200a426zet10147857mob45236wwin',
      // 'ATM-RetailerID': 'ZRT0067466', // Uncomment if needed
    };
  }

  static Map<String, String> getQRHeaders(String retailerId) {
    return {
      'Content-Type': 'application/json',
      'ATM-RetailerID': '$retailerId',
      'ATM-EncryptID': 'ad8c987zeptb47b6a13eatmu43a1chn4',
      'ATM-Encrypt-Passcode': 'wzr1223pq6y11u452iw400a798pua909a34547aqw97281wwin', // Uncomment if needed
    };
  }

  Future<Map<String, dynamic>> validateAgentLogin({
    required String userMobile,
    required String userMpin,

  }) async {
    final url = Uri.parse('$baseUrl$loginEndpoint');

    final Map<String, dynamic> requestBody = {
      'user_mobile': userMobile,
      'user_mpin': userMpin,
      'ip_address': ipAddress,
      'mac_address': macAddress,
      'latitude': latitude,
      'longitude': longitude,
    };

    try {
      final response = await http.post(
        url,
        headers: getHeaders(),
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

  Future<Map<String, dynamic>> getAepsWalletStatement({
    required String sessionToken,
    required String dateFrom,
    required String dateTo,
    required String transId,
  }) async {
    final url = Uri.parse('$baseUrl$aepswalletStatementEndpoint');

    final Map<String, dynamic> requestBody = {
      'session_token': sessionToken,
      'date_from': dateFrom,
      'date_to': dateTo,
      'trans_id': transId,
    };

    try {
      final response = await http.post(
        url,
        headers: getHeaders(),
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
    final url = Uri.parse('$baseUrl$mainwalletStatementEndpoint');

    final Map<String, dynamic> requestBody = {
      'session_token': sessionToken,
      'date_from': dateFrom,
      'date_to': dateTo,
      'trans_id': transId,
    };

    try {
      final response = await http.post(
        url,
        headers: getHeaders(),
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

  Future<Map<String, dynamic>> getQR({required Retailer retailer}) async {
    final url = Uri.parse('$qrBaseUrl$qrEndpoint');

    final Map<String, dynamic> requestBody = {
      'ip_address': ipAddress,
    };

    try {
      final response = await http.post(
        url,
        headers: getQRHeaders(retailer.userId),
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
