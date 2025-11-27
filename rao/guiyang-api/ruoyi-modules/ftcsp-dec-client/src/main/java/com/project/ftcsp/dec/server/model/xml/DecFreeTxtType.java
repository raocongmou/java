package com.project.ftcsp.dec.server.model.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 报关单自由文本信息
 *
 * <p>DecFreeTxtType complex type的 Java 类。
 *
 * <p>以下模式片段指定包含在此类中的预期内容。
 *
 * <pre>
 * &lt;complexType name="DecFreeTxtType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="RelId" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="18"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="RelManNo" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="12"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="BonNo" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="32"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="VoyNo" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="32"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="DecBpNo" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="32"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="CusFie" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="8"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="DecNo" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="13"/>
 *               &lt;pattern value="[0-9]{13}"/>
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
@XmlType(name = "DecFreeTxtType", propOrder = {
    "relId",
    "relManNo",
    "bonNo",
    "voyNo",
    "decBpNo",
    "cusFie",
    "decNo"
})
public class DecFreeTxtType {

    @XmlElement(name = "RelId")
    protected String relId;
    @XmlElement(name = "RelManNo")
    protected String relManNo;
    @XmlElement(name = "BonNo")
    protected String bonNo;
    @XmlElement(name = "VoyNo")
    protected String voyNo;
    @XmlElement(name = "DecBpNo")
    protected String decBpNo;
    @XmlElement(name = "CusFie")
    protected String cusFie;
    @XmlElement(name = "DecNo")
    protected String decNo;

    /**
     * 获取relId属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getRelId() {
        return relId;
    }

    /**
     * 设置relId属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setRelId(String value) {
        this.relId = value;
    }

    /**
     * 获取relManNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getRelManNo() {
        return relManNo;
    }

    /**
     * 设置relManNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setRelManNo(String value) {
        this.relManNo = value;
    }

    /**
     * 获取bonNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getBonNo() {
        return bonNo;
    }

    /**
     * 设置bonNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setBonNo(String value) {
        this.bonNo = value;
    }

    /**
     * 获取voyNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getVoyNo() {
        return voyNo;
    }

    /**
     * 设置voyNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setVoyNo(String value) {
        this.voyNo = value;
    }

    /**
     * 获取decBpNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getDecBpNo() {
        return decBpNo;
    }

    /**
     * 设置decBpNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setDecBpNo(String value) {
        this.decBpNo = value;
    }

    /**
     * 获取cusFie属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getCusFie() {
        return cusFie;
    }

    /**
     * 设置cusFie属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setCusFie(String value) {
        this.cusFie = value;
    }

    /**
     * 获取decNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getDecNo() {
        return decNo;
    }

    /**
     * 设置decNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setDecNo(String value) {
        this.decNo = value;
    }

}
