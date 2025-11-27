package com.project.ftcsp.dec.server.model.xml.result;

import jakarta.xml.bind.annotation.*;

/**
 * @Author
 * @email
 * @Date 2020/9/7 13:51
 * @remark
 **/
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "DEC_RESULT")
@XmlType(name = "", propOrder = {
        "CUS_CIQ_NO",
        "ENTRY_ID",
        "NOTICE_DATE",
        "CHANNEL",
        "NOTE",
        "CUSTOM_MASTER",
        "I_E_DATE",
        "D_DATE"
})
public class DEC_RESULT {
    @XmlElement(name = "CUS_CIQ_NO")
    protected String CUS_CIQ_NO;
    @XmlElement(name = "ENTRY_ID")
    protected String ENTRY_ID;
    @XmlElement(name = "NOTICE_DATE")
    protected String NOTICE_DATE;
    @XmlElement(name = "CHANNEL")
    protected String CHANNEL;
    @XmlElement(name = "NOTE")
    protected String NOTE;
    @XmlElement(name = "CUSTOM_MASTER")
    protected String CUSTOM_MASTER;
    @XmlElement(name = "I_E_DATE")
    protected String I_E_DATE;
    @XmlElement(name = "D_DATE")
    protected String D_DATE;


    public DEC_RESULT() {
    }


    public String getCUS_CIQ_NO() {
        return CUS_CIQ_NO;
    }

    public void setCUS_CIQ_NO(String CUS_CIQ_NO) {
        this.CUS_CIQ_NO = CUS_CIQ_NO;
    }

    public String getENTRY_ID() {
        return ENTRY_ID;
    }

    public void setENTRY_ID(String ENTRY_ID) {
        this.ENTRY_ID = ENTRY_ID;
    }

    public String getNOTICE_DATE() {
        return NOTICE_DATE;
    }

    public void setNOTICE_DATE(String NOTICE_DATE) {
        this.NOTICE_DATE = NOTICE_DATE;
    }

    public String getCHANNEL() {
        return CHANNEL;
    }

    public void setCHANNEL(String CHANNEL) {
        this.CHANNEL = CHANNEL;
    }

    public String getNOTE() {
        return NOTE;
    }

    public void setNOTE(String NOTE) {
        this.NOTE = NOTE;
    }

    public String getCUSTOM_MASTER() {
        return CUSTOM_MASTER;
    }

    public void setCUSTOM_MASTER(String CUSTOM_MASTER) {
        this.CUSTOM_MASTER = CUSTOM_MASTER;
    }

    public String getI_E_DATE() {
        return I_E_DATE;
    }

    public void setI_E_DATE(String i_E_DATE) {
        I_E_DATE = i_E_DATE;
    }

    public String getD_DATE() {
        return D_DATE;
    }

    public void setD_DATE(String d_DATE) {
        D_DATE = d_DATE;
    }
}
