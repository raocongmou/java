package com.project.ftcsp.dec.server.model.xml.result;

import jakarta.xml.bind.annotation.*;

/**
 * @Author
 * @email
 * @Date 2020/9/7 13:51
 * @remark
 **/
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "DecImportResponse")
@XmlType(name = "", propOrder = {
        "ResponseCode",
        "ErrorMessage",
        "ClientSeqNo",
        "SeqNo",
})
public class DecImportResponse {

    @XmlElement(name = "ResponseCode")
    protected String ResponseCode;
    @XmlElement(name = "ErrorMessage")
    protected String ErrorMessage;
    @XmlElement(name = "ClientSeqNo")
    protected String ClientSeqNo;
    @XmlElement(name = "SeqNo", required = false)
    protected String SeqNo;


    public DecImportResponse(String responseCode, String errorMessage, String clientSeqNo, String seqNo) {
        ResponseCode = responseCode;
        ErrorMessage = errorMessage;
        ClientSeqNo = clientSeqNo;
        SeqNo = seqNo;
    }

    public DecImportResponse() {
    }

    @Override
    public String toString() {
        return "DecResponse{" +
                "ResponseCode='" + ResponseCode + '\'' +
                ", ErrorMessage='" + ErrorMessage + '\'' +
                ", ClientSeqNo='" + ClientSeqNo + '\'' +
                ", SeqNo='" + SeqNo + '\'' +
                '}';
    }

    public String getResponseCode() {
        return ResponseCode;
    }

    public void setResponseCode(String responseCode) {
        ResponseCode = responseCode;
    }

    public String getErrorMessage() {
        return ErrorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        ErrorMessage = errorMessage;
    }

    public String getClientSeqNo() {
        return ClientSeqNo;
    }

    public void setClientSeqNo(String clientSeqNo) {
        ClientSeqNo = clientSeqNo;
    }

    public String getSeqNo() {
        return SeqNo;
    }

    public void setSeqNo(String seqNo) {
        SeqNo = seqNo;
    }
}
