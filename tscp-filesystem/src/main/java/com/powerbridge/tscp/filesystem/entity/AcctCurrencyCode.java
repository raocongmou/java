package com.powerbridge.tscp.filesystem.entity;


import java.math.BigDecimal;
import java.util.Date;


/**
 * Acct_CurrencyCode
 *
 * @author pb
 *@version 1.0.0 2022-05-30
 */

public class AcctCurrencyCode {
    /** 版本号 */
    private static final long serialVersionUID = -2734348264931801194L;
    private Integer pkId;
    private String currencyCode;
    private String currencySym;
    private String currencyName;
    private String currencyNameE;
    private String jiz;
    private Integer currencyUnit;

    public Integer getPkId() {
        return pkId;
    }

    public void setPkId(Integer pkId) {
        this.pkId = pkId;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public String getCurrencySym() {
        return currencySym;
    }

    public void setCurrencySym(String currencySym) {
        this.currencySym = currencySym;
    }

    public String getCurrencyName() {
        return currencyName;
    }

    public void setCurrencyName(String currencyName) {
        this.currencyName = currencyName;
    }

    public String getCurrencyNameE() {
        return currencyNameE;
    }

    public void setCurrencyNameE(String currencyNameE) {
        this.currencyNameE = currencyNameE;
    }

    public String getJiz() {
        return jiz;
    }

    public void setJiz(String jiz) {
        this.jiz = jiz;
    }

    public Integer getCurrencyUnit() {
        return currencyUnit;
    }

    public void setCurrencyUnit(Integer currencyUnit) {
        this.currencyUnit = currencyUnit;
    }
}
