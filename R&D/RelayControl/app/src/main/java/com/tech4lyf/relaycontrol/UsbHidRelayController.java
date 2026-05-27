package com.tech4lyf.relaycontrol;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.hardware.usb.UsbConstants;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import android.util.Log;

import java.util.HashMap;

public class UsbHidRelayController {
    Context context;
    private static final String ACTION_USB_PERMISSION = "com.example.USB_PERMISSION";
    private PendingIntent permissionIntent;



    private static final int TIMEOUT = 1000; // Timeout in milliseconds

    private UsbManager usbManager;
    private UsbDevice usbDevice;
    private UsbDeviceConnection connection;
    private UsbInterface usbInterface;
    private UsbEndpoint endpointIn;
    private UsbEndpoint endpointOut;

    public UsbHidRelayController(Context context) {
        usbManager = (UsbManager) context.getSystemService(Context.USB_SERVICE);
        this.context=context;
    }

    public void connectToDevice() {
        // Find the USB device
        HashMap<String, UsbDevice> deviceList = usbManager.getDeviceList();
        for (UsbDevice device : deviceList.values()) {
            // Check if the device matches your HID relay switch
            Log.e("DEVICES::",""+device.getDeviceId());
//            if (/* Your device identification logic */) {
//                usbDevice = device;
//                break;
//            }
        }

        if (usbDevice == null) {
            // Device not found or permission denied
            return;
        }


// Inside your constructor or initialization method
        permissionIntent = PendingIntent.getBroadcast(context, 0, new Intent(ACTION_USB_PERMISSION), 0);


        // Request permission to communicate with the device
        usbManager.requestPermission(usbDevice, permissionIntent);

        // Establish connection
        connection = usbManager.openDevice(usbDevice);
        if (connection != null) {
            // Find the HID interface and endpoints
            for (int i = 0; i < usbDevice.getInterfaceCount(); i++) {
                usbInterface = usbDevice.getInterface(i);
                if (usbInterface.getInterfaceClass() == UsbConstants.USB_CLASS_HID) {
                    for (int j = 0; j < usbInterface.getEndpointCount(); j++) {
                        UsbEndpoint endpoint = usbInterface.getEndpoint(j);
                        if (endpoint.getType() == UsbConstants.USB_ENDPOINT_XFER_INT) {
                            if (endpoint.getDirection() == UsbConstants.USB_DIR_IN) {
                                endpointIn = endpoint;
                            } else if (endpoint.getDirection() == UsbConstants.USB_DIR_OUT) {
                                endpointOut = endpoint;
                            }
                        }
                    }
                }
            }

            // Open the interface and claim it
            connection.claimInterface(usbInterface, true);
        }
    }

    public void sendCommand(byte[] command) {
        if (connection != null && endpointOut != null) {
            // Send the command to the device
            connection.bulkTransfer(endpointOut, command, command.length, TIMEOUT);
        }
    }

    public void disconnectFromDevice() {
        if (connection != null) {
            // Release interface and close connection
            connection.releaseInterface(usbInterface);
            connection.close();
            connection = null;
        }
    }
}
