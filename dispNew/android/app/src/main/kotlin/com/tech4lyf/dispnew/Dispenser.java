package com.tech4lyf.dispnew;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class Dispenser{
    public void dispense(String damt){

        int amt1 = Integer.parseInt(damt);

        int upp_denomination = 500; // Example value for upperDenomination
        int low_denomination = 100; // Example value for lowerDenomination

        int num2 = amt1 / upp_denomination;
        int upcount1 = num2 / 10;
        int upcount2 = num2 % 10;
        int num3 = (amt1 % upp_denomination) / low_denomination;

        Map<String, Object> data = new HashMap<>();
        data.put("cmd", "count");
        data.put("data", String.valueOf(num2 + num3));

        JSONObject jsonObject = new JSONObject(data);
        String msg = jsonObject.toString();

        // Simulate _sendMessage(msg);
//        sendMessage(msg);

        System.out.println("NUM2: " + num2);
        System.out.println("NUM3: " + num3);

        int numberOfUpperNotes = 50; // Example value
        int numberOfLowerNotes = 100; // Example value

        int updateUC = numberOfUpperNotes - num2;
        int updateLC = numberOfLowerNotes - num3;
        System.out.println("UUC: " + updateUC + " || ULC: " + updateLC);

        int lowcount1 = num3 / 10;
        int lowcount2 = num3 % 10;

        int checksum = (48 + upcount1) ^ (48 + upcount2) ^ (48 + lowcount1) ^ (48 + lowcount2) ^ 3;

        System.out.println("Checksum: " + checksum); // Use the calculated checksum value

        byte[] inp = new byte[]{
                4,
                80,
                2,
                86,
                (byte) (48 + upcount1),
                (byte) (48 + upcount2),
                (byte) (48 + lowcount1),
                (byte) (48 + lowcount2),
                3,
                (byte) checksum
        };

        System.out.println("Byte Array: ");
        for (byte b : inp) {
            System.out.print(b + " ");
        }
    }
}