package com.example.touzpe.controller;

import android.app.Application;

public class AppController extends Application {
    public static final String TAG = AppController.class.getSimpleName();
    public static String imeiNumber = "";
    private static AppController mInstance;

    public static synchronized AppController getInstance() {
        return mInstance;
    }

    public static final String imageURL = "https://msrpay.in/webapi/";
    public static final String domainMain = "https://atmzpe.com/";
    public static final String subDomain = "";
    public static final String login = "outlet/register/validatesignup";
    public static final String registractions_user = "users_mobile/outlet/atm_register/initiate";
    public static final String otp_verify = "users_mobile/outlet/atm_register/validate";
    public static final String loginValidations = "users_mobile/outlet/atm_login/validate";
    public static final String forget_password = "users_mobile/outlet/atm_forgot/mpininitiate";
    public static final String fogetMPI = "outlet/forgot/mpininitiate";
    public static final String loginInsite = "users_mobile/outlet/atm_login/initiate";
    public static final String reDirectToHome = "users_mobile/outlet/atm_register/validatesignup";
    public static final String acceountDetails = "users_mobile/profile/atm_account/details";
    public static final String editDetails = "users_mobile/profile/atm_account/details_update";
    public static final String forget_passwordValidations = "outlet/forgot/passwordvalidate";
    public static final String editProfileDetails="users_mobile/profile/atm_account/details_check";
    public static final String forgetMPINValidations = "users_mobile/outlet/atm_forgot/mpinvalidate";
    public static final String uploadProfileImage = "users_mobile/profile/atm_account/profilephoto_update";
    public static final String addressList = "profile/account/address_list";
    public static final String deleteAddress = "profile/account/address_delete";
    public static final String addAddress = "profile/account/address_add";
    public static final String stateList = "users_mobile/onetime/atm_common/state_list";
    public static final String dirstlist = "users_mobile/onetime/atm_common/district_list";
    public static final String tahsileList = "users_mobile/onetime/atm_common/tehsil_list";
    public static final String changePassword = "profile/account/passwordchange";
    public static final String setDefualtAddress = "profile/account/address_default";
    public static final String changeMPIN = "users_mobile/profile/atm_account/mpinchange";
    public static final String afLoginForgetPasswordInisite = "profile/account/passwordforgot_initiate";
    public static final String afLoginForgetPasswordValidations = "profile/account/passwordforgot_validate";
    public static final String afLoginForgetMPIN = "users_mobile/profile/atm_account/mpinforgot_initiate";
    public static final String afLoginForgetMPINValidations = "users_mobile/profile/atm_account/mpinforgot_validate";
    public static final String marginIndex = "users_mobile/profile/atm_account/marginindex";
    public static final String myServices = "users_mobile/profile/atm_account/myservices";
    public static final String logOut = "users_mobile/profile/atm_account/logout";
    public static final String miniKycList = "users_mobile/outlet/atm_kyc/minikyc_list";
    public static final String updateMINIKyc = "users_mobile/outlet/atm_kyc/minikyc_upload";
    public static final String fullkycList = "users/outlet/kyc/fullkyc_list";
    public static final String getBankList = "users_mobile/banking/kyc/atm_bank/mybanks_list";
    public static final String userbankList = "users_mobile/onetime/atm_common/bank_list";
    public static final String addBankAccount = "users_mobile/banking/kyc/atm_bank/bank_add";
    public static final String checkStatus = "users_mobile/transactions/atm_wallet/check_status";
    public static final String checkBBPSCouponeCode = "users_mobile/billpayments/atm_bbps/check_coupon";
    public static final String amountTranfercheck = "users_mobile/transfer/atm_wallet/amount_transfer_check";
    public static final String sendMoney = "users_mobile/transfer/atm_wallet/amount_transfer_validate";
    public static final String checkPrepadCuponCode = "users_mobile/billpayments/atm_prepaid/check_coupon";
    //BBPS Web url
    public static final String getBililer = "users_mobile/billpayments/atm_bbps/get_billers";
    public static final String getBillerparms = "users_mobile/billpayments/atm_bbps/get_billers_param";
    public static final String payBill = "users_mobile/billpayments/atm_bbps/bill_payment";
    public static final String billFatch = "users_mobile/billpayments/atm_bbps/bill_fetch";
    public static final String dthbillerParms= "users_mobile/billpayments/atm_prepaid/get_billers_param";
    public static final String mobilePrepaid = "users_mobile/billpayments/atm_prepaid/get_billers";
    public static final String prepaidRecharge = "users_mobile/billpayments/atm_prepaid/recharge";
    public static final String getPlan = "users_mobile/billpayments/atm_prepaid/get_plan";
    public static final String getTransactionsDetails = "users_mobile/transactions/atm_wallet/order_details";
    public static final String getTransactionsList = "users_mobile/transactions/atm_wallet/order_list";
    public static final String checkCouponeCode = "users_mobile/billpayments/atm_bbps/check_coupon";
    public static final String checkBillerType = "users_mobile/billpayments/atm_prepaid/get_billers_param\n";
    public static String balance = "";
    public static String resellerMsrNo = ""; // it is dynamic field value getting from Companydetail Action
    public static String loginId = "";
    public static String loginPassword = "";
    public static final String myWalletStatment = "users_mobile/transactions/atm_wallet/wallet_statement";
    public static final String addFundPageLoad = "fundadd/wallet/addfund_by_request_pageload";
    public static final String getBankDetails = "fundadd/wallet/addfund_by_request_getbank";
    public static final String addFund = "fundadd/wallet/addfund_by_request_submit";
    public static final String addFundBypgPageLoad = "fundadd/wallet/addfund_by_pg_pageload";
    public static final String addFundbyPgRecharge = "fundadd/wallet/addfund_by_pg_getcharges";
    public static final String transactionsStatus = "fundadd/wallet/addfund_by_pg_checkstatus";
    public static final String createNimboolOrder = "fundadd/wallet/addfund_nimbbl_order_create";
    public static final String confirmCreateOrder = "fundadd/wallet/addfund_nimbbl_order_confirm";
    public static final String myAddedFundList = "transactions/wallet/addfund_list";
    public static final String addFundDetails = "transactions/wallet/addfund_details";
    public static final String supportPageLoad = "users_mobile/masters/atm_dashboard/support";
    public static final String supportDetails = "users_mobile/masters/atm_dashboard/support_details";
    public static final String ticketRiase ="users_mobile/masters/atm_dashboard/ticket_raise";
    public static final String notificationsPageLoad= "users_mobile/masters/atm_dashboard/notifications";
    public static final String notificationsDetails= "users_mobile/masters/atm_dashboard/notifications_details";
    public static final String myOffersPageLoad = "users_mobile/masters/atm_dashboard/offers";
    public static final String myOffersDetails="users_mobile/masters/atm_dashboard/offer_details";
    public static final String replyOfticket="users_mobile/masters/atm_dashboard/ticket_reply";
    public static final String withdrawPageLoad="users_mobile/withdraw/atm_wallet/withdraw_request_pageload";
    public static final String withDrawBankDetails="users_mobile/withdraw/atm_wallet/withdraw_request_getbank";
    public static final String submitWithdrawRequests="users_mobile/withdraw/atm_wallet/withdraw_request_submit";
    public static final String myWithdrawMoneylist="users_mobile/withdraw/atm_wallet/withdraw_list";
    public static final String myWithdrawMoneyDetails="users_mobile/withdraw/atm_wallet/withdraw_details";
    public static final String genrateQRCode="qrcode/wallet/qrcode_generate";
    public static final String scaneQRCode="qrcode/wallet/qrcode_scan";
    public static final String submitQRCode ="qrcode/wallet/qrcode_submit";
    public static final  String walletBalance = "users_mobile/transactions/atm_wallet/wallet_balance";


    public static final String aboutUs="https://atmzpe.com/front/atm_home/about_us";
    public static final String privacyPolicy="https://atmzpe.com/front/atm_home/privacy_policy";
    public static final String refundAndCancellactions="https://atmzpe.com/front/atm_home/refund_cancellation";
    public static final String termsAndCondtions="https://atmzpe.com/front/atm_home/terms_conditions";
    public static final String grivancyUrl="https://atmzpe.com/front/atm_home/grievance";
    public static final String contactUs="https://atmzpe.com/front/atm_home/contact_us";

    @Override
    public void onCreate() {
        super.onCreate();

    }
}
