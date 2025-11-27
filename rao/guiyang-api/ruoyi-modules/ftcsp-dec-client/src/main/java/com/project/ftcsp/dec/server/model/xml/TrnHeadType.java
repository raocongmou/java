package com.project.ftcsp.dec.server.model.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 转关单表头信息
 *
 * <p>TrnHeadType complex type的 Java 类。
 *
 * <p>以下模式片段指定包含在此类中的预期内容。
 *
 * <pre>
 * &lt;complexType name="TrnHeadType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="TrnPreId" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="18"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="TransNo" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="16"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="TurnNo" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="16"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="NativeTrafMode" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="1"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="TrafCustomsNo" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="13"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="NativeShipName" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="30"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="NativeVoyageNo" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="32"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="ContractorName" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="70"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="ContractorCode" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="10"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="TransFlag" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="2"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="ValidTime" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="8"/>
 *               &lt;pattern value="yyyyMMdd"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="ESealFlag" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="1"/>
 *               &lt;pattern value="[YN]"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="Notes" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="200"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="TrnType" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="1"/>
 *               &lt;pattern value="[01]"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="ApplCodeScc" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="18"/>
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
@XmlType(name = "TrnHeadType", propOrder = {
    "trnPreId",
    "transNo",
    "turnNo",
    "nativeTrafMode",
    "trafCustomsNo",
    "nativeShipName",
    "nativeVoyageNo",
    "contractorName",
    "contractorCode",
    "transFlag",
    "validTime",
    "eSealFlag",
    "notes",
    "trnType",
    "applCodeScc"
})
public class TrnHeadType {

    @XmlElement(name = "TrnPreId")
    protected String trnPreId;
    @XmlElement(name = "TransNo")
    protected String transNo;
    @XmlElement(name = "TurnNo")
    protected String turnNo;
    @XmlElement(name = "NativeTrafMode")
    protected String nativeTrafMode;
    @XmlElement(name = "TrafCustomsNo")
    protected String trafCustomsNo;
    @XmlElement(name = "NativeShipName")
    protected String nativeShipName;
    @XmlElement(name = "NativeVoyageNo")
    protected String nativeVoyageNo;
    @XmlElement(name = "ContractorName")
    protected String contractorName;
    @XmlElement(name = "ContractorCode")
    protected String contractorCode;
    @XmlElement(name = "TransFlag")
    protected String transFlag;
    @XmlElement(name = "ValidTime")
    protected String validTime;
    @XmlElement(name = "ESealFlag")
    protected String eSealFlag;
    @XmlElement(name = "Notes")
    protected String notes;
    @XmlElement(name = "TrnType")
    protected String trnType;
    @XmlElement(name = "ApplCodeScc")
    protected String applCodeScc;

    /**
     * 获取trnPreId属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getTrnPreId() {
        return trnPreId;
    }

    /**
     * 设置trnPreId属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setTrnPreId(String value) {
        this.trnPreId = value;
    }

    /**
     * 获取transNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getTransNo() {
        return transNo;
    }

    /**
     * 设置transNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setTransNo(String value) {
        this.transNo = value;
    }

    /**
     * 获取turnNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getTurnNo() {
        return turnNo;
    }

    /**
     * 设置turnNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setTurnNo(String value) {
        this.turnNo = value;
    }

    /**
     * 获取nativeTrafMode属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getNativeTrafMode() {
        return nativeTrafMode;
    }

    /**
     * 设置nativeTrafMode属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setNativeTrafMode(String value) {
        this.nativeTrafMode = value;
    }

    /**
     * 获取trafCustomsNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getTrafCustomsNo() {
        return trafCustomsNo;
    }

    /**
     * 设置trafCustomsNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setTrafCustomsNo(String value) {
        this.trafCustomsNo = value;
    }

    /**
     * 获取nativeShipName属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getNativeShipName() {
        return nativeShipName;
    }

    /**
     * 设置nativeShipName属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setNativeShipName(String value) {
        this.nativeShipName = value;
    }

    /**
     * 获取nativeVoyageNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getNativeVoyageNo() {
        return nativeVoyageNo;
    }

    /**
     * 设置nativeVoyageNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setNativeVoyageNo(String value) {
        this.nativeVoyageNo = value;
    }

    /**
     * 获取contractorName属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getContractorName() {
        return contractorName;
    }

    /**
     * 设置contractorName属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setContractorName(String value) {
        this.contractorName = value;
    }

    /**
     * 获取contractorCode属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getContractorCode() {
        return contractorCode;
    }

    /**
     * 设置contractorCode属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setContractorCode(String value) {
        this.contractorCode = value;
    }

    /**
     * 获取transFlag属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getTransFlag() {
        return transFlag;
    }

    /**
     * 设置transFlag属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setTransFlag(String value) {
        this.transFlag = value;
    }

    /**
     * 获取validTime属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getValidTime() {
        return validTime;
    }

    /**
     * 设置validTime属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setValidTime(String value) {
        this.validTime = value;
    }

    /**
     * 获取eSealFlag属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getESealFlag() {
        return eSealFlag;
    }

    /**
     * 设置eSealFlag属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setESealFlag(String value) {
        this.eSealFlag = value;
    }

    /**
     * 获取notes属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getNotes() {
        return notes;
    }

    /**
     * 设置notes属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setNotes(String value) {
        this.notes = value;
    }

    /**
     * 获取trnType属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getTrnType() {
        return trnType;
    }

    /**
     * 设置trnType属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setTrnType(String value) {
        this.trnType = value;
    }

    /**
     * 获取applCodeScc属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getApplCodeScc() {
        return applCodeScc;
    }

    /**
     * 设置applCodeScc属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setApplCodeScc(String value) {
        this.applCodeScc = value;
    }

}
