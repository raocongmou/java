package com.project.ftcsp.dec.server.model.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 企业资质信息
 *
 * <p>DecCopLimitType complex type的 Java 类。
 *
 * <p>以下模式片段指定包含在此类中的预期内容。
 *
 * <pre>
 * &lt;complexType name="DecCopLimitType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="EntQualifNo" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="40"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="EntQualifTypeCode">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="5"/>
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
@XmlType(name = "DecCopLimitType", propOrder = {
    "entQualifNo",
    "entQualifTypeCode"
})
public class DecCopLimitType {

    @XmlElement(name = "EntQualifNo")
    protected String entQualifNo;
    @XmlElement(name = "EntQualifTypeCode", required = true)
    protected String entQualifTypeCode;

    /**
     * 获取entQualifNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getEntQualifNo() {
        return entQualifNo;
    }

    /**
     * 设置entQualifNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setEntQualifNo(String value) {
        this.entQualifNo = value;
    }

    /**
     * 获取entQualifTypeCode属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getEntQualifTypeCode() {
        return entQualifTypeCode;
    }

    /**
     * 设置entQualifTypeCode属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setEntQualifTypeCode(String value) {
        this.entQualifTypeCode = value;
    }

}
