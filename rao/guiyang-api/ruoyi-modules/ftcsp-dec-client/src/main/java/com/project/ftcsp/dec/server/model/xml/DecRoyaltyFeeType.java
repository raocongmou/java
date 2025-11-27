package com.project.ftcsp.dec.server.model.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 特许权使用费申请信息
 *
 * <p>DecRoyaltyFeeType complex type的 Java 类。
 *
 * <p>以下模式片段指定包含在此类中的预期内容。
 *
 * <pre>
 * &lt;complexType name="DecRoyaltyFeeType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="PricePreDeterminNo" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="20"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="TaxRoyaltyDeclType" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="1"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="ContractNo">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="500"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="Authorizer">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="500"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="AuthorizedPerson">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="500"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="PayType">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="20"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="PayTime">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="10"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="PayPeriod" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="2"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="EffectiveDateTime">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="10"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="ExpirationDateTime">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="10"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="RoyaltyAmount">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="20"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="Curr">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="3"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="RoyaltyFeeType">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="5"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="EdocType">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="8"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="Statment">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="2500"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="IsSecret">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="1"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="IsCusAudit" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="1"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="IsCusPricePreDetermin" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="1"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="IssueDateTime">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="10"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="PeriodStartDate" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="10"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="PeriodEndDate" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="10"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DecRoyaltyFeeType", propOrder = {
    "pricePreDeterminNo",
    "taxRoyaltyDeclType",
    "contractNo",
    "authorizer",
    "authorizedPerson",
    "payType",
    "payTime",
    "payPeriod",
    "effectiveDateTime",
    "expirationDateTime",
    "royaltyAmount",
    "curr",
    "royaltyFeeType",
    "edocType",
    "statment",
    "isSecret",
    "isCusAudit",
    "isCusPricePreDetermin",
    "issueDateTime",
    "periodStartDate",
    "periodEndDate"
})
public class DecRoyaltyFeeType {

    @XmlElement(name = "PricePreDeterminNo")
    protected String pricePreDeterminNo;
    @XmlElement(name = "TaxRoyaltyDeclType")
    protected String taxRoyaltyDeclType;
    @XmlElement(name = "ContractNo", required = true)
    protected String contractNo;
    @XmlElement(name = "Authorizer", required = true)
    protected String authorizer;
    @XmlElement(name = "AuthorizedPerson", required = true)
    protected String authorizedPerson;
    @XmlElement(name = "PayType", required = true)
    protected String payType;
    @XmlElement(name = "PayTime", required = true)
    protected String payTime;
    @XmlElement(name = "PayPeriod")
    protected String payPeriod;
    @XmlElement(name = "EffectiveDateTime", required = true)
    protected String effectiveDateTime;
    @XmlElement(name = "ExpirationDateTime", required = true)
    protected String expirationDateTime;
    @XmlElement(name = "RoyaltyAmount", required = true)
    protected String royaltyAmount;
    @XmlElement(name = "Curr", required = true)
    protected String curr;
    @XmlElement(name = "RoyaltyFeeType", required = true)
    protected String royaltyFeeType;
    @XmlElement(name = "EdocType", required = true)
    protected String edocType;
    @XmlElement(name = "Statment", required = true)
    protected String statment;
    @XmlElement(name = "IsSecret", required = true)
    protected String isSecret;
    @XmlElement(name = "IsCusAudit")
    protected String isCusAudit;
    @XmlElement(name = "IsCusPricePreDetermin")
    protected String isCusPricePreDetermin;
    @XmlElement(name = "IssueDateTime", required = true)
    protected String issueDateTime;
    @XmlElement(name = "PeriodStartDate")
    protected String periodStartDate;
    @XmlElement(name = "PeriodEndDate")
    protected String periodEndDate;

    /**
     * 获取pricePreDeterminNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getPricePreDeterminNo() {
        return pricePreDeterminNo;
    }

    /**
     * 设置pricePreDeterminNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setPricePreDeterminNo(String value) {
        this.pricePreDeterminNo = value;
    }

    /**
     * 获取taxRoyaltyDeclType属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getTaxRoyaltyDeclType() {
        return taxRoyaltyDeclType;
    }

    /**
     * 设置taxRoyaltyDeclType属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setTaxRoyaltyDeclType(String value) {
        this.taxRoyaltyDeclType = value;
    }

    /**
     * 获取contractNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getContractNo() {
        return contractNo;
    }

    /**
     * 设置contractNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setContractNo(String value) {
        this.contractNo = value;
    }

    /**
     * 获取authorizer属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getAuthorizer() {
        return authorizer;
    }

    /**
     * 设置authorizer属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setAuthorizer(String value) {
        this.authorizer = value;
    }

    /**
     * 获取authorizedPerson属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getAuthorizedPerson() {
        return authorizedPerson;
    }

    /**
     * 设置authorizedPerson属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setAuthorizedPerson(String value) {
        this.authorizedPerson = value;
    }

    /**
     * 获取payType属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getPayType() {
        return payType;
    }

    /**
     * 设置payType属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setPayType(String value) {
        this.payType = value;
    }

    /**
     * 获取payTime属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getPayTime() {
        return payTime;
    }

    /**
     * 设置payTime属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setPayTime(String value) {
        this.payTime = value;
    }

    /**
     * 获取payPeriod属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getPayPeriod() {
        return payPeriod;
    }

    /**
     * 设置payPeriod属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setPayPeriod(String value) {
        this.payPeriod = value;
    }

    /**
     * 获取effectiveDateTime属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getEffectiveDateTime() {
        return effectiveDateTime;
    }

    /**
     * 设置effectiveDateTime属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setEffectiveDateTime(String value) {
        this.effectiveDateTime = value;
    }

    /**
     * 获取expirationDateTime属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getExpirationDateTime() {
        return expirationDateTime;
    }

    /**
     * 设置expirationDateTime属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setExpirationDateTime(String value) {
        this.expirationDateTime = value;
    }

    /**
     * 获取royaltyAmount属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getRoyaltyAmount() {
        return royaltyAmount;
    }

    /**
     * 设置royaltyAmount属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setRoyaltyAmount(String value) {
        this.royaltyAmount = value;
    }

    /**
     * 获取curr属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getCurr() {
        return curr;
    }

    /**
     * 设置curr属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setCurr(String value) {
        this.curr = value;
    }

    /**
     * 获取royaltyFeeType属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getRoyaltyFeeType() {
        return royaltyFeeType;
    }

    /**
     * 设置royaltyFeeType属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setRoyaltyFeeType(String value) {
        this.royaltyFeeType = value;
    }

    /**
     * 获取edocType属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getEdocType() {
        return edocType;
    }

    /**
     * 设置edocType属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setEdocType(String value) {
        this.edocType = value;
    }

    /**
     * 获取statment属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getStatment() {
        return statment;
    }

    /**
     * 设置statment属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setStatment(String value) {
        this.statment = value;
    }

    /**
     * 获取isSecret属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getIsSecret() {
        return isSecret;
    }

    /**
     * 设置isSecret属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setIsSecret(String value) {
        this.isSecret = value;
    }

    /**
     * 获取isCusAudit属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getIsCusAudit() {
        return isCusAudit;
    }

    /**
     * 设置isCusAudit属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setIsCusAudit(String value) {
        this.isCusAudit = value;
    }

    /**
     * 获取isCusPricePreDetermin属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getIsCusPricePreDetermin() {
        return isCusPricePreDetermin;
    }

    /**
     * 设置isCusPricePreDetermin属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setIsCusPricePreDetermin(String value) {
        this.isCusPricePreDetermin = value;
    }

    /**
     * 获取issueDateTime属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getIssueDateTime() {
        return issueDateTime;
    }

    /**
     * 设置issueDateTime属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setIssueDateTime(String value) {
        this.issueDateTime = value;
    }

    /**
     * 获取periodStartDate属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getPeriodStartDate() {
        return periodStartDate;
    }

    /**
     * 设置periodStartDate属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setPeriodStartDate(String value) {
        this.periodStartDate = value;
    }

    /**
     * 获取periodEndDate属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getPeriodEndDate() {
        return periodEndDate;
    }

    /**
     * 设置periodEndDate属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setPeriodEndDate(String value) {
        this.periodEndDate = value;
    }

}
