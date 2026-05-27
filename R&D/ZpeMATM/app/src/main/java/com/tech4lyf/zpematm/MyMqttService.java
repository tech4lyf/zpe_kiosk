package com.tech4lyf.zpematm;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import org.eclipse.paho.android.service.MqttAndroidClient;
import org.eclipse.paho.client.mqttv3.IMqttActionListener;
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.IMqttMessageListener;
import org.eclipse.paho.client.mqttv3.IMqttToken;
import org.eclipse.paho.client.mqttv3.MqttCallbackExtended;
import org.eclipse.paho.client.mqttv3.MqttMessage;

public class MyMqttService extends Service {

    private static final String TAG = "MyMqttService";

    // MQTT server details
    private static final String BROKER_URI = "tcp://mqtt.eclipse.org:1883";
    private static final String CLIENT_ID = "android-client";
    private static final String SUBSCRIPTION_TOPIC = "your/topic";

    private MqttAndroidClient mqttAndroidClient;

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        connectToMqttBroker();
        return START_STICKY;
    }

    private void connectToMqttBroker() {
        mqttAndroidClient = new MqttAndroidClient(getApplicationContext(), BROKER_URI, CLIENT_ID);

        mqttAndroidClient.setCallback(new MqttCallbackExtended() {
            @Override
            public void connectComplete(boolean reconnect, String serverURI) {
                if (reconnect) {
                    Log.d(TAG, "Reconnected to MQTT broker: " + serverURI);
                    // Re-subscribe to topics if needed
                    subscribeToTopic();
                } else {
                    Log.d(TAG, "Connected to MQTT broker: " + serverURI);
                }
            }

            @Override
            public void connectionLost(Throwable cause) {
                Log.e(TAG, "Connection to MQTT broker lost: " + cause.getMessage());
                // Handle reconnection if needed
            }

            @Override
            public void messageArrived(String topic, MqttMessage message) throws Exception {
                Log.d(TAG, "Message received: " + new String(message.getPayload()));
                // Handle received message
            }

            @Override
            public void deliveryComplete(IMqttDeliveryToken token) {
                // Not used in this example
            }
        });

        try {
            mqttAndroidClient.connect(null, new IMqttActionListener() {
                @Override
                public void onSuccess(IMqttToken asyncActionToken) {
                    Log.d(TAG, "Connected to MQTT broker");
                    subscribeToTopic();
                }

                @Override
                public void onFailure(IMqttToken asyncActionToken, Throwable exception) {
                    Log.e(TAG, "Failed to connect to MQTT broker: " + exception.getMessage());
                    // Handle connection failure
                }
            });
        } catch (Exception ex) {
            Log.e(TAG, "Exception while connecting to MQTT broker: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void subscribeToTopic() {
        try {
            mqttAndroidClient.subscribe(SUBSCRIPTION_TOPIC, 0, new IMqttMessageListener() {
                @Override
                public void messageArrived(String topic, MqttMessage message) throws Exception {
                    Log.d(TAG, "Message received: " + new String(message.getPayload()));
                    // Handle received message
                }
            });
            Log.d(TAG, "Subscribed to topic: " + SUBSCRIPTION_TOPIC);
        } catch (Exception ex) {
            Log.e(TAG, "Exception while subscribing to topic: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (mqttAndroidClient != null && mqttAndroidClient.isConnected()) {
            try {
                mqttAndroidClient.disconnect();
                Log.d(TAG, "Disconnected from MQTT broker");
            } catch (Exception ex) {
                Log.e(TAG, "Exception while disconnecting from MQTT broker: " + ex.getMessage());
                ex.printStackTrace();
            }
        }
    }
}
