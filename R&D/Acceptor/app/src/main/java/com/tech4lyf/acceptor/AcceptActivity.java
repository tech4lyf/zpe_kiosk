package com.tech4lyf.acceptor;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.ftdi.j2xx.D2xxManager;
import com.ftdi.j2xx.FT_Device;

import device.itl.sspcoms.BarCodeReader;
import device.itl.sspcoms.DeviceEvent;
import device.itl.sspcoms.ItlCurrency;
import device.itl.sspcoms.SSPDevice;
import device.itl.sspcoms.SSPDeviceType;

public class AcceptActivity extends AppCompatActivity {

    private static D2xxManager ftD2xx = null;
    private static ITLDeviceCom deviceCom;

    private static SSPDevice sspDevice = null;
    static AcceptActivity mainActivity;
    private static FT_Device ftDev = null;

    Button btnClose,btnOpen;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_accept);

        btnClose=findViewById(R.id.btnClose);
        btnOpen=findViewById(R.id.btnOpen);

        btnClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                closeDevice();
            }
        });

        mainActivity = this;
        btnOpen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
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
            }
        });


//        deviceCom.setup(ftDev, 0, false, false, 0);
//        deviceCom.start();

    }

    BroadcastReceiver mUsbReceiver = new BroadcastReceiver() {
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (UsbManager.ACTION_USB_DEVICE_ATTACHED.equals(action)) {
                // never come here(when attached, go to onNewIntent)
                Log.e("Dev","Opening...");
                openDevice();
            } else if (UsbManager.ACTION_USB_DEVICE_DETACHED.equals(action)) {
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


    private static void closeDevice() {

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
//                checkAmt(ev.value);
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

}