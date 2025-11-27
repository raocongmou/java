package com.project.ftcsp.dec.server.model.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 申请单证
 *
 * <p>DecRequestCertType complex type的 Java 类。
 *
 * <p>以下模式片段指定包含在此类中的预期内容。
 *
 * <pre>
 * &lt;complexType name="DecRequestCertType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="AppCertCode">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="50"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="ApplOri">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="50"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="ApplCopyQuan">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="50"/>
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
@XmlType(name = "DecRequestCertType", propOrder = {
    "appCertCode",
    "applOri",
    "applCopyQuan"
})
public class DecRequestCertType {

    @XmlElement(name = "AppCertCode", required = true)
    protected String appCertCode;
    @XmlElement(name = "ApplOri", required = true)
    protected String applOri;
    @XmlElement(name = "ApplCopyQuan", required = true)
    protected String applCopyQuan;

    /**
     * 获取appCertCode属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getAppCertCode() {
        return appCertCode;
    }

    /**
     * 设置appCertCode属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setAppCertCode(String value) {
        this.appCertCode = value;
    }

    /**
     * 获取applOri属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getApplOri() {
        return applOri;
    }

    /**
     * 设置applOri属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setApplOri(String value) {
        this.applOri = value;
    }

    /**
     * 获取applCopyQuan属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getApplCopyQuan() {
        return applCopyQuan;
    }

    /**
     * 设置applCopyQuan属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setApplCopyQuan(String value) {
        this.applCopyQuan = value;
    }

}
