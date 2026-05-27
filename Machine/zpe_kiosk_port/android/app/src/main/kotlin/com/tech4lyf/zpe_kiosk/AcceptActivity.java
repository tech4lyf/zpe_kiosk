package com.tech4lyf.zpe_kiosk;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.hardware.usb.UsbManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.ftdi.j2xx.D2xxManager;
import com.ftdi.j2xx.FT_Device;

import java.lang.ref.WeakReference;
import java.util.Map;

import device.itl.sspcoms.BarCodeReader;
import device.itl.sspcoms.DeviceEvent;
import device.itl.sspcoms.ItlCurrency;
import device.itl.sspcoms.SSPDevice;
import device.itl.sspcoms.SSPDeviceType;
import io.flutter.plugin.common.MethodChannel;

public class AcceptActivity extends AppCompatActivity {

    private  D2xxManager ftD2xx = null;
    private static ITLDeviceCom deviceCom;

    private static SSPDevice sspDevice = null;
     static AcceptActivity mainActivity;
     MainActivity mActivity;
    private static FT_Device ftDev = null;

    Button btnSend;
    Button btnCancel;
     static double dec;
     static int amtins=0;
    static int up500=0;
    static int up200=0;
    static int up100=0;
    static int upTot=0;
     static int printAmt=0;
    private static UsbService usbService;
    private MyHandler mHandler;
     static TextView tvHundred;
    static TextView tvTwoHundred;
    static TextView tvFiveHundred;
    static TextView tvTwoThousand;
    TextView tvDepAmount;
     static TextView tvInsAmount;
     static double txnAmt=0;

    static Button btnDep;

    static int acTot=0;
    static  int lAmt =0;




//    void getSP()
//    {
//        String SHARED_PREFS_NAME = "flutter_shared_prefs";
//        Map<String, ?> allSharedPreferences = getSharedPreferences(
//                getPackageName() + "_preferences", Context.MODE_PRIVATE).getAll();
//
//        for (Map.Entry<String, ?> entry : allSharedPreferences.entrySet()) {
//            System.out.println(entry.getKey() + ": " + entry.getValue().toString());
//        }
//
//        SharedPreferences sharedPreferences = getSharedPreferences(SHARED_PREFS_NAME, Context.MODE_PRIVATE);
//        acTot=sharedPreferences.getInt("lowerDen", 0); // false is the default value if "isLogin" is not found
//        Log.e("ACCEPTOR TOTAL:",""+acTot);
//    }


    class MyHandler extends Handler {
        private final WeakReference<AcceptActivity> mActivity;
        public long Hextonumber(String hexval)
        {
            Long number = 0l;
            try {
                hexval = "0x" + hexval;

//      String decimal="0x00000bb9";
                if (!hexval.isEmpty()) {

                    number = Long.decode(hexval);
                }
            }
            catch (Exception ex){ex.toString();}
//.......       System.out.println("String [" + hexval + "] = " + number);
            return number;
            //3001
        }
        public MyHandler(AcceptActivity activity) {
            mActivity = new WeakReference<>(activity);
        }


        @Override
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case UsbService.MESSAGE_FROM_SERIAL_PORT:
                    String data = (String) msg.obj;
                    // mActivity.get().display.append(data);
                    Log.e("Data Rcvd",(String)data);

                    long dec1 =Hextonumber(data);
                    dec=dec1;

                    Log.e("Conv",""+dec1);

                    if(dec==68)
                    {
                        Log.e("Note Detected","Hundred");
                        new Accept().execute();
                        amtins=amtins+100;
                        printAmt=printAmt+100;
                        int tmp=0;
                        int h=Integer.parseInt(tvHundred.getText().toString());
                        tmp=h+1;
                        tvHundred.setText(""+tmp);
                        up100=up100+1;
                        Log.e("UPDATE100",""+up100);
                        updateAmt(amtins);
                    }
                    else if(dec==72)
                    {
                        Log.e("Note Detected","Two Hundred");
                        new Accept().execute();
                        amtins=amtins+200;

                        printAmt=printAmt+200;
                        int tmp=0;
                        int h=Integer.parseInt(tvTwoHundred.getText().toString());
                        tmp=h+1;
                        tvTwoHundred.setText(""+tmp);

                        updateAmt(amtins);
                    }
                    else if(dec==69)
                    {
                        Log.e("Note Detected","Five Hundred");
                        new Accept().execute();
                        amtins=amtins+500;

                        printAmt=printAmt+500;
                        int tmp=0;
                        int h=Integer.parseInt(tvFiveHundred.getText().toString());
                        tmp=h+1;
                        tvFiveHundred.setText(""+tmp);
                        up500=up500+1;
                        Log.e("UPDATE500",""+up500);
                        updateAmt(amtins);
                    }

                    break;
                case UsbService.CTS_CHANGE:
                    Toast.makeText(mActivity.get(), "CTS_CHANGE", Toast.LENGTH_LONG).show();
                    break;
                case UsbService.DSR_CHANGE:
                    Toast.makeText(mActivity.get(), "DSR_CHANGE", Toast.LENGTH_LONG).show();
                    break;
            }
        }
    }

    static void updateAmt(double amt)
    {

        if(amt<100)
        {

//            amt=amt-10;
            txnAmt=amt;
            tvInsAmount.setText(""+amt);
            acTot= (int) Math.round(amt);
            btnDep.setText("Deposit ("+amt+")");
        }

        else if(amt<2000 && amt>=100)
        {

//            amt=amt-10;
            txnAmt=amt;
            tvInsAmount.setText(""+amt);
            acTot= (int) Math.round(amt);
            btnDep.setText("Deposit ("+amt+")");
        }
        else if(amt<=25000 && amt>=2000)
        {
//            double commission=(double)(amt/100)*1;
//            amt=amt-commission;
            txnAmt=amt;
            tvInsAmount.setText(""+amt);
            acTot= (int) Math.round(amt);
            btnDep.setText("Deposit ("+amt+")");

        }


    }
    private final ServiceConnection usbConnection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName arg0, IBinder arg1) {
            usbService = ((UsbService.UsbBinder) arg1).getService();
            usbService.setHandler(mHandler);
        }

        @Override
        public void onServiceDisconnected(ComponentName arg0) {
            usbService = null;
        }
    };

    @Override
    protected void onStart() {
        super.onStart();
        btnDep.setText("Cancel");
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_accept);
        Intent intent = getIntent();
        if(intent != null) {
            Bundle extras = intent.getExtras();
            if(extras != null) {
                lAmt = extras.getInt("lAmt",0); // Retrieve the value using the same key
                // Now you have the data
                Toast.makeText(this, "LAmount::"+lAmt, Toast.LENGTH_SHORT).show();

            }
        }
        tvHundred=(TextView)findViewById(R.id.tvHundredNotes);
        tvTwoHundred=(TextView)findViewById(R.id.tvTwoHundredNotes);
        tvFiveHundred=(TextView)findViewById(R.id.tvFiveHundredNotes);
        tvTwoThousand=(TextView)findViewById(R.id.tvTwoThousandNotes);

        tvDepAmount=(TextView)findViewById(R.id.tvAmounttoDep);
        tvInsAmount=(TextView)findViewById(R.id.tvAmountInserted);
        btnDep=(Button)findViewById(R.id.sendButton);
        mHandler = new MyHandler(this);


btnSend=findViewById(R.id.sendButton);
btnCancel=findViewById(R.id.btnCancel);
        mainActivity = this;
        mActivity= new MainActivity();

        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if(amtins==0){
                    finish();
                }else {
                    Intent resultIntent = new Intent();
                    resultIntent.putExtra("message", "" + amtins);
                    resultIntent.putExtra("up500", "" + up500);
                    resultIntent.putExtra("up200", "" + up200);
                    resultIntent.putExtra("up100", "" + up100);
                    int updateAc = lAmt - acTot;
                    resultIntent.putExtra("upTot", "" + updateAc);
                    setResult(Activity.RESULT_OK, resultIntent);

                    amtins = 0;
                    printAmt = 0;
                    txnAmt = 0;
                    up500 = 0;
                    up200 = 0;
                    up100 = 0;
                    finish();
                }
            }
        });

        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });



        try {
            ftD2xx = D2xxManager.getInstance(getApplicationContext());
            Log.e("Dev", "Device Found");
            Toast.makeText(getApplicationContext(), "Dev Found", Toast.LENGTH_SHORT).show();

        } catch (D2xxManager.D2xxException ex) {
            Log.e("SSP FTmanager", ex.toString());
        }



        openDevice();
        IntentFilter filter = new IntentFilter();
        filter.addAction(UsbManager.ACTION_USB_DEVICE_ATTACHED);
        filter.addAction(UsbManager.ACTION_USB_DEVICE_DETACHED);
        filter.setPriority(500);
        Log.e("hello", "hi");
        registerReceiver(mUsbReceiver, filter);
        Log.e("hello", "hi");
        deviceCom = new ITLDeviceCom();
        if (ftDev != null) {
//                    prgConnect.setVisibility(View.VISIBLE);
//                    txtConnect.setVisibility(View.VISIBLE);
//                    fab.setEnabled(false);
            deviceCom.setup(ftDev, 0, false, false, 0);
            deviceCom.start();
        } else {
            Toast.makeText(AcceptActivity.this, "No USB connection detected!", Toast.LENGTH_SHORT).show();
        }

        new GetCash().execute();



//        deviceCom.setup(ftDev, 0, false, false, 0);
//        deviceCom.start();

    }

    class GetCash extends AsyncTask<Void,Void,Void>
    {


        @Override
        protected Void doInBackground(Void... voids) {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            try {
//                    Thread.sleep(2000);
                // if UsbService was correctly binded, Send data
                Log.e("Data","Hi");
                byte[] inp = new byte[]{48};
                Log.d("msg", inp.toString());
                if (usbService != null) {
                    // if UsbService was correctly binded, Send data
                    usbService.write(inp);

                    usbService.write(inp);
                    Thread.sleep(50);
                    inp = new byte[]{2};
                    usbService.write(inp);
                    Thread.sleep(50);


                }



            } catch (Exception e) {
                e.printStackTrace();
            }

            return null;
        }


    }



    BroadcastReceiver mUsbReceiver = new BroadcastReceiver() {
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (UsbManager.ACTION_USB_DEVICE_ATTACHED.equals(action)) {
                // never come here(when attached, go to onNewIntent)
                Log.e("Dev","Opening...");
                openDevice();
            } else if (UsbManager.ACTION_USB_DEVICE_DETACHED.equals(action)) {
                Log.e("Dev","Closing...");
                closeDevice();
//                bvDisplay.setVisibility(View.INVISIBLE);
//                fab.setVisibility(View.VISIBLE);
//                fab.setEnabled(true);
            }
        }
    };

    private void openDevice() {

        Log.e("Dev","Opening Device");
        if (ftDev != null) {
            if (ftDev.isOpen()) {
                // if open and run thread is stopped, start thread
                SetConfig(9600, (byte) 8, (byte) 2, (byte) 0, (byte) 0);
                ftDev.purge((byte) (D2xxManager.FT_PURGE_TX | D2xxManager.FT_PURGE_RX));
                ftDev.restartInTask();
                return;


            }
        }

        int devCount = 0;

        if (ftD2xx != null) {
            // Get the connected USB FTDI devoces
            devCount = ftD2xx.createDeviceInfoList(this);
        } else {
            return;
        }

        D2xxManager.FtDeviceInfoListNode[] deviceList = new D2xxManager.FtDeviceInfoListNode[devCount];
        ftD2xx.getDeviceInfoList(devCount, deviceList);
        // none connected
        if (devCount <= 0) {
            return;
        }
        if (ftDev == null) {
            ftDev = ftD2xx.openByIndex(this, 0);
        } else {
            synchronized (ftDev) {
                ftDev = ftD2xx.openByIndex(this, 0);
            }
        }
        // run thread
        if (ftDev.isOpen()) {
            SetConfig(9600, (byte) 8, (byte) 2, (byte) 0, (byte) 0);
            ftDev.purge((byte) (D2xxManager.FT_PURGE_TX | D2xxManager.FT_PURGE_RX));
            ftDev.restartInTask();
        }
    }


    private  void closeDevice() {

        if (ftDev != null) {
            deviceCom.Stop();
            ftDev.close();
        }
    }

    public static void SetConfig(int baud, byte dataBits, byte stopBits, byte parity, byte flowControl) {
        if (!ftDev.isOpen()) {
            return;
        }

        // configure our port
        // reset to UART mode for 232 devices
        ftDev.setBitMode((byte) 0, D2xxManager.FT_BITMODE_RESET);
        ftDev.setBaudRate(baud);

        switch (dataBits) {
            case 7:
                dataBits = D2xxManager.FT_DATA_BITS_7;
                break;
            case 8:
                dataBits = D2xxManager.FT_DATA_BITS_8;
                break;
            default:
                dataBits = D2xxManager.FT_DATA_BITS_8;
                break;
        }

        switch (stopBits) {
            case 1:
                stopBits = D2xxManager.FT_STOP_BITS_1;
                break;
            case 2:
                stopBits = D2xxManager.FT_STOP_BITS_2;
                break;
            default:
                stopBits = D2xxManager.FT_STOP_BITS_1;
                break;
        }

        switch (parity) {
            case 0:
                parity = D2xxManager.FT_PARITY_NONE;
                break;
            case 1:
                parity = D2xxManager.FT_PARITY_ODD;
                break;
            case 2:
                parity = D2xxManager.FT_PARITY_EVEN;
                break;
            case 3:
                parity = D2xxManager.FT_PARITY_MARK;
                break;
            case 4:
                parity = D2xxManager.FT_PARITY_SPACE;
                break;
            default:
                parity = D2xxManager.FT_PARITY_NONE;
                break;
        }

        ftDev.setDataCharacteristics(dataBits, stopBits, parity);

        short flowCtrlSetting;
        switch (flowControl) {
            case 0:
                flowCtrlSetting = D2xxManager.FT_FLOW_NONE;
                break;
            case 1:
                flowCtrlSetting = D2xxManager.FT_FLOW_RTS_CTS;
                break;
            case 2:
                flowCtrlSetting = D2xxManager.FT_FLOW_DTR_DSR;
                break;
            case 3:
                flowCtrlSetting = D2xxManager.FT_FLOW_XON_XOFF;
                break;
            default:
                flowCtrlSetting = D2xxManager.FT_FLOW_NONE;
                break;
        }

        ftDev.setFlowControl(flowCtrlSetting, (byte) 0x0b, (byte) 0x0d);
    }

    public static void DeviceDisconnected(SSPDevice dev) {

//        eventValues[0] = "DISCONNECTED!!!";
//        eventValues[1] = "";
//        adapterEvents.notifyDataSetChanged();

        Toast.makeText(mainActivity.getApplicationContext(), "Device Disconnected!", Toast.LENGTH_SHORT).show();

    }
    public static void DisplayEvents(DeviceEvent ev) {

        switch (ev.event) {
            case CommunicationsFailure:

                break;
            case Ready:
                Log.e("Status","Ready");
                break;
            case BillRead:
                Log.e("Status","Reading");
                break;
            case BillEscrow:
                Log.e("Status","Bill Escrow");
                Log.e("Status",ev.currency + " " +String.format("%.2f", ev.value));
                break;
            case BillStacked:

                break;
            case BillReject:
                Log.e("Status","Bill Reject");
                break;
            case BillJammed:
                Log.e("Status","Bill Jammed");
                break;
            case BillFraud:
                Log.e("Status","Bill Fraus");
                Log.e("Status",ev.currency + " " +
                        String.format("%.2f", ev.value));
                break;
            case BillCredit:
                Log.e("Status","Bill Credit");
                Log.e("Status",ev.currency + " " +
                        String.format("%.2f", ev.value));
                checkAmt(ev.value);
                break;
            case Full:
                Log.e("Status","Cash Box full");
                break;
            case Initialising:

                break;
            case Disabled:
                Log.e("Status","Disabled");
                break;
            case SoftwareError:
                Log.e("Status","Software Error");
                break;
            case AllDisabled:
                Log.e("Status","All Channels Disabled");
                break;
            case CashboxRemoved:
                Log.e("Status","Cashbox Removed");
                break;
            case CashboxReplaced:
                Log.e("Status","Cashbox Replaced");
                break;
            case NotePathOpen:
                Log.e("Status","Note path Open");
                break;
            case BarCodeTicketEscrow:
                Log.e("Status","Barcode Ticket Escrow");
                break;
            case BarCodeTicketStacked:
                Log.e("Status","bar ticket Stacked");
                break;
        }
//        adapterEvents.notifyDataSetChanged();
    }

    static void checkAmt(double amt)
    {
        dec=amt;
        Log.e("Amount came",""+amt);
        if(dec==100.00)
        {
            Log.e("Note Detected","Hundred");
            new Accept().execute();
            amtins=amtins+100;
            printAmt=printAmt+100;
            int tmp=0;
            int h=Integer.parseInt(tvHundred.getText().toString());
            tmp=h+1;
            tvHundred.setText(""+tmp);
            up100=up100+1;
            Log.e("UPDATE100",""+up100);
            updateAmt(amtins);
        }
        else if(dec==200.00)
        {
            Log.e("Note Detected","Two Hundred");
            new Accept().execute();
            amtins=amtins+200;

            printAmt=printAmt+200;
            int tmp=0;
            int h=Integer.parseInt(tvTwoHundred.getText().toString());
            tmp=h+1;
            tvTwoHundred.setText(""+tmp);
            up200=up200+1;
            Log.e("UPDATE200",""+up200);
            updateAmt(amtins);
        }
        else if(dec==500.00)
        {
            Log.e("Note Detected","Five Hundred");
            new Accept().execute();
            amtins=amtins+500;

            printAmt=printAmt+500;
            int tmp=0;
            int h=Integer.parseInt(tvFiveHundred.getText().toString());
            tmp=h+1;
            tvFiveHundred.setText(""+tmp);
            up500=up500+1;
            Log.e("UPDATE500",""+up500);
            updateAmt(amtins);
        }
//        else if(dec==2000.00)
//        {
//            Log.e("Note Detected","Two Thousand");
//            new Accept().execute();
//            amtins=amtins+2000;
//
//            printAmt=printAmt+2000;
//            int tmp=0;
//            int h=Integer.parseInt(tvTwoThousand.getText().toString());
//            tmp=h+1;
//            tvTwoThousand.setText(""+tmp);
//            updateAmt(amtins);
//        }
//        else if(dec==10.00)
//        {
//            Log.e("Note Detected","TEN");
//            Log.e("Note Detected","Hundred");
//            new Accept().execute();
//            amtins=amtins+100;
//            printAmt=printAmt+100;
//            int tmp=0;
//            int h=Integer.parseInt(tvHundred.getText().toString());
//            tmp=h+1;
//            tvHundred.setText(""+tmp);
//            updateAmt(amtins);
//        }
//        else if(dec==20.00 || dec==50.00)
//        {
//
//        }
    }

    public static void DisplaySetUp(SSPDevice dev)
    {

        sspDevice = dev;
//        fab.setVisibility(View.INVISIBLE);
//        fab.setVisibility(View.INVISIBLE);
//        prgConnect.setVisibility(View.INVISIBLE);
//        txtConnect.setVisibility(View.INVISIBLE);
//        bvDisplay.setVisibility(View.VISIBLE);

        // check for type comapable
        if(dev.type != SSPDeviceType.BillValidator){
//            AlertDialog.Builder builder = new AlertDialog.Builder();
//            // 2. Chain together various setter methods to set the dialog characteristics
//            builder.setMessage("Connected device is not BNV (" + dev.type.toString() + ")")
//                    .setTitle("BNV");
//            builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
//                @Override
//                public void onClick(DialogInterface dialog, int which) {
//
//                }
//            });
//
//            // 3. Get the AlertDialog from create()
//            AlertDialog dialog = builder.create();
//
//            // 4. Show the dialog
//            dialog.show();// show error
//            return;

        }

        //downloadFileSelect.setEnabled(true);

        /* device details  */
//        txtFirmware.append(" " + dev.firmwareVersion);
//        txtDevice.append(" " + dev.headerType.toString());
//        txtSerial.append(" " + String.valueOf(dev.serialNumber));
//        txtDataset.append(dev.datasetVersion);

        Log.e("Dev",dev.firmwareVersion+"\n"+dev.headerType.toString()+"\n"+String.valueOf(dev.serialNumber)+"\n"+dev.datasetVersion);

        /* display the channel info */
        //channelValues.clear();
        for (ItlCurrency itlCurrency : dev.currency) {
            String v = itlCurrency.country + " " + String.format("%.2f", itlCurrency.realvalue);
            Log.e("Channel Values",v+";");
            //channelValues.add(v);
        }

        //adapterChannels.notifyDataSetChanged();


        // if device has barcode hardware
        if (dev.barCodeReader.hardWareConfig != SSPDevice.BarCodeStatus.None) {
            // send new configuration
            BarCodeReader cfg = new BarCodeReader();
            cfg.barcodeReadEnabled = true;
            cfg.billReadEnabled = true;
            cfg.numberOfCharacters = 18;
            cfg.format = SSPDevice.BarCodeFormat.Interleaved2of5;
            cfg.enabledConfig = SSPDevice.BarCodeStatus.Both;
            deviceCom.SetBarcocdeConfig(cfg);
        }
    }

    static class Accept extends AsyncTask<Void,Void,Void>
    {

        @Override
        protected Void doInBackground(Void... voids) {

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            try {
//                    Thread.sleep(2000);
                // if UsbService was correctly binded, Send data
                Log.e("Data", "Hi");
                byte[] inp = new byte[]{48};
                Log.d("msg", inp.toString());
                if (usbService != null) {
                    Thread.sleep(50);
                    inp = new byte[]{2};
                    usbService.write(inp);

                }

            }
            catch (Exception ex)
            {
                ex.printStackTrace();
            }

            return null;
        }
    }

    @Override
    protected void onDestroy() {
        Log.e("CLOSING","DEVICE");
        closeDevice();
        this.unregisterReceiver(mUsbReceiver);
        super.onDestroy();
    }





}