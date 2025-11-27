package com.project.ftcsp.dec.server.model.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 转关单集装箱表信息
 *
 * <p>TrnContainerType complex type的 Java 类。
 *
 * <p>以下模式片段指定包含在此类中的预期内容。
 *
 * <pre>
 * &lt;complexType name="TrnContainerType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="ContaNo">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="11"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="ContaSn" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ContaModel" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="4"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="SealNo" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="128"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="TransName" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="32"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="TransWeight" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="SealQty" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="4"/>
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
@XmlType(name = "TrnContainerType", propOrder = {
    "contaNo",
    "contaSn",
    "contaModel",
    "sealNo",
    "transName",
    "transWeight",
    "sealQty"
})
public class TrnContainerType {

    @XmlElement(name = "ContaNo", required = true)
    protected String contaNo;
    @XmlElement(name = "ContaSn")
    protected String contaSn;
    @XmlElement(name = "ContaModel")
    protected String contaModel;
    @XmlElement(name = "SealNo")
    protected String sealNo;
    @XmlElement(name = "TransName")
    protected String transName;
    @XmlElement(name = "TransWeight")
    protected String transWeight;
    @XmlElement(name = "SealQty")
    protected String sealQty;

    /**
     * 获取contaNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getContaNo() {
        return contaNo;
    }

    /**
     * 设置contaNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setContaNo(String value) {
        this.contaNo = value;
    }

    /**
     * 获取contaSn属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getContaSn() {
        return contaSn;
    }

    /**
     * 设置contaSn属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setContaSn(String value) {
        this.contaSn = value;
    }

    /**
     * 获取contaModel属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getContaModel() {
        return contaModel;
    }

    /**
     * 设置contaModel属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setContaModel(String value) {
        this.contaModel = value;
    }

    /**
     * 获取sealNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getSealNo() {
        return sealNo;
    }

    /**
     * 设置sealNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setSealNo(String value) {
        this.sealNo = value;
    }

    /**
     * 获取transName属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getTransName() {
        return transName;
    }

    /**
     * 设置transName属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setTransName(String value) {
        this.transName = value;
    }

    /**
     * 获取transWeight属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getTransWeight() {
        return transWeight;
    }

    /**
     * 设置transWeight属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setTransWeight(String value) {
        this.transWeight = value;
    }

    /**
     * 获取sealQty属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getSealQty() {
        return sealQty;
    }

    /**
     * 设置sealQty属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setSealQty(String value) {
        this.sealQty = value;
    }

}
