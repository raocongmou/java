package com.project.ftcsp.dec.server.model.json;

import com.alibaba.fastjson.annotation.JSONField;

import java.math.BigDecimal;
import java.util.List;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 12:39
 * @Description: 美元离岸价数据
 * @Version 1.0
 ***/
public class JsonFtTxrnDecBean {

    private List<JsonFtTxrnDecDataBean> data;
    private String errorMessage;
    private boolean success;

    @Override
    public String toString() {
        return "JsonFtTxrnDecBean{" +
                "data=" + data +
                ", errorMessage='" + errorMessage + '\'' +
                ", success=" + success +
                '}';
    }

    public JsonFtTxrnDecBean() {
    }

    public List<JsonFtTxrnDecDataBean> getData() {
        return data;
    }

    public void setData(List<JsonFtTxrnDecDataBean> data) {
        this.data = data;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public static class JsonFtTxrnDecDataBean {
        private String entryId;
        private Integer gNo;
        @JSONField(name = "iEDate")
        private String ieDate;
        private String seqNo;
        private BigDecimal usdPrice;
        private String coCode;

        public JsonFtTxrnDecDataBean() {
        }

        @Override
        public String toString() {
            return "JsonFtTxrnDecDataBean{" +
                    "entryId='" + entryId + '\'' +
                    ", gNo=" + gNo +
                    ", iEDate=" + ieDate +
                    ", seqNo='" + seqNo + '\'' +
                    ", usdPrice=" + usdPrice +
                    ", coCode='" + coCode + '\'' +
                    '}';
        }

        public String getEntryId() {
            return entryId;
        }

        public void setEntryId(String entryId) {
            this.entryId = entryId;
        }

        public Integer getgNo() {
            return gNo;
        }

        public void setgNo(Integer gNo) {
            this.gNo = gNo;
        }

        public String getIeDate() {
            return ieDate;
        }

        public void setIeDate(String ieDate) {
            this.ieDate = ieDate;
        }

        public String getSeqNo() {
            return seqNo;
        }

        public void setSeqNo(String seqNo) {
            this.seqNo = seqNo;
        }

        public BigDecimal getUsdPrice() {
            return usdPrice;
        }

        public void setUsdPrice(BigDecimal usdPrice) {
            this.usdPrice = usdPrice;
        }

        public String getCoCode() {
            return coCode;
        }

        public void setCoCode(String coCode) {
            this.coCode = coCode;
        }
    }
}
