package com.example.touzpe.web_service.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.List;

public class GetNotificationListResponseBean implements Serializable {
    private List<DataBean> Data;

    private String Message;
    private String commission;
    private String notify_details;
    private String notify_date;
    private String notify_title;
    private String notify_type;
    private String offer_code;
    private String offer_id;
    private String offer_image;
    private String offer_status;
    private String offer_title;
    private String offer_tnc;
    private String valid_to;
    private boolean StatusCode;
    private List<notify_list> notify_list;
    private List<offers_list> offers_list;


    @SerializedName("status")
    private boolean status;


    public static class notify_list {
        private String notify_id;
        private String notify_title;
        private String notify_type;
        private String news_date;
        private boolean isread_ornot;


        public String getNews_id() {
            return notify_id;
        }

        public String getNews_title() {
            return notify_title;
        }
        public String getNotify_type() {
            return notify_type;
        }

        public String getNews_date() {
            return news_date;
        }

        public boolean getIsreadornot() {
            return isread_ornot;
        }
    }



    public static class offers_list {
        private String offer_id;
        private String offer_title;
        private String valid_to;
        private String offer_image;


        public String getOffer_id() {
            return offer_id;
        }

        public String getOffer_title() {
            return offer_title;
        }
        public String getValid_to() {
            return valid_to;
        }

        public String getOffer_image() {
            return offer_image;
        }

    }


    public static class DataBean implements Serializable {
        private String ID;
        private String NotificationID;
        private String MsrNo;
        private String Type;
        private String Title;
        private String Description;
        private String IsRead;
        private String Attachment1;
        private String Attachment2;
        private String AddDate;

        public String getID() {
            return ID;
        }

        public void setID(String ID) {
            this.ID = ID;
        }

        public String getNotificationID() {
            return NotificationID;
        }

        public String getAddDate() {
            return AddDate;
        }

        public void setAddDate(String addDate) {
            AddDate = addDate;
        }

        public void setNotificationID(String notificationID) {
            NotificationID = notificationID;
        }

        public String getMsrNo() {
            return MsrNo;
        }

        public void setMsrNo(String msrNo) {
            MsrNo = msrNo;
        }

        public String getType() {
            return Type;
        }

        public void setType(String type) {
            Type = type;
        }

        public String getTitle() {
            return Title;
        }

        public void setTitle(String title) {
            Title = title;
        }

        public String getDescription() {
            return Description;
        }

        public void setDescription(String description) {
            Description = description;
        }

        public String getIsRead() {
            return IsRead;
        }

        public void setIsRead(String isRead) {
            this.IsRead = isRead;
        }

        public String getAttachment1() {
            return Attachment1;
        }

        public void setAttachment1(String attachment1) {
            Attachment1 = attachment1;
        }

        public String getAttachment2() {
            return Attachment2;
        }

        public void setAttachment2(String attachment2) {
            Attachment2 = attachment2;
        }
    }

    public boolean getStatusCode() {
        return this.StatusCode;
    }

    public void setStatusCode(boolean StatusCode2) {
        this.StatusCode = StatusCode2;
    }

    public String getMessage() {
        return this.Message;
    }
    public String getNotify_details() {
        return this.notify_details;
    }
    public String getNotify_date() {
        return this.notify_date;
    }
    public String getNotify_title() {
        return this.notify_title;
    }
    public String getNotify_type() {
        return this.notify_type;
    }
    public String getCommission() {
        return this.commission;
    }
    public String getOffer_code() {
        return this.offer_code;
    }
    public String getOffer_id() {
        return this.offer_id;
    }
    public String getOffer_image() {
        return this.offer_image;
    }
    public String getOffer_status() {
        return this.offer_status;
    }
    public String getOffer_title() {
        return this.offer_title;
    }
    public String getOffer_tnc() {
        return this.offer_tnc;
    }
    public String getValid_to() {
        return this.valid_to;
    }
    public boolean getStatus() {
        return this.status;
    }

    public void setMessage(String Message2) {
        this.Message = Message2;
    }

    public List<DataBean> getData() {
        return this.Data;
    }


    public List<notify_list> getNotify_list() {
        return this.notify_list;
    }
    public List<offers_list> getOffersLists() {
        return this.offers_list;
    }

    public void setData(List<DataBean> Data2) {
        this.Data = Data2;
    }
}
