package com.example.touzpe.web_service;

import java.util.List;

public class GetDMRLoginResponseBean {
    /**
     * StatusCode : TXN
     * Message : Transaction Successful
     * Data : {"remitter":{"id":"956379","name":"dmk","mobile":"9610787999","address":"JAIPUR JAIPUR RAJASTHAN","pincode":"302020","city":"JAIPUR","state":"RAJASTHAN","kycstatus":"0","consumedlimit":0,"remaininglimit":25000,"kycdocs":"REQUIRED","is_verified":1,"perm_txn_limit":5000},"beneficiary":[{"id":"1574963","name":"Mr  DALU RAM KUMAWAT","mobile":"9850044745","account":"34428435242","bank":"STATE BANK OF INDIA","status":"1","last_success_date":"26-08-19 19:58","last_success_name":"Mr  DALU RAM KUMAWAT","last_success_imps":"1","ifsc":"SBIN0000001","imps":"1"},{"id":"2031959","name":"Mr  DALU RAM KUMAWAT","mobile":"9610787999","account":"34428435242","bank":"STATE BANK OF INDIA","status":"1","last_success_date":"13-06-19 18:34","last_success_name":"Mr  DALU RAM KUMAWAT","last_success_imps":"1","ifsc":"SBIN0011400","imps":"1"},{"id":"2768571","name":"DALU RAM KUMAWAT","mobile":"9610787999","account":"674801507066","bank":"ICICI BANK LIMITED","status":"1","last_success_date":"11-12-18 11:51","last_success_name":"DALU RAM KUMAWAT","last_success_imps":"1","ifsc":"ICIC0006748","imps":"1"},{"id":"3076919","name":"","mobile":"9782011843","account":"677001501760","bank":"ICICI BANK","status":"1","last_success_date":"25-02-19 19:12","last_success_name":"","last_success_imps":"1","ifsc":"ICIC0000001","imps":"1"},{"id":"4956837","name":"dmk","mobile":"9610787999","account":"34458435255","bank":"STATE BANK OF INDIA","status":"1","last_success_date":"","last_success_name":"","last_success_imps":"","ifsc":"SBIN0000001","imps":"0"},{"id":"5185451","name":"dmk","mobile":"9610787999","account":"33428435242","bank":"STATE BANK OF INDIA","status":"1","last_success_date":"","last_success_name":"","last_success_imps":"","ifsc":"SBIN0000001","imps":"0"},{"id":"6306149","name":"Dheeraj","mobile":"9850044745","account":"34428435242","bank":"HDFC BANK","status":"1","last_success_date":"","last_success_name":"","last_success_imps":"","ifsc":"HDFC0CACH05","imps":"0"},{"id":"6306184","name":"Dheeraj","mobile":"2386263726","account":"34428435242","bank":"SVC CO-OP BANK","status":"1","last_success_date":"","last_success_name":"","last_success_imps":"","ifsc":"SVCB0007017","imps":"0"},{"id":"6520778","name":"dmkkk","mobile":"9610787999","account":"344284352422","bank":"SVC CO-OP BANK","status":"1","last_success_date":"","last_success_name":"","last_success_imps":"","ifsc":"SVCB0007017","imps":"0"},{"id":"6520877","name":"dmk","mobile":"9610787999","account":"34428455285","bank":"STATE BANK OF INDIA","status":"1","last_success_date":"","last_success_name":"","last_success_imps":"","ifsc":"SBIN0000001","imps":"0"},{"id":"6547798","name":"dmkkkk","mobile":"2525252528","account":"34252545448","bank":"HDFC BANK","status":"1","last_success_date":"","last_success_name":"","last_success_imps":"","ifsc":"HDFC0CPDPBK","imps":"0"},{"id":"6883704","name":"dhdhdhd","mobile":"9610787878","account":"9610779979787878","bank":"IDBI BANK","status":"1","last_success_date":"","last_success_name":"","last_success_imps":"","ifsc":"IBKL0100ACB","imps":"0"},{"id":"7961706","name":"jimmy","mobile":"9815785669","account":"004704000176729","bank":"IDBI BANK","status":"1","last_success_date":"","last_success_name":"","last_success_imps":"","ifsc":"IBKL0000001","imps":"0"}],"remitter_limit":[{"code":82,"status":1,"mode":{"imps":1,"neft":1},"limit":{"total":25000,"consumed":0,"remaining":25000}}]}
     */

    private String StatusCode;
    private String Message;
    private DataBean Data;

    public String getStatusCode() {
        return StatusCode;
    }

    public void setStatusCode(String StatusCode) {
        this.StatusCode = StatusCode;
    }

    public String getMessage() {
        return Message;
    }

    public void setMessage(String Message) {
        this.Message = Message;
    }

    public DataBean getData() {
        return Data;
    }

    public void setData(DataBean Data) {
        this.Data = Data;
    }

    public static class DataBean {
        /**
         * remitter : {"id":"956379","name":"dmk","mobile":"9610787999","address":"JAIPUR JAIPUR RAJASTHAN","pincode":"302020","city":"JAIPUR","state":"RAJASTHAN","kycstatus":"0","consumedlimit":0,"remaininglimit":25000,"kycdocs":"REQUIRED","is_verified":1,"perm_txn_limit":5000}
         * beneficiary : [{"id":"1574963","name":"Mr  DALU RAM KUMAWAT","mobile":"9850044745","account":"34428435242","bank":"STATE BANK OF INDIA","status":"1","last_success_date":"26-08-19 19:58","last_success_name":"Mr  DALU RAM KUMAWAT","last_success_imps":"1","ifsc":"SBIN0000001","imps":"1"},{"id":"2031959","name":"Mr  DALU RAM KUMAWAT","mobile":"9610787999","account":"34428435242","bank":"STATE BANK OF INDIA","status":"1","last_success_date":"13-06-19 18:34","last_success_name":"Mr  DALU RAM KUMAWAT","last_success_imps":"1","ifsc":"SBIN0011400","imps":"1"},{"id":"2768571","name":"DALU RAM KUMAWAT","mobile":"9610787999","account":"674801507066","bank":"ICICI BANK LIMITED","status":"1","last_success_date":"11-12-18 11:51","last_success_name":"DALU RAM KUMAWAT","last_success_imps":"1","ifsc":"ICIC0006748","imps":"1"},{"id":"3076919","name":"","mobile":"9782011843","account":"677001501760","bank":"ICICI BANK","status":"1","last_success_date":"25-02-19 19:12","last_success_name":"","last_success_imps":"1","ifsc":"ICIC0000001","imps":"1"},{"id":"4956837","name":"dmk","mobile":"9610787999","account":"34458435255","bank":"STATE BANK OF INDIA","status":"1","last_success_date":"","last_success_name":"","last_success_imps":"","ifsc":"SBIN0000001","imps":"0"},{"id":"5185451","name":"dmk","mobile":"9610787999","account":"33428435242","bank":"STATE BANK OF INDIA","status":"1","last_success_date":"","last_success_name":"","last_success_imps":"","ifsc":"SBIN0000001","imps":"0"},{"id":"6306149","name":"Dheeraj","mobile":"9850044745","account":"34428435242","bank":"HDFC BANK","status":"1","last_success_date":"","last_success_name":"","last_success_imps":"","ifsc":"HDFC0CACH05","imps":"0"},{"id":"6306184","name":"Dheeraj","mobile":"2386263726","account":"34428435242","bank":"SVC CO-OP BANK","status":"1","last_success_date":"","last_success_name":"","last_success_imps":"","ifsc":"SVCB0007017","imps":"0"},{"id":"6520778","name":"dmkkk","mobile":"9610787999","account":"344284352422","bank":"SVC CO-OP BANK","status":"1","last_success_date":"","last_success_name":"","last_success_imps":"","ifsc":"SVCB0007017","imps":"0"},{"id":"6520877","name":"dmk","mobile":"9610787999","account":"34428455285","bank":"STATE BANK OF INDIA","status":"1","last_success_date":"","last_success_name":"","last_success_imps":"","ifsc":"SBIN0000001","imps":"0"},{"id":"6547798","name":"dmkkkk","mobile":"2525252528","account":"34252545448","bank":"HDFC BANK","status":"1","last_success_date":"","last_success_name":"","last_success_imps":"","ifsc":"HDFC0CPDPBK","imps":"0"},{"id":"6883704","name":"dhdhdhd","mobile":"9610787878","account":"9610779979787878","bank":"IDBI BANK","status":"1","last_success_date":"","last_success_name":"","last_success_imps":"","ifsc":"IBKL0100ACB","imps":"0"},{"id":"7961706","name":"jimmy","mobile":"9815785669","account":"004704000176729","bank":"IDBI BANK","status":"1","last_success_date":"","last_success_name":"","last_success_imps":"","ifsc":"IBKL0000001","imps":"0"}]
         * remitter_limit : [{"code":82,"status":1,"mode":{"imps":1,"neft":1},"limit":{"total":25000,"consumed":0,"remaining":25000}}]
         */

        private RemitterBean remitter;
        private List<BeneficiaryBean> beneficiary;
        private List<RemitterLimitBean> remitter_limit;

        public RemitterBean getRemitter() {
            return remitter;
        }

        public void setRemitter(RemitterBean remitter) {
            this.remitter = remitter;
        }

        public List<BeneficiaryBean> getBeneficiary() {
            return beneficiary;
        }

        public void setBeneficiary(List<BeneficiaryBean> beneficiary) {
            this.beneficiary = beneficiary;
        }

        public List<RemitterLimitBean> getRemitter_limit() {
            return remitter_limit;
        }

        public void setRemitter_limit(List<RemitterLimitBean> remitter_limit) {
            this.remitter_limit = remitter_limit;
        }

        public static class RemitterBean {
            /**
             * id : 956379
             * name : dmk
             * mobile : 9610787999
             * address : JAIPUR JAIPUR RAJASTHAN
             * pincode : 302020
             * city : JAIPUR
             * state : RAJASTHAN
             * kycstatus : 0
             * consumedlimit : 0
             * remaininglimit : 25000
             * kycdocs : REQUIRED
             * is_verified : 1
             * perm_txn_limit : 5000
             */

            private String id;
            private String name;
            private String mobile;
            private String address;
            private String pincode;
            private String city;
            private String state;
            private String kycstatus;
            private int consumedlimit;
            private int remaininglimit;
            private String kycdocs;
            private int is_verified;
            private int perm_txn_limit;

            public String getId() {
                return id;
            }

            public void setId(String id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getMobile() {
                return mobile;
            }

            public void setMobile(String mobile) {
                this.mobile = mobile;
            }

            public String getAddress() {
                return address;
            }

            public void setAddress(String address) {
                this.address = address;
            }

            public String getPincode() {
                return pincode;
            }

            public void setPincode(String pincode) {
                this.pincode = pincode;
            }

            public String getCity() {
                return city;
            }

            public void setCity(String city) {
                this.city = city;
            }

            public String getState() {
                return state;
            }

            public void setState(String state) {
                this.state = state;
            }

            public String getKycstatus() {
                return kycstatus;
            }

            public void setKycstatus(String kycstatus) {
                this.kycstatus = kycstatus;
            }

            public int getConsumedlimit() {
                return consumedlimit;
            }

            public void setConsumedlimit(int consumedlimit) {
                this.consumedlimit = consumedlimit;
            }

            public int getRemaininglimit() {
                return remaininglimit;
            }

            public void setRemaininglimit(int remaininglimit) {
                this.remaininglimit = remaininglimit;
            }

            public String getKycdocs() {
                return kycdocs;
            }

            public void setKycdocs(String kycdocs) {
                this.kycdocs = kycdocs;
            }

            public int getIs_verified() {
                return is_verified;
            }

            public void setIs_verified(int is_verified) {
                this.is_verified = is_verified;
            }

            public int getPerm_txn_limit() {
                return perm_txn_limit;
            }

            public void setPerm_txn_limit(int perm_txn_limit) {
                this.perm_txn_limit = perm_txn_limit;
            }
        }

        public static class BeneficiaryBean {
            /**
             * id : 1574963
             * name : Mr  DALU RAM KUMAWAT
             * mobile : 9850044745
             * account : 34428435242
             * bank : STATE BANK OF INDIA
             * status : 1
             * last_success_date : 26-08-19 19:58
             * last_success_name : Mr  DALU RAM KUMAWAT
             * last_success_imps : 1
             * ifsc : SBIN0000001
             * imps : 1
             */

            private String id;
            private String name;
            private String mobile;
            private String account;
            private String bank;
            private String status;
            private String last_success_date;
            private String last_success_name;
            private String last_success_imps;
            private String ifsc;
            private String imps;

            public String getId() {
                return id;
            }

            public void setId(String id) {
                this.id = id;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getMobile() {
                return mobile;
            }

            public void setMobile(String mobile) {
                this.mobile = mobile;
            }

            public String getAccount() {
                return account;
            }

            public void setAccount(String account) {
                this.account = account;
            }

            public String getBank() {
                return bank;
            }

            public void setBank(String bank) {
                this.bank = bank;
            }

            public String getStatus() {
                return status;
            }

            public void setStatus(String status) {
                this.status = status;
            }

            public String getLast_success_date() {
                return last_success_date;
            }

            public void setLast_success_date(String last_success_date) {
                this.last_success_date = last_success_date;
            }

            public String getLast_success_name() {
                return last_success_name;
            }

            public void setLast_success_name(String last_success_name) {
                this.last_success_name = last_success_name;
            }

            public String getLast_success_imps() {
                return last_success_imps;
            }

            public void setLast_success_imps(String last_success_imps) {
                this.last_success_imps = last_success_imps;
            }

            public String getIfsc() {
                return ifsc;
            }

            public void setIfsc(String ifsc) {
                this.ifsc = ifsc;
            }

            public String getImps() {
                return imps;
            }

            public void setImps(String imps) {
                this.imps = imps;
            }
        }

        public static class RemitterLimitBean {
            /**
             * code : 82
             * status : 1
             * mode : {"imps":1,"neft":1}
             * limit : {"total":25000,"consumed":0,"remaining":25000}
             */

            private int code;
            private int status;
            private ModeBean mode;
            private LimitBean limit;

            public int getCode() {
                return code;
            }

            public void setCode(int code) {
                this.code = code;
            }

            public int getStatus() {
                return status;
            }

            public void setStatus(int status) {
                this.status = status;
            }

            public ModeBean getMode() {
                return mode;
            }

            public void setMode(ModeBean mode) {
                this.mode = mode;
            }

            public LimitBean getLimit() {
                return limit;
            }

            public void setLimit(LimitBean limit) {
                this.limit = limit;
            }

            public static class ModeBean {
                /**
                 * imps : 1
                 * neft : 1
                 */

                private int imps;
                private int neft;

                public int getImps() {
                    return imps;
                }

                public void setImps(int imps) {
                    this.imps = imps;
                }

                public int getNeft() {
                    return neft;
                }

                public void setNeft(int neft) {
                    this.neft = neft;
                }
            }

            public static class LimitBean {
                /**
                 * total : 25000
                 * consumed : 0
                 * remaining : 25000
                 */

                private int total;
                private int consumed;
                private int remaining;

                public int getTotal() {
                    return total;
                }

                public void setTotal(int total) {
                    this.total = total;
                }

                public int getConsumed() {
                    return consumed;
                }

                public void setConsumed(int consumed) {
                    this.consumed = consumed;
                }

                public int getRemaining() {
                    return remaining;
                }

                public void setRemaining(int remaining) {
                    this.remaining = remaining;
                }
            }
        }
    }
}

//424752
//mpin 7147
//376491