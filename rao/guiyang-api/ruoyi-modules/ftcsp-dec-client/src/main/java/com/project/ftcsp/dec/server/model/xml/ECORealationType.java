package com.project.ftcsp.dec.server.model.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 原产地证明项号关联关系
 *
 * <p>ECO_RealationType complex type的 Java 类。
 *
 * <p>以下模式片段指定包含在此类中的预期内容。
 *
 * <pre>
 * &lt;complexType name="ECO_RealationType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CertType">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="3"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="EcoCertNo">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="64"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="DecGNo">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="9"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="EcoGNo">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="9"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="ExtendFiled" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="255"/>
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
@XmlType(name = "ECO_RealationType", propOrder = {
    "certType",
    "ecoCertNo",
    "decGNo",
    "ecoGNo",
    "extendFiled"
})
public class ECORealationType {

    @XmlElement(name = "CertType", required = true)
    protected String certType;
    @XmlElement(name = "EcoCertNo", required = true)
    protected String ecoCertNo;
    @XmlElement(name = "DecGNo", required = true)
    protected String decGNo;
    @XmlElement(name = "EcoGNo", required = true)
    protected String ecoGNo;
    @XmlElement(name = "ExtendFiled")
    protected String extendFiled;

    /**
     * 获取certType属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getCertType() {
        return certType;
    }

    /**
     * 设置certType属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setCertType(String value) {
        this.certType = value;
    }

    /**
     * 获取ecoCertNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getEcoCertNo() {
        return ecoCertNo;
    }

    /**
     * 设置ecoCertNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setEcoCertNo(String value) {
        this.ecoCertNo = value;
    }

    /**
     * 获取decGNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getDecGNo() {
        return decGNo;
    }

    /**
     * 设置decGNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setDecGNo(String value) {
        this.decGNo = value;
    }

    /**
     * 获取ecoGNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getEcoGNo() {
        return ecoGNo;
    }

    /**
     * 设置ecoGNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setEcoGNo(String value) {
        this.ecoGNo = value;
    }

    /**
     * 获取extendFiled属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getExtendFiled() {
        return extendFiled;
    }

    /**
     * 设置extendFiled属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setExtendFiled(String value) {
        this.extendFiled = value;
    }

}
