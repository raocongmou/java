package com.project.ftcsp.dec.server.model.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 转关单表体信息
 *
 * <p>TrnListType complex type的 Java 类。
 *
 * <p>以下模式片段指定包含在此类中的预期内容。
 *
 * <pre>
 * &lt;complexType name="TrnListType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="TrafMode" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="1"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="ShipId" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="32"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="ShipNameEn" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="255"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="VoyageNo" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="32"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="BillNo" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="32"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="IEDate" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="8"/>
 *               &lt;pattern value="yyyyMMdd"/>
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
@XmlType(name = "TrnListType", propOrder = {
    "trafMode",
    "shipId",
    "shipNameEn",
    "voyageNo",
    "billNo",
    "ieDate"
})
public class TrnListType {

    @XmlElement(name = "TrafMode")
    protected String trafMode;
    @XmlElement(name = "ShipId")
    protected String shipId;
    @XmlElement(name = "ShipNameEn")
    protected String shipNameEn;
    @XmlElement(name = "VoyageNo")
    protected String voyageNo;
    @XmlElement(name = "BillNo")
    protected String billNo;
    @XmlElement(name = "IEDate")
    protected String ieDate;

    /**
     * 获取trafMode属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getTrafMode() {
        return trafMode;
    }

    /**
     * 设置trafMode属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setTrafMode(String value) {
        this.trafMode = value;
    }

    /**
     * 获取shipId属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getShipId() {
        return shipId;
    }

    /**
     * 设置shipId属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setShipId(String value) {
        this.shipId = value;
    }

    /**
     * 获取shipNameEn属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getShipNameEn() {
        return shipNameEn;
    }

    /**
     * 设置shipNameEn属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setShipNameEn(String value) {
        this.shipNameEn = value;
    }

    /**
     * 获取voyageNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getVoyageNo() {
        return voyageNo;
    }

    /**
     * 设置voyageNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setVoyageNo(String value) {
        this.voyageNo = value;
    }

    /**
     * 获取billNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getBillNo() {
        return billNo;
    }

    /**
     * 设置billNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setBillNo(String value) {
        this.billNo = value;
    }

    /**
     * 获取ieDate属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getIEDate() {
        return ieDate;
    }

    /**
     * 设置ieDate属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setIEDate(String value) {
        this.ieDate = value;
    }

}
