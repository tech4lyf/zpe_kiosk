package com.tech4lyf.zpe_kiosk;

import android.app.Activity;
import android.content.Context;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbManager;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class RelayManager {

    Context context;

    RelayManager(Context context)
    {
        this.context=context;
    }

    UsbDevice[] UsbRelayModules = null;

    private UsbDevice[] getUsbRelaysArray() {
        List<UsbDevice> relays = null;
        UsbManager manager = (UsbManager) context.getSystemService(Context.USB_SERVICE);
        if (manager == null)
            return null;
        HashMap<String, UsbDevice> deviceList = manager.getDeviceList();
        Iterator<UsbDevice> deviceIterator = deviceList.values().iterator();

        while (deviceIterator.hasNext()) {
            UsbDevice device = deviceIterator.next();
            if (relays == null)
                relays = new ArrayList<>();
            if (device.getVendorId() == 0x16C0 && device.getProductId() == 0x05DF)
                relays.add(device);
        }

        if (relays == null || relays.size() == 0)
            return null;
        else
            return relays.toArray(new UsbDevice[relays.size()]);
    }


    public void refreshUsbPorts(){
        if (UsbRelayModules != null)
            UsbRelayModules = null;

        try {
            UsbRelayModules = getUsbRelaysArray();
            if ((UsbRelayModules != null))
            {
                List<String> relaysList = new ArrayList<>();
                for (UsbDevice usbHidDev:UsbRelayModules) {
                    relaysList.add(String.valueOf(usbHidDev.getDeviceId()));
                }
                ArrayAdapter<String> adapter = new ArrayAdapter<String>(context, android.R.layout.simple_spinner_dropdown_item, relaysList);
//                spRelayModules.setAdapter(adapter);
//                if (adapter.getCount() > 0) {
//                    spRelayModules.setSelection(0);
////                    swRelay1.setEnabled(true);
////                    swRelay2.setEnabled(true);
//                }
            }
        } catch (Exception e) {
            Log.e("ERROR::",e.toString());
        }

        if (UsbRelayModules == null || UsbRelayModules.length == 0)
        {
            ArrayAdapter<String> adapter = new ArrayAdapter<>(context, android.R.layout.simple_spinner_dropdown_item, new String[]{"None"});
//            spRelayModules.setAdapter(adapter);
//            swRelay1.setEnabled(false);
//            swRelay2.setEnabled(false);
        }
    }

    public void turnOnOffRelay(boolean onOff, Activity activity) {
        try {

            UsbDevice device=UsbRelayModules[0];
            UsbManager manager = (UsbManager) activity.getSystemService(Context.USB_SERVICE);
            UsbDeviceConnection connection = manager.openDevice(device);
            if (connection == null || !connection.claimInterface(device.getInterface(0), true)) {
                Log.e("ERROR","No connection to this device!");
                return;
            }
            byte[] data = new byte[8];
            Arrays.fill(data, (byte) 0);
            data[0] = onOff ? (byte) (255) : (byte) (253);
            data[1] = (byte) 1;
            sendCommand(data, 0, data.length, 20, connection, device.getInterface(0).getEndpoint(0));
        }
        catch (Exception e){
            Log.e("Error::", e.toString());
        }
    }

    public void sendCommand(byte[] data, int offset, int size, int timeout, UsbDeviceConnection connection, UsbEndpoint endPoint) {
        if (offset != 0) {
            data = Arrays.copyOfRange(data, offset, size);
        }
        if (endPoint == null) {
            Log.e("ERROR","command not executed!");
        } else {
            connection.controlTransfer(0x21, 0x09, 0x0300, 0x00, data, size, timeout);
        }
    }



}
