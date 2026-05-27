package com.example.touzpe.web_service;

import com.example.touzpe.controller.AppController;
import com.example.touzpe.web_service.model.AddressResponseModel;
import com.example.touzpe.web_service.model.BillersResponse;
import com.example.touzpe.web_service.model.ChangePasswordResponseModel;
import com.example.touzpe.web_service.model.GetNotificationListResponseBean;
import com.example.touzpe.web_service.model.Level_Income_Reports;
import com.example.touzpe.web_service.model.LoginResponseModel;
import com.example.touzpe.web_service.model.MyData;
import com.example.touzpe.web_service.model.MyWalletAddResponseModel;
import com.example.touzpe.web_service.model.PersnalDetailsReposenModel;
import com.example.touzpe.web_service.model.ProfileDetails;
import com.example.touzpe.web_service.model.TransactionReportResponse;
import com.example.touzpe.web_service.model.UserId_Varify_responseModel;
import com.google.gson.JsonObject;
import com.mayuronline.web_service.model.BillerParamsResponse;
import com.mayuronline.web_service.model.MyProfileResponse;
import com.mayuronline.web_service.model.PlansResponse;
import com.mayuronline.web_service.model.RechargeResponse;
import com.security.savehumanity.Model.SupportChatListResponse;
import com.smartpay.web_service.model.AddFundTransactionsResponseModel;
import com.smartpay.web_service.model.KycResponseModel;
import com.smartpay.web_service.model.MarginIndexResponseModel;
import com.smartpay.web_service.model.MyAddressResponseModel;
import com.smartpay.web_service.model.MyServicesResponseModel;
import com.smartpay.web_service.model.SupportResponseModel;
import com.smartpay.web_service.model.TransactionsfDetailsReponseModel;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;

public interface APIService {

   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.login)
    Call<UserId_Varify_responseModel> loginUser(@Body JsonObject hashMap);

    //for the verify the OTP
    @Headers({"headkey: df58f15ebff64ba3846d09d484b47d02", "tokenkey:df58f15ebff64ba3846d09d484b47d02"})
    @POST(AppController.otp_verify)
    Call<LoginResponseModel> otp_verify(@Body JsonObject hashMap);

    //for the register the user
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.registractions_user)
    Call<UserId_Varify_responseModel> registraction_user(@Body JsonObject hashMap);

    //for the register the user
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.reDirectToHome)
    Call<UserId_Varify_responseModel> reDirectToHome(@Body JsonObject hashMap);


    //for the forget password
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.forget_password)
    Call<UserId_Varify_responseModel> forgetPassword(@Body JsonObject hashMap);

    //for the forget password
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.forget_passwordValidations)
    Call<UserId_Varify_responseModel> fogetPasswordValidations(@Body JsonObject hashMap);

   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.forgetMPINValidations)
    Call<UserId_Varify_responseModel> forgetMPINValidations(@Body JsonObject hashMap);


    //for the submit the otp
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.otp_verify)
    Call<LoginResponseModel> verifyOtp(@Body JsonObject hashMap);    //for the submit the otp

   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.loginValidations)
    Call<LoginResponseModel> verifyLogin(@Body JsonObject hashMap);

    //for the submit the otp
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.fogetMPI)
    Call<LoginResponseModel> fogetMPI(@Body JsonObject hashMap);

    //for the login the user
    @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.loginInsite)
    Call<UserId_Varify_responseModel> loginInsite(@Body JsonObject hashMap);

    //for the login the user
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.acceountDetails)
    Call<MyData> myProfileDetails(@Body JsonObject hashMap);


   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.editDetails)
    Call<MyData> editDetails(@Body JsonObject hashMap);

    //for the address list
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.addressList)
    Call<MyAddressResponseModel> addressList(@Body JsonObject hashMap);

    //for the delete the address list
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.deleteAddress)
    Call<MyAddressResponseModel> deleteAddress(@Body JsonObject hashMap);

    //for the add the address
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.addAddress)
    Call<ProfileDetails> addAddress(@Body JsonObject hashMap);

    //for the add the address
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.setDefualtAddress)
    Call<MyAddressResponseModel> setDefaultAddress(@Body JsonObject hashMap);

    //for the statelist
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.stateList)
    Call<AddressResponseModel> getStateList(@Body JsonObject hashMap);

    //for the dirstic list
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.dirstlist)
    Call<AddressResponseModel> getDistrictList(@Body JsonObject hashMap);

    //fir tge tahsile list
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.tahsileList)
    Call<AddressResponseModel> getTahsileList(@Body JsonObject hashMap);

    //fir the change Password
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.changePassword)
    Call<ChangePasswordResponseModel> changePassword(@Body JsonObject hashMap);


    //fir the change MPIN
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.changeMPIN)
    Call<ChangePasswordResponseModel> changeMPIN(@Body JsonObject hashMap);


    //for the after login forget password inisitate
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.afLoginForgetPasswordInisite)
    Call<ChangePasswordResponseModel> afForgetPassword(@Body JsonObject hashMap);


    //for the after login forget password inisitate
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.afLoginForgetPasswordValidations)
    Call<ChangePasswordResponseModel> afForgetPasswordValidations(@Body JsonObject hashMap);


    //for the after login forget MPIN inisitate
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.afLoginForgetMPIN)
    Call<ChangePasswordResponseModel> afForgetMPINInisiate(@Body JsonObject hashMap);


    //for the after login forget MPIN inisitate
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.afLoginForgetMPINValidations)
    Call<ChangePasswordResponseModel> afLoginForgetMPINValidations(@Body JsonObject hashMap);

    //for the Margin Index
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.marginIndex)
    Call<MarginIndexResponseModel> marginIndex(@Body JsonObject hashMap);

    //for the Margin Index
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.myServices)
    Call<MyServicesResponseModel> myServices(@Body JsonObject hashMap);

    //for the logout
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.logOut)
    Call<ProfileDetails> logOut(@Body JsonObject hashMap);

    //for the logout
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.miniKycList)
    Call<KycResponseModel> miniKyc(@Body JsonObject hashMap);

    //for the logout
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.fullkycList)
    Call<KycResponseModel> fullKyc(@Body JsonObject hashMap);

    //for the logout
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.getBankList)
    Call<KycResponseModel> getBankList(@Body JsonObject hashMap);

    //for the BBPS Services
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.getBililer)
    Call<BillersResponse> getBuyer(@Body JsonObject hashMap);

    //for the BBPS Services
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.getBillerparms)
    Call<BillerParamsResponse> getBillerParms(@Body JsonObject hashMap);
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.getBillerparms)
    Call<JsonObject> getNewbillerParams(@Body JsonObject hashMap);
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.checkBillerType)
    Call<JsonObject> checkBillerType(@Body JsonObject hashMap);

    //for the BBPS Services
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.payBill)
    Call<BillerParamsResponse> payBill(@Body JsonObject hashMap);

    //for the BBPS Services
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.billFatch)
    Call<BillerParamsResponse> billfatch(@Body JsonObject hashMap);

    //for the BBPS Services
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.mobilePrepaid)
    Call<BillersResponse> mobilePrepaidgetBiller(@Body JsonObject hashMap);
  @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.dthbillerParms)
    Call<BillersResponse> dthBillersParms(@Body JsonObject hashMap);

    //for the BBPS Services
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.prepaidRecharge)
    Call<RechargeResponse> payRechange(@Body JsonObject hashMap);

    //for the BBPS Services
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.getPlan)
    Call<PlansResponse> prepaidgetplan(@Body JsonObject hashMap);

    //for the BBPS Services
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.checkStatus)
    Call<PlansResponse> checkStatus(@Body JsonObject hashMap);

    //for the BBPS Services
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.getTransactionsDetails)
    Call<TransactionsfDetailsReponseModel> wallettransrepdetstatus(@Body JsonObject hashMap);

    //for the BBPS Services
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.getTransactionsList)
    Call<TransactionReportResponse> myTransactionsHistroy(@Body JsonObject hashMap);

    //for the BBPS Services
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.myAddedFundList)
    Call<TransactionReportResponse> myAddedFundList(@Body JsonObject hashMap);
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.myWithdrawMoneylist)
    Call<TransactionReportResponse> myWithdrawMoneylist(@Body JsonObject hashMap);

    //for the BBPS Services
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.addFundDetails)
    Call<TransactionsfDetailsReponseModel> addFundDetails(@Body JsonObject hashMap);
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.myWithdrawMoneyDetails)
    Call<TransactionsfDetailsReponseModel> myWithdrawMoneyDetails(@Body JsonObject hashMap);
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.genrateQRCode)
    Call<TransactionsfDetailsReponseModel> genrateQRCode(@Body JsonObject hashMap);
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.scaneQRCode)
    Call<TransactionsfDetailsReponseModel> ScaneQRCode(@Body JsonObject hashMap);


   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.submitQRCode)
    Call<TransactionsfDetailsReponseModel> submitQRCode(@Body JsonObject hashMap);

   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.walletBalance)
    Call<TransactionsfDetailsReponseModel> walletBalance(@Body JsonObject hashMap);
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.supportPageLoad)
    Call<SupportResponseModel> supportDetails(@Body JsonObject hashMap);
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.supportDetails)
    Call<SupportChatListResponse> supportDetailsOfChant(@Body JsonObject hashMap);
    //for the support the caure
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.notificationsPageLoad)
    Call<GetNotificationListResponseBean> notiifcaitonsPageLoad(@Body JsonObject hashMap);
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.notificationsDetails)
    Call<GetNotificationListResponseBean> notificationsDetails(@Body JsonObject hashMap);
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.myOffersPageLoad)
    Call<GetNotificationListResponseBean> myOfferPageLoad(@Body JsonObject hashMap);
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.myOffersDetails)
    Call<GetNotificationListResponseBean> myOffersDetails(@Body JsonObject hashMap);
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.replyOfticket)
    Call<SupportChatListResponse> replyOfTicket(@Body JsonObject hashMap);

    //for the BBPS Services
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.myWalletStatment)
    Call<MyWalletAddResponseModel> myStatmentWalletList(@Body JsonObject hashMap);

    //for the BBPS Services
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.addFundPageLoad)
    Call<KycResponseModel> addFundPageload(@Body JsonObject hashMap);
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.getBankDetails)
    Call<KycResponseModel> getBankDetails(@Body JsonObject hashMap);

    //for the BBPS Services
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.withdrawPageLoad)
    Call<KycResponseModel> withDrawPageLoad(@Body JsonObject hashMap);


   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.withDrawBankDetails)
    Call<KycResponseModel> withDrawSelectedBankDetails(@Body JsonObject hashMap);
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.submitWithdrawRequests)
    Call<KycResponseModel> submitWithDrawRequest(@Body JsonObject hashMap);

    //for the BBPS Services
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.checkBBPSCouponeCode)
    Call<BillersResponse> checkBBPSCouponecode(@Body JsonObject hashMap);
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
 @POST(AppController.amountTranfercheck)
    Call<BillersResponse> amountTranfercheck(@Body JsonObject hashMap);
 @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
 @POST(AppController.sendMoney)
    Call<BillersResponse> sendMoney(@Body JsonObject hashMap);

    //for the BBPS Services
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.checkPrepadCuponCode)
    Call<BillersResponse> checkPrepidCuponecode(@Body JsonObject hashMap);

    //for the BBPS Services
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.checkCouponeCode)
    Call<BillersResponse> checkCouponeCode(@Body JsonObject hashMap);

    //for the BBPS Services
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.checkStatus)
    Call<Level_Income_Reports> checkStatusForMobile(@Body JsonObject hashMap);

    //for the BBPS Services
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.addFundBypgPageLoad)
    Call<KycResponseModel> addFundByPaymentGetway(@Body JsonObject hashMap);

    //for the BBPS Services
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.addFundbyPgRecharge)
    Call<KycResponseModel> addFundByRecharge(@Body JsonObject hashMap);

    //for the BBPS Services
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.transactionsStatus)
    Call<AddFundTransactionsResponseModel> transactionsStatus(@Body JsonObject hashMap);

    //for the BBPS Services
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.createNimboolOrder)
    Call<AddFundTransactionsResponseModel> createNimboolPaymentOrder(@Body JsonObject hashMap);

    //for the BBPS Services
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.editProfileDetails)
    Call<PersnalDetailsReposenModel> profileDetails(@Body JsonObject hashMap);

    //for the logout
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.userbankList)
    Call<KycResponseModel> userBankList(@Body JsonObject hashMap);

    //for the uploading profile
    @Multipart
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.uploadProfileImage)
    Call<MyProfileResponse> updateProfile(@Part("session_token") RequestBody session_token, @Part("ip_address") RequestBody ip_address, @Part MultipartBody.Part photo);

    //for the uploading profile
    @Multipart
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.addFund)
//amount
    Call<MyProfileResponse> addWalletFund(@Part("session_token") RequestBody session_token, @Part("ip_address") RequestBody ip_address,@Part("deposit_date") RequestBody deposit_date, @Part("bank_id") RequestBody bank_id, @Part("amount") RequestBody amount, @Part("reference_id") RequestBody reference_id,@Part("transfer_type") RequestBody transfer_type, @Part("mpin") RequestBody mpin, @Part MultipartBody.Part image);

    //for the uploading profile
    @Multipart
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.updateMINIKyc)
    Call<KycResponseModel> uploadMINIKYc(@Part("session_token") RequestBody session_token, @Part("ip_address") RequestBody ip_address, @Part("document_id") RequestBody document_id, @Part("document_number") RequestBody document_number, @Part MultipartBody.Part image);


    //for the uploading bank kyc
    @Multipart
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.addBankAccount)
    Call<KycResponseModel> addBankAccount(@Part("session_token") RequestBody session_token, @Part("ip_address") RequestBody ip_address, @Part("bank_name") RequestBody bank_name, @Part("ifsc_code") RequestBody ifsc_code, @Part("user_name") RequestBody user_name, @Part("account_no") RequestBody account_no, @Part MultipartBody.Part image);



    //for the uploading profile
    @Multipart
   @Headers({"ATM-MApp-EncryptID: ad8w486zeptb45b6a14eatmob3a2chn5", "ATM-MApp-Encrypt-Passcode:wzr4529np9y15u452wr200a426zet101a34547mob45236wwin"})
    @POST(AppController.ticketRiase)
    Call<MyProfileResponse> ticketReasie(@Part("session_token") RequestBody session_token, @Part("ip_address") RequestBody ip_address,   @Part("subject") RequestBody subject,  @Part("description") RequestBody description, @Part MultipartBody.Part imgreceipt);

}
