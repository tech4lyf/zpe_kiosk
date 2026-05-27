package com.example.touzpe.web_service.model;

import java.util.List;

public class GetDashboardResponseBean {
    private List<DataBean> Data;
    private String Message;
    private String StatusCode;

    public static class DataBean {
        private List<BalanceArrayBean> BalanceArray;
        private List<BannerArrayBean> BannerArray;
        private List<CircleArrayBean> CircleArray;
        private List<NewsArrayBean> NewsArray;
        private List<NoticBoardArrayBean> NoticBoardArray;
        private List<NotificationArrayBean> NotificationArray;
        private List<OperatorArrayBean> OperatorArray;
        private List<ServiceTypeArrayBean> ServiceTypeArray;

        public static class BalanceArrayBean {
            private String Balance;

            /* renamed from: ID */
            private String f85ID;

            public String getID() {
                return this.f85ID;
            }

            public void setID(String ID) {
                this.f85ID = ID;
            }

            public String getBalance() {
                return this.Balance;
            }

            public void setBalance(String Balance2) {
                this.Balance = Balance2;
            }
        }

        public static class BannerArrayBean {
            private String BannerDesc;
            private String BannerImage;
            private String BannerName;
            private String BannerTitle;

            /* renamed from: ID */
            private String f86ID;

            public String getID() {
                return this.f86ID;
            }

            public void setID(String ID) {
                this.f86ID = ID;
            }

            public String getBannerName() {
                return this.BannerName;
            }

            public void setBannerName(String BannerName2) {
                this.BannerName = BannerName2;
            }

            public String getBannerImage() {
                return this.BannerImage;
            }

            public void setBannerImage(String BannerImage2) {
                this.BannerImage = BannerImage2;
            }

            public String getBannerTitle() {
                return this.BannerTitle;
            }

            public void setBannerTitle(String BannerTitle2) {
                this.BannerTitle = BannerTitle2;
            }

            public String getBannerDesc() {
                return this.BannerDesc;
            }

            public void setBannerDesc(String BannerDesc2) {
                this.BannerDesc = BannerDesc2;
            }
        }

        public static class CircleArrayBean {
            private String CircleCode;
            private String CircleID;
            private String CircleName;

            /* renamed from: ID */
            private String f87ID;

            public String getID() {
                return this.f87ID;
            }

            public void setID(String ID) {
                this.f87ID = ID;
            }

            public String getCircleID() {
                return this.CircleID;
            }

            public void setCircleID(String CircleID2) {
                this.CircleID = CircleID2;
            }

            public String getCircleName() {
                return this.CircleName;
            }

            public void setCircleName(String CircleName2) {
                this.CircleName = CircleName2;
            }

            public String getCircleCode() {
                return this.CircleCode;
            }

            public void setCircleCode(String CircleCode2) {
                this.CircleCode = CircleCode2;
            }
        }

        public static class NewsArrayBean {

            /* renamed from: ID */
            private String f88ID;
            private String NavigateURL;
            private String NewsDate;
            private String NewsDesc;
            private String NewsImage;
            private String NewsName;

            public String getID() {
                return this.f88ID;
            }

            public void setID(String ID) {
                this.f88ID = ID;
            }

            public String getNewsName() {
                return this.NewsName;
            }

            public void setNewsName(String NewsName2) {
                this.NewsName = NewsName2;
            }

            public String getNewsImage() {
                return this.NewsImage;
            }

            public void setNewsImage(String NewsImage2) {
                this.NewsImage = NewsImage2;
            }

            public String getNewsDesc() {
                return this.NewsDesc;
            }

            public void setNewsDesc(String NewsDesc2) {
                this.NewsDesc = NewsDesc2;
            }

            public String getNavigateURL() {
                return this.NavigateURL;
            }

            public void setNavigateURL(String NavigateURL2) {
                this.NavigateURL = NavigateURL2;
            }

            public String getNewsDate() {
                return this.NewsDate;
            }

            public void setNewsDate(String NewsDate2) {
                this.NewsDate = NewsDate2;
            }
        }

        public static class NotificationArrayBean {

            /* renamed from: ID */
            private String TotalUnread="0";

            public String getTotalUnread() {
                return this.TotalUnread;
            }

            public void setTotalUnread(String TotalUnread) {
                this.TotalUnread = TotalUnread;
            }

        }

        public static class NoticBoardArrayBean {
            private String BackgroundColor;
            private String BackgroundImage;
            private String Description;
            private String ExpiryDate;
            private String Heading;

            /* renamed from: ID */
            private String f89ID;
            private String ModalPopupSize;
            private String StartDate;
            private String TimesOfReminder;

            public String getID() {
                return this.f89ID;
            }

            public void setID(String ID) {
                this.f89ID = ID;
            }

            public String getHeading() {
                return this.Heading;
            }

            public void setHeading(String Heading2) {
                this.Heading = Heading2;
            }

            public String getDescription() {
                return this.Description;
            }

            public void setDescription(String Description2) {
                this.Description = Description2;
            }

            public String getStartDate() {
                return this.StartDate;
            }

            public void setStartDate(String StartDate2) {
                this.StartDate = StartDate2;
            }

            public String getExpiryDate() {
                return this.ExpiryDate;
            }

            public void setExpiryDate(String ExpiryDate2) {
                this.ExpiryDate = ExpiryDate2;
            }

            public String getModalPopupSize() {
                return this.ModalPopupSize;
            }

            public void setModalPopupSize(String ModalPopupSize2) {
                this.ModalPopupSize = ModalPopupSize2;
            }

            public String getBackgroundColor() {
                return this.BackgroundColor;
            }

            public void setBackgroundColor(String BackgroundColor2) {
                this.BackgroundColor = BackgroundColor2;
            }

            public String getBackgroundImage() {
                return this.BackgroundImage;
            }

            public void setBackgroundImage(String BackgroundImage2) {
                this.BackgroundImage = BackgroundImage2;
            }

            public String getTimesOfReminder() {
                return this.TimesOfReminder;
            }

            public void setTimesOfReminder(String TimesOfReminder2) {
                this.TimesOfReminder = TimesOfReminder2;
            }
        }

        public static class OperatorArrayBean {

            /* renamed from: ID */
            private String f90ID;
            private String OperatorCode;
            private String OperatorID;
            private String OperatorImage;
            private String OperatorName;
            private String ServiceTypeID;
            private String ServiceTypeName;

            public String getID() {
                return this.f90ID;
            }

            public void setID(String ID) {
                this.f90ID = ID;
            }

            public String getOperatorID() {
                return this.OperatorID;
            }

            public void setOperatorID(String OperatorID2) {
                this.OperatorID = OperatorID2;
            }

            public String getOperatorName() {
                return this.OperatorName;
            }

            public void setOperatorName(String OperatorName2) {
                this.OperatorName = OperatorName2;
            }

            public String getOperatorImage() {
                return this.OperatorImage;
            }

            public void setOperatorImage(String OperatorImage2) {
                this.OperatorImage = OperatorImage2;
            }

            public String getOperatorCode() {
                return this.OperatorCode;
            }

            public void setOperatorCode(String OperatorCode2) {
                this.OperatorCode = OperatorCode2;
            }

            public String getServiceTypeID() {
                return this.ServiceTypeID;
            }

            public void setServiceTypeID(String ServiceTypeID2) {
                this.ServiceTypeID = ServiceTypeID2;
            }

            public String getServiceTypeName() {
                return this.ServiceTypeName;
            }

            public void setServiceTypeName(String ServiceTypeName2) {
                this.ServiceTypeName = ServiceTypeName2;
            }
        }

        public static class ServiceTypeArrayBean {

            /* renamed from: ID */
            private String f91ID;
            private String SectionType;
            private String ServiceTypeID;
            private String ServiceTypeImage;
            private String ServiceTypeName;

            public String getID() {
                return this.f91ID;
            }

            public void setID(String ID) {
                this.f91ID = ID;
            }

            public String getServiceTypeID() {
                return this.ServiceTypeID;
            }

            public void setServiceTypeID(String ServiceTypeID2) {
                this.ServiceTypeID = ServiceTypeID2;
            }

            public String getServiceTypeName() {
                return this.ServiceTypeName;
            }

            public void setServiceTypeName(String ServiceTypeName2) {
                this.ServiceTypeName = ServiceTypeName2;
            }

            public String getServiceTypeImage() {
                return this.ServiceTypeImage;
            }

            public void setServiceTypeImage(String ServiceTypeImage2) {
                this.ServiceTypeImage = ServiceTypeImage2;
            }

            public String getSectionType() {
                return this.SectionType;
            }

            public void setSectionType(String SectionType2) {
                this.SectionType = SectionType2;
            }
        }

        public List<BalanceArrayBean> getBalanceArray() {
            return this.BalanceArray;
        }

        public void setBalanceArray(List<BalanceArrayBean> BalanceArray2) {
            this.BalanceArray = BalanceArray2;
        }

        public List<ServiceTypeArrayBean> getServiceTypeArray() {
            return this.ServiceTypeArray;
        }

        public void setServiceTypeArray(List<ServiceTypeArrayBean> ServiceTypeArray2) {
            this.ServiceTypeArray = ServiceTypeArray2;
        }

        public List<OperatorArrayBean> getOperatorArray() {
            return this.OperatorArray;
        }

        public void setOperatorArray(List<OperatorArrayBean> OperatorArray2) {
            this.OperatorArray = OperatorArray2;
        }

        public List<CircleArrayBean> getCircleArray() {
            return this.CircleArray;
        }

        public void setCircleArray(List<CircleArrayBean> CircleArray2) {
            this.CircleArray = CircleArray2;
        }

        public List<BannerArrayBean> getBannerArray() {
            return this.BannerArray;
        }

        public void setBannerArray(List<BannerArrayBean> BannerArray2) {
            this.BannerArray = BannerArray2;
        }

        public List<NoticBoardArrayBean> getNoticBoardArray() {
            return this.NoticBoardArray;
        }

        public void setNoticBoardArray(List<NoticBoardArrayBean> NoticBoardArray2) {
            this.NoticBoardArray = NoticBoardArray2;
        }

        public List<NotificationArrayBean> getNotificationArray() {
            return NotificationArray;
        }

        public void setNotificationArray(List<NotificationArrayBean> notificationArray) {
            NotificationArray = notificationArray;
        }

        public List<NewsArrayBean> getNewsArray() {
            return this.NewsArray;
        }

        public void setNewsArray(List<NewsArrayBean> NewsArray2) {
            this.NewsArray = NewsArray2;
        }
    }

    public String getStatusCode() {
        return this.StatusCode;
    }

    public void setStatusCode(String StatusCode2) {
        this.StatusCode = StatusCode2;
    }

    public String getMessage() {
        return this.Message;
    }

    public void setMessage(String Message2) {
        this.Message = Message2;
    }

    public List<DataBean> getData() {
        return this.Data;
    }

    public void setData(List<DataBean> Data2) {
        this.Data = Data2;
    }
}
