class Retailer {
  final String userId;
  final String userMobile;
  final String userName;
  final int userKycStatus;
  final double balanceMain;
  final double balanceAeps;
  final String sessionToken;

  Retailer({
    required this.userId,
    required this.userMobile,
    required this.userName,
    required this.userKycStatus,
    required this.balanceMain,
    required this.balanceAeps,
    required this.sessionToken,
  });

  // Factory constructor to create an instance from a JSON map
  factory Retailer.fromJson(Map<String, dynamic> json) {
    return Retailer(
      userId: json['user_details']['user_id'],
      userMobile: json['user_details']['user_mobile'],
      userName: json['user_details']['user_name'],
      userKycStatus: json['user_details']['user_kyc_status'],
      balanceMain: json['retailer_balance']['balance_main'].toDouble(),
      balanceAeps: json['retailer_balance']['balance_aeps'].toDouble(),
      sessionToken: json['session_token'],
    );
  }

  // Method to convert an instance to JSON format
  Map<String, dynamic> toJson() {
    return {
      'user_id': userId,
      'user_mobile': userMobile,
      'user_name': userName,
      'user_kyc_status': userKycStatus,
      'balance_main': balanceMain,
      'balance_aeps': balanceAeps,
    };
  }
}