package com.tech4lyf.zpe_kiosk;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.mantra.mfs100.FingerData;
import com.mantra.mfs100.MFS100;
import com.mantra.mfs100.MFS100Event;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.XML;

public class AepsActivity extends AppCompatActivity implements MFS100Event {


    MFS100 mfs100 = null;
    int timeout = 10000;
    private FingerData lastCapFingerData = null;
    private boolean isCaptureRunning = false;
    ScannerAction scannerAction = ScannerAction.Capture;
    byte[] Enroll_Template;
    byte[] Verify_Template;
    String userid,aadhaarNumber,BankName,nationalBankIdentificationNumber,deviceSRNO,transactionType,transactionAmount,latitude,longitude,ipAddress,errCode,errInfo,fCount,fType,iCount,iType,pCount,pType,nmPoints,qScore,dpID,rdsID,rdsVer,dc,mi,mc,ci,sessionKey,hmac,PidDatatype,Piddata;

    String _pidData,_ci,_dc,_dpId,_errCode,_errInfo,_fCount,_fType,_hmac,_iCount,_mc,_mi,_nmPoints,_pCount,_pType,_qScore,_rdsID,_rdsVer,_sessionKey;


//    ImageView imgFinger;

    @Override
    protected void onStart() {
        if (mfs100 == null) {
            mfs100 = new MFS100(this);
            mfs100.SetApplicationContext(AepsActivity.this);
        } else {
            InitScanner();
        }
        super.onStart();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aeps);



        Toast.makeText(AepsActivity.this, "DEV INIT", Toast.LENGTH_SHORT).show();
        InitScanner();
        Toast.makeText(AepsActivity.this, "SCANNER INIT", Toast.LENGTH_SHORT).show();
        scannerAction = ScannerAction.Capture;
        if (!isCaptureRunning) {
            new startAeps().execute();
        }



    }

    private void InitScanner() {
        try {
            int ret = mfs100.Init(true);
            if (ret != 0) {
                SetTextOnUIThread(mfs100.GetErrorMsg(ret));
            } else {
                SetTextOnUIThread("Init success");
                String info = "Serial: " + mfs100.GetDeviceInfo().SerialNo()
                        + " Make: " + mfs100.GetDeviceInfo().Make()
                        + " Model: " + mfs100.GetDeviceInfo().Model()
                        + "\nCertificate: " + mfs100.GetCertification();
                SetLogOnUIThread(info);
            }
        } catch (Exception ex) {
            Toast.makeText(this, "Init failed, unhandled exception",
                    Toast.LENGTH_LONG).show();
            SetTextOnUIThread("Init failed, unhandled exception");
        }
    }

    private void StartSyncCapture() {
        new Thread(new Runnable() {

            @Override
            public void run() {
                SetTextOnUIThread("");
                isCaptureRunning = true;
                try {
                    FingerData fingerData = new FingerData();
                    int ret = mfs100.AutoCapture(fingerData, timeout, false);
                    Log.e("StartSyncCapture.RET", "" + ret);
                    if (ret != 0) {
                        SetTextOnUIThread(mfs100.GetErrorMsg(ret));
                    } else {
                        lastCapFingerData = fingerData;

                        final Bitmap bitmap = BitmapFactory.decodeByteArray(fingerData.FingerImage(), 0,
                                fingerData.FingerImage().length);
                        AepsActivity.this.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {

//                                imgFinger.setImageBitmap(bitmap);
                            }
                        });

                        SetTextOnUIThread("Capture Success");
                        String log = "\nQuality: " + fingerData.Quality()
                                + "\nNFIQ: " + fingerData.Nfiq()
                                + "\nWSQ Compress Ratio: "
                                + fingerData.WSQCompressRatio()
                                + "\nImage Dimensions (inch): "
                                + fingerData.InWidth() + "\" X "
                                + fingerData.InHeight() + "\""
                                + "\nImage Area (inch): " + fingerData.InArea()
                                + "\"" + "\nResolution (dpi/ppi): "
                                + fingerData.Resolution() + "\nGray Scale: "
                                + fingerData.GrayScale() + "\nBits Per Pixal: "
                                + fingerData.Bpp() + "\nWSQ Info: "
                                + fingerData.WSQInfo();
                        SetLogOnUIThread(log);
                        SetData2(fingerData);
                    }
                } catch (Exception ex) {
                    SetTextOnUIThread("Error");
                } finally {
                    isCaptureRunning = false;
                }
            }
        }).start();
    }


    public void SetData2(FingerData fingerData) {
        if (scannerAction.equals(ScannerAction.Capture)) {
            Enroll_Template = new byte[fingerData.ISOTemplate().length];
            System.arraycopy(fingerData.ISOTemplate(), 0, Enroll_Template, 0,
                    fingerData.ISOTemplate().length);
        } else if (scannerAction.equals(ScannerAction.Verify)) {
            if (Enroll_Template == null) {
                return;
            }
            Verify_Template = new byte[fingerData.ISOTemplate().length];
            System.arraycopy(fingerData.ISOTemplate(), 0, Verify_Template, 0,
                    fingerData.ISOTemplate().length);
            int ret = mfs100.MatchISO(Enroll_Template, Verify_Template);
            if (ret < 0) {
                SetTextOnUIThread("Error: " + ret + "(" + mfs100.GetErrorMsg(ret) + ")");
            } else {
                if (ret >= 96) {
                    SetTextOnUIThread("Finger matched with score: " + ret);
                } else {
                    SetTextOnUIThread("Finger not matched, score: " + ret);
                }
            }
        }

//        WriteFile("Raw.raw", fingerData.RawData());
//        WriteFile("Bitmap.bmp", fingerData.FingerImage());
//        WriteFile("ISOTemplate.iso", fingerData.ISOTemplate());

    }

    void SetTextOnUIThread(String msg)
    {
//        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
        Log.e("AEPSMSG::",msg);
    }

    void SetLogOnUIThread(String msg)
    {
        Log.e("AEPSLOG::",msg);
    }

    private enum ScannerAction {
        Capture, Verify
    }

    @Override
    public void OnDeviceAttached(int vid, int pid, boolean hasPermission) {
        int ret;
        if (!hasPermission) {
            SetTextOnUIThread("Permission denied");
            return;
        }
        if (vid == 1204 || vid == 11279) {
            if (pid == 34323) {
                ret = mfs100.LoadFirmware();
                if (ret != 0) {
                    SetTextOnUIThread(mfs100.GetErrorMsg(ret));
                } else {
                    SetTextOnUIThread("Load firmware success");
                }
            } else if (pid == 4101) {
                String key = "Without Key";
                ret = mfs100.Init(true);
                if (ret == 0) {
                    showSuccessLog(key);
                } else {
                    SetTextOnUIThread(mfs100.GetErrorMsg(ret));
                }

            }
        }
    }

    private void showSuccessLog(String key) {
        SetTextOnUIThread("Init success");
        String info = "\nKey: " + key + "\nSerial: "
                + mfs100.GetDeviceInfo().SerialNo() + " Make: "
                + mfs100.GetDeviceInfo().Make() + " Model: "
                + mfs100.GetDeviceInfo().Model()
                + "\nCertificate: " + mfs100.GetCertification();
        SetLogOnUIThread(info);
    }

    @Override
    public void OnDeviceDetached() {
        UnInitScanner();
        SetTextOnUIThread("Device removed");
    }

    private void UnInitScanner() {
        try {
            int ret = mfs100.UnInit();
            if (ret != 0) {
                SetTextOnUIThread(mfs100.GetErrorMsg(ret));
            } else {
                SetLogOnUIThread("Uninit Success");
                SetTextOnUIThread("Uninit Success");
                lastCapFingerData = null;
            }
        } catch (Exception e) {
            Log.e("UnInitScanner.EX", e.toString());
        }
    }

    @Override
    public void OnHostCheckFailed(String err) {
        try {
            SetLogOnUIThread(err);
            Toast.makeText(this, err, Toast.LENGTH_LONG).show();
        } catch (Exception ignored) {
        }
    }

    @Override
    public void OnMFS100Preview(byte[] rawData, int quality, String previewInfo) {
        SetTextOnUIThread(previewInfo);

        try {
            if (quality != 0 && rawData != null) {
                Log.e("FPDATA",new String(rawData, 0));
                Bitmap previewBitmap = BitmapFactory.decodeByteArray(rawData, 0,
                        rawData.length);
                AepsActivity.this.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {

//                        imgFinger.setImageBitmap(previewBitmap);
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    class startAeps extends AsyncTask<Void,Void,Void>
    {


        @Override
        protected Void doInBackground(Void... voids) {

            Intent intent = new Intent("in.gov.uidai.rdservice.fp.INFO");
            List<ResolveInfo> resolveInfoList = getPackageManager().queryIntentActivities(intent,0);
            for (ResolveInfo resolveInfo :resolveInfoList) {
                try {
                    Log.e("Packages", resolveInfo.activityInfo.packageName);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            Intent intent1 = new Intent();
            intent1.setAction("in.gov.uidai.rdservice.fp.INFO");
            startActivityForResult(intent1, 1);

            Intent intent2 = new Intent();
            intent2.setAction("in.gov.uidai.rdservice.fp.CAPTURE");

            //String pidOption="<PidOptions ver=\"1.0\"><Opts fCount=\"1\" fType=\"1\" iCount=\"0\" iType=\"0\" nmPoints=\"0\" pCount=\"0\" pType=\"0\" format=\"0\" pidVer=\"2.0\" qScore=\"0\"></Opts></PidOptions>";
            String pidOption = "<PidOptions ver=\"1.0\"> <Opts env=\"P\" fCount=\"1\" fType=\"0\"  format=\"0\" iCount=\"0\" iType=\"0\" pCount=\"0\" pType=\"0\" pidVer=\"2.0\" posh=\"UNKNOWN\" timeout=\"10000\"/>\"</PidOptions>";


            intent2.putExtra("PID_OPTIONS", pidOption);
            startActivityForResult(intent2, 2);


            return null;
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if(requestCode==1) {
            Log.e("Data",data.toString());
            String RD_SERVICE_INFO = data.getStringExtra("RD_SERVICE_INFO");
            String DEVICE_INFO = data.getStringExtra("DEVICE_INFO");
            Log.e("RD_SERVICE_INFO", RD_SERVICE_INFO);
            Log.e("DEVICE_INFO", DEVICE_INFO);

            String xml = DEVICE_INFO;
            //InputStream xml= new ByteArrayInputStream(PID_DATA.getBytes(StandardCharsets.UTF_8));
            try {
                JSONObject json = XML.toJSONObject(xml); // converts xml to json
                //String jsonString = json.toString(4); // json pretty print
                //System.out.println(jsonString);

                JSONObject jsonObject=new JSONObject(json.toString());
                Log.e("1",json.toString());
                JSONObject jsonObjectDeviceInfo=new JSONObject(jsonObject.getString("DeviceInfo").toString());
                Log.e("2",jsonObjectDeviceInfo.toString());

                mc=jsonObjectDeviceInfo.getString("mc");

            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        else if(requestCode==2)
        {
            String PID_DATA = data.getStringExtra("PID_DATA");
            Log.e("PID_DATA",PID_DATA);

            //edtLog.setText(PID_DATA);
            String xml=PID_DATA;
            //InputStream xml= new ByteArrayInputStream(PID_DATA.getBytes(StandardCharsets.UTF_8));
            try {
                JSONObject json = XML.toJSONObject(xml); // converts xml to json
                //String jsonString = json.toString(4); // json pretty print
                //System.out.println(jsonString);
                //edtLog.setText(json.toString());
                JSONObject jsonObject=new JSONObject(json.toString());
                Log.e("1",json.toString());
                _pidData = json.getJSONObject("PidData")
                        .getJSONObject("Data")
                        .getString("content");

                _ci=json.getJSONObject("PidData")
                        .getJSONObject("Skey")
                        .getString("ci");

                _dc=json.getJSONObject("PidData")
                        .getJSONObject("DeviceInfo")
                        .getString("dc");

                _dpId=json.getJSONObject("PidData")
                        .getJSONObject("DeviceInfo")
                        .getString("dpId");

                _errCode=json.getJSONObject("PidData")
                        .getJSONObject("Resp")
                        .getString("errCode");

                _errInfo=json.getJSONObject("PidData")
                        .getJSONObject("Resp")
                        .getString("errInfo");

                _fCount=json.getJSONObject("PidData")
                        .getJSONObject("Resp")
                        .getString("fCount");

                _fType=json.getJSONObject("PidData")
                        .getJSONObject("Resp")
                        .getString("fType");

                _hmac=json.getJSONObject("PidData")
                        .getString("Hmac");

                _iCount=json.getJSONObject("PidData")
                        .getJSONObject("Resp")
                        .getString("iCount");

                _mc=json.getJSONObject("PidData")
                        .getJSONObject("DeviceInfo")
                        .getString("mc");
                _mi=json.getJSONObject("PidData")
                        .getJSONObject("DeviceInfo")
                        .getString("mi");

                _nmPoints=json.getJSONObject("PidData")
                        .getJSONObject("Resp")
                        .getString("nmPoints");

                _pCount=json.getJSONObject("PidData")
                        .getJSONObject("Resp")
                        .getString("pCount");

                _pType=json.getJSONObject("PidData")
                        .getJSONObject("Resp")
                        .getString("pType");

                _qScore=json.getJSONObject("PidData")
                        .getJSONObject("Resp")
                        .getString("qScore");

                _rdsID=json.getJSONObject("PidData")
                        .getJSONObject("DeviceInfo")
                        .getString("rdsId");

                _rdsVer=json.getJSONObject("PidData")
                        .getJSONObject("DeviceInfo")
                        .getString("rdsVer");

                _sessionKey=json.getJSONObject("PidData")
                        .getJSONObject("Skey")
                        .getString("content");






                JSONObject jsonObjectPidData=new JSONObject(jsonObject.getString("PidData").toString());
                Log.e("2",jsonObjectPidData.toString());
                JSONObject jsonObjectData=new JSONObject(jsonObjectPidData.getString("Data").toString());
                Log.e("3",jsonObjectData.toString());
                String xcontent=jsonObjectData.getString("content").toString();
                Log.e("4",xcontent.toString());

                JSONObject jsonObjectSKey=new JSONObject(jsonObjectPidData.getString("Skey").toString());
                Log.e("5",jsonObjectSKey.toString());
                String Skey=jsonObjectSKey.getString("content");
                String CI=jsonObjectSKey.getString("ci");

                String HMac=jsonObjectPidData.getString("Hmac");
                Log.e("6",HMac);

                JSONObject jsonObjectDevInfo=new JSONObject(jsonObjectPidData.getString("DeviceInfo").toString());
                Log.e("7",jsonObjectDevInfo.toString());

                String dc,dpId,mc,mi,rdsId,rdsVer,srno;

                Log.e("PIDDATA::",_pidData);
                Log.e("CI::",_ci);
                Log.e("DC::",_dc);
                Log.e("DPID::",_dpId);
                Log.e("ERRCODE::",_errCode);
                Log.e("ERRINFO::",_errInfo);
                Log.e("FCOUNT::",_fCount);
                Log.e("FTYPE::",_fType);
                Log.e("HMAC::",_hmac);
                Log.e("ICOUNT::",_iCount);
                Log.e("MC::",_mc);
                Log.e("MI::",_mi);
                Log.e("NMPOINTS::",_nmPoints);
                Log.e("PCOUNT::",_pCount);
                Log.e("PTYPE::",_pType);
                Log.e("QSCORE::",_qScore);
                Log.e("RDSID::",_rdsID);
                Log.e("RDSVERSION::",_rdsVer);
                Log.e("SKEY::",_sessionKey);

                dc=jsonObjectDevInfo.getString("dc");
                dpId=jsonObjectDevInfo.getString("dpId");
                mc=jsonObjectDevInfo.getString("mc");
                mi=jsonObjectDevInfo.getString("mi");
                rdsId=jsonObjectDevInfo.getString("rdsId");
                rdsVer=jsonObjectDevInfo.getString("rdsVer");

                JSONObject jsonAdInfo=new JSONObject(jsonObjectDevInfo.getString("additional_info"));

//                String mysrNo=jsonAdInfo.getString()

                Log.e("ADDINFO",jsonAdInfo.toString());
                JSONArray jArray = new JSONArray(jsonAdInfo.getString("Param"));
                srno = jArray.getJSONObject(0).getString("value");



                JSONObject jsonObjectResp=new JSONObject(jsonObjectPidData.getString("Resp").toString());
                Log.e("8",jsonObjectResp.toString());

                String _errorcode,_errInfo,_fCount,_fType,_iCount,_iType,_nmPoints,_pCount,_pType,_qScore;
                _errorcode=jsonObjectResp.getString("errCode");
                _errInfo=jsonObjectResp.getString("errInfo");
                _fCount=jsonObjectResp.getString("fCount");
                _fType=jsonObjectResp.getString("fType");
                _iCount=jsonObjectResp.getString("iCount");
                _iType=jsonObjectResp.getString("iType");
                _nmPoints=jsonObjectResp.getString("nmPoints");
                _pType=jsonObjectResp.getString("pType");
                _pCount=jsonObjectResp.getString("pCount");
                _qScore=jsonObjectResp.getString("qScore");


                userid=userid;
                aadhaarNumber="486319928165";
                BankName="Indian bank erstwhile Allahabad Bankk";
                nationalBankIdentificationNumber="608314";
                deviceSRNO=srno;
                transactionType="BE";
                transactionAmount="100";
                latitude="13.1072";
                longitude="80.1312";
                ipAddress="103.98.63.4";

                errCode=_errorcode;
                errInfo=_errInfo;
                fCount=_fCount;
                fType=_fType;
                iCount=_iCount;
                iType=_iType;
                pCount=_pCount;
                pType=_pType;
                nmPoints=_nmPoints;
                qScore=_qScore;

                dpID=_dpId;
                rdsID=rdsId;
                rdsVer=_rdsVer;
                dc=_dc;
                mi=_mi;
                ci=CI;
                sessionKey=Skey;
                PidDatatype="X";
                Piddata=xcontent;
                hmac=HMac;


//                new InitAEPS().execute();


            } catch(JSONException je) {
                System.out.println(je.toString());
            }


        }


    }

}