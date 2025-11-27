package com.project.ftcsp.dec.server.model.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 使用人信息
 *
 * <p>DecUserType complex type的 Java 类。
 *
 * <p>以下模式片段指定包含在此类中的预期内容。
 *
 * <pre>
 * &lt;complexType name="DecUserType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="UseOrgPersonCode" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="20"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="UseOrgPersonTel" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="20"/>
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
@XmlType(name = "DecUserType", propOrder = {
    "useOrgPersonCode",
    "useOrgPersonTel"
})
public class DecUserType {

    @XmlElement(name = "UseOrgPersonCode")
    protected String useOrgPersonCode;
    @XmlElement(name = "UseOrgPersonTel")
    protected String useOrgPersonTel;

    /**
     * 获取useOrgPersonCode属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getUseOrgPersonCode() {
        return useOrgPersonCode;
    }

    /**
     * 设置useOrgPersonCode属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setUseOrgPersonCode(String value) {
        this.useOrgPersonCode = value;
    }

    /**
     * 获取useOrgPersonTel属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getUseOrgPersonTel() {
        return useOrgPersonTel;
    }

    /**
     * 设置useOrgPersonTel属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setUseOrgPersonTel(String value) {
        this.useOrgPersonTel = value;
    }

}
