package com.example.touzpe.web_service.model;

import java.io.Serializable;
import java.util.List;

public class My_rewords_responseModel implements Serializable {


    private String status_dec;
    private boolean status;
    private String reward_title;
    private String reward_date;
    private String reward_details;
    private boolean isreadornot;
    private String reward_amount;
    private String trans_id;


    public String getStatus_dec() {
        return getStatus_dec();
    }

    public String getReward_details() {
        return reward_details;
    }

    public String getReward_title() {
        return reward_title;
    }
    public String getTransaction_ID() {
        return trans_id;
    }

    public boolean getIsreadornot() {
        return isreadornot;
    }

    public String getReward_amount() {
        return reward_amount;
    }


    public boolean isStatus() {
        return status;
    }

    public String getReward_date() {
        return reward_date;
    }


    public List<notifications> notifications;

    public static class notifications {
        private String reward_id;
        private String reward_date;
        private String reward_title;
        private boolean isreadornot;


        public String getReward_id() {
            return reward_id;
        }

        public String getReward_date() {
            return reward_date;
        }

        public String getReward_title() {
            return reward_title;
        }

        public boolean isIsreadornot() {
            return isreadornot;
        }


    }

    public List<notifications> getNotifications() {
        return this.notifications;
    }
}
