package com.project.ftcsp.dec.server.model.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 其他包装信息
 *
 * <p>DecOtherPackType complex type的 Java 类。
 *
 * <p>以下模式片段指定包含在此类中的预期内容。
 *
 * <pre>
 * &lt;complexType name="DecOtherPackType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="PackQty">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="20"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="PackType">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="2"/>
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
@XmlType(name = "DecOtherPackType", propOrder = {
    "packQty",
    "packType"
})
public class DecOtherPackType {

    @XmlElement(name = "PackQty", required = true)
    protected String packQty;
    @XmlElement(name = "PackType", required = true)
    protected String packType;

    /**
     * 获取packQty属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getPackQty() {
        return packQty;
    }

    /**
     * 设置packQty属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setPackQty(String value) {
        this.packQty = value;
    }

    /**
     * 获取packType属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getPackType() {
        return packType;
    }

    /**
     * 设置packType属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setPackType(String value) {
        this.packType = value;
    }

}
