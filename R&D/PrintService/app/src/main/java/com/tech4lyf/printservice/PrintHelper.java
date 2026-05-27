package com.tech4lyf.printservice;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import wangpos.sdk4.libbasebinder.Printer;
import wangpos.sdk4.libbasebinder.Printer.Align;

public class PrintHelper {

    String TAG="WISEPRINT";
    private Printer mPrinter;
    private boolean isRunning = false;

    private int command = 0; // 0 初始化 1 打印 2 获取状态 3 断开
    private boolean bloop = false;

    String rId;
    String txnId;
    String txnAmt;
    String txnType;
    String balance;
    boolean isWalTxn=false;
    Context context;

    PrintHelper(String rId, String txnId, String txnAmt,boolean isWalTxn, String txnType,String balance,Context context){
        this.rId=rId;
        this.txnId=txnId;
        this.txnAmt=txnAmt;
        this.txnType=txnType;
        this.balance=balance;
        this.isWalTxn=isWalTxn;
        this.context=context;

        new Thread(){
            @Override
            public void run() {
                mPrinter = new Printer(context);
                Log.e(TAG,"PRINTER INIT");

                try {
                    mPrinter.setPrintType(0);
                    print();

                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }.start();
    }

    void print(){
        command = 1;
        if (isRunning == false){
            new PrintThread().start();
//            tv_info.setText("");
        }else{
            Log.e(TAG,"is Running"+"\n");
        }
    }

    public class PrintThread extends Thread {
        @Override
        public void run () {
            isRunning = true;
            do {
                switch (command){
                    case 0:
                        initConnection();
                        break;
                    case 1:
                        blueToothPrint(rId,txnId,txnAmt,txnType);
                        break;
                    case 2:
//                        CheckBTStatus();
                        break;
                    case 3:
//                        disConnectionBT();
                        break;
                    default:

                        break;
                }
            } while (bloop);
            isRunning = false;
        }
    }

    Handler mHandler = new Handler(){
        @Override
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            switch (msg.what){
                case 1:
                    ResultInfo msgInfo = (ResultInfo) msg.obj;
                    String result = msgInfo.type +" "+msgInfo.context +"\n"+
                            msgInfo.type+" return code " + msgInfo.code +"\n";
//                    tv_info.append(result);
                    Log.e(TAG,result);
                    break;
                case 10:

                    break;
            }


        }
    };
    private void initConnection(){
        int result = -1;
        try {
            result = mPrinter.printInit();
            Log.v(TAG, "init Print result:" + result);
            ResultInfo msgInfo = new ResultInfo();
            msgInfo.code = result;
            if(result == 0){
                msgInfo.context = "Success";
                msgInfo.type = "Connection Print";
            }else{
                msgInfo.context = "Failed";
                msgInfo.type = "Connection Print";
            }
            Message msg = new Message();
            msg.what = 1;
            msg.obj = msgInfo;
            mHandler.sendMessage(msg);
            mPrinter.clearPrintDataCache();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }


    private void blueToothPrint(String rId,String txnId,String txnAmt,String txnType){
        int result = -1;
        try {
            // Print Image (such as logo)
            testPrintImageBase(result);
            // Print text
            testPrintString(result,rId,txnType,txnId,txnAmt);
            // print bar_Code
//            result = mPrinter.printBarCodeBase("1234567890abcdefg", Printer.BarcodeType.CODE_128, Printer.BarcodeWidth.LARGE, 50, 20);
            //print QR_Code
//            result = mPrinter.printQRCode("http://www.wangpos.com",200,Align.CENTER);
            //laguage print
//            testPrintLaguage(result);
            //print end reserve height
            result = mPrinter.printPaper(100);
            ResultInfo msgInfo = new ResultInfo();
            msgInfo.code = result;
            if(result == 0){
                msgInfo.context = "Printing...";
                msgInfo.type = "Print content";
            }else{
                msgInfo.context = "Function Call failed";
                msgInfo.type = "Print content";
            }
            Message msg = new Message();
            msg.what = 1;
            msg.obj = msgInfo;
            mHandler.sendMessage(msg);
//            disConnectionBT();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    private void testPrintImageBase(int result){
        try {
            int resId = context.getResources().getIdentifier("zicon", "drawable", context.getPackageName());
            Bitmap bitmap = BitmapFactory.decodeResource(context.getResources(), resId);
            result = mPrinter.printImageBase(bitmap, 300, 300, Align.CENTER, 0);
            bitmap.recycle();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    private void testPrintImage(int result){
        try {
            InputStream inputStream = context.getAssets().open("zicon.jpg");
            Bitmap bitmap =  BitmapFactory.decodeStream(inputStream);
            result = mPrinter.printImage(bitmap, 384, Align.CENTER);
            bitmap.recycle();
        }catch (IOException e){
            e.printStackTrace();
        }catch (RemoteException ex){
            ex.printStackTrace();
        }
    }
    private void testPrintString(int result,String retailerId, String txnType,String txnID, String txnAmt){
        try {
            //default content print
            result = mPrinter.printString("ATM Transaction", 25, Align.CENTER, true, false);
            result = mPrinter.printString(rId, 25, Align.CENTER, true, false);

            result = mPrinter.printString("  ", 30, Align.CENTER, false,false);
            result = mPrinter.printString("--------------------------------------------", 30, Align.CENTER, false, false);
            result = mPrinter.printString("Shop Name: "+retailerId, 25, Align.LEFT, false, false);
            LocalDateTime now = LocalDateTime.now();

            // Define the custom date-time format
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yy/M/dd H:mm");

            // Format the current date and time
            String formattedDateTime = now.format(formatter);
            result = mPrinter.printString("Payment Time: "+formattedDateTime, 25, Align.LEFT, false, false);
            result = mPrinter.printString("--------------------------------------------", 30, Align.CENTER, false, false);
            result = mPrinter.printString("Transaction type :"+txnType, 25, Align.LEFT, false, false);
            result = mPrinter.printString("Transaction ID:"+txnID, 25, Align.LEFT, false,false);
            result = mPrinter.printString("Transaction Amount:"+txnAmt, 25, Align.LEFT, false,false);
            if(isWalTxn==true) {
                result = mPrinter.printString("Wallet Balance:" + balance, 25, Align.LEFT, false, false);
            }

        } catch (RemoteException e){
            e.printStackTrace();
        }

    }






}
