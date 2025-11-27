package com.project.ftcsp.dec.server.model.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 报关单随附单证信息
 *
 * <p>DecLicenseType complex type的 Java 类。
 *
 * <p>以下模式片段指定包含在此类中的预期内容。
 *
 * <pre>
 * &lt;complexType name="DecLicenseType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="DocuCode">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="1"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="CertCode">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="32"/>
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
@XmlType(name = "DecLicenseType", propOrder = {
    "docuCode",
    "certCode"
})
public class DecLicenseType {

    @XmlElement(name = "DocuCode", required = true)
    protected String docuCode;
    @XmlElement(name = "CertCode", required = true)
    protected String certCode;

    /**
     * 获取docuCode属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getDocuCode() {
        return docuCode;
    }

    /**
     * 设置docuCode属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setDocuCode(String value) {
        this.docuCode = value;
    }

    /**
     * 获取certCode属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getCertCode() {
        return certCode;
    }

    /**
     * 设置certCode属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setCertCode(String value) {
        this.certCode = value;
    }

}
