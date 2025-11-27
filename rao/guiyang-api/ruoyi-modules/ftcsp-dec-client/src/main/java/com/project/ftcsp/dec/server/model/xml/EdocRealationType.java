package com.project.ftcsp.dec.server.model.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 电子随附单据关联关系
 *
 * <p>Edoc_RealationType complex type的 Java 类。
 *
 * <p>以下模式片段指定包含在此类中的预期内容。
 *
 * <pre>
 * &lt;complexType name="Edoc_RealationType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="EdocID">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="64"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="EdocCode">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="8"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="EdocFomatType">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="2"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="OpNote">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="255"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="EdocCopId">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="64"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="EdocOwnerCode">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="10"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="SignUnit">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="10"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="SignTime">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="14"/>
 *               &lt;pattern value="yyyyMMdd hh:ss:mm"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="EdocOwnerName" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="100"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="EdocSize" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="12"/>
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
@XmlType(name = "Edoc_RealationType", propOrder = {
    "edocID",
    "edocCode",
    "edocFomatType",
    "opNote",
    "edocCopId",
    "edocOwnerCode",
    "signUnit",
    "signTime",
    "edocOwnerName",
    "edocSize"
})
public class EdocRealationType {

    @XmlElement(name = "EdocID", required = true)
    protected String edocID;
    @XmlElement(name = "EdocCode", required = true)
    protected String edocCode;
    @XmlElement(name = "EdocFomatType", required = true)
    protected String edocFomatType;
    @XmlElement(name = "OpNote", required = true)
    protected String opNote;
    @XmlElement(name = "EdocCopId", required = true)
    protected String edocCopId;
    @XmlElement(name = "EdocOwnerCode", required = true)
    protected String edocOwnerCode;
    @XmlElement(name = "SignUnit", required = true)
    protected String signUnit;
    @XmlElement(name = "SignTime", required = true)
    protected String signTime;
    @XmlElement(name = "EdocOwnerName")
    protected String edocOwnerName;
    @XmlElement(name = "EdocSize")
    protected String edocSize;

    /**
     * 获取edocID属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getEdocID() {
        return edocID;
    }

    /**
     * 设置edocID属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setEdocID(String value) {
        this.edocID = value;
    }

    /**
     * 获取edocCode属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getEdocCode() {
        return edocCode;
    }

    /**
     * 设置edocCode属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setEdocCode(String value) {
        this.edocCode = value;
    }

    /**
     * 获取edocFomatType属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getEdocFomatType() {
        return edocFomatType;
    }

    /**
     * 设置edocFomatType属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setEdocFomatType(String value) {
        this.edocFomatType = value;
    }

    /**
     * 获取opNote属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getOpNote() {
        return opNote;
    }

    /**
     * 设置opNote属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setOpNote(String value) {
        this.opNote = value;
    }

    /**
     * 获取edocCopId属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getEdocCopId() {
        return edocCopId;
    }

    /**
     * 设置edocCopId属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setEdocCopId(String value) {
        this.edocCopId = value;
    }

    /**
     * 获取edocOwnerCode属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getEdocOwnerCode() {
        return edocOwnerCode;
    }

    /**
     * 设置edocOwnerCode属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setEdocOwnerCode(String value) {
        this.edocOwnerCode = value;
    }

    /**
     * 获取signUnit属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getSignUnit() {
        return signUnit;
    }

    /**
     * 设置signUnit属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setSignUnit(String value) {
        this.signUnit = value;
    }

    /**
     * 获取signTime属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getSignTime() {
        return signTime;
    }

    /**
     * 设置signTime属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setSignTime(String value) {
        this.signTime = value;
    }

    /**
     * 获取edocOwnerName属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getEdocOwnerName() {
        return edocOwnerName;
    }

    /**
     * 设置edocOwnerName属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setEdocOwnerName(String value) {
        this.edocOwnerName = value;
    }

    /**
     * 获取edocSize属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getEdocSize() {
        return edocSize;
    }

    /**
     * 设置edocSize属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setEdocSize(String value) {
        this.edocSize = value;
    }

}
