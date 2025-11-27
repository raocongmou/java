package com.project.ftcsp.dec.server.model.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 报关单签名信息
 *
 * <p>DecSignType complex type的 Java 类。
 *
 * <p>以下模式片段指定包含在此类中的预期内容。
 *
 * <pre>
 * &lt;complexType name="DecSignType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="OperType">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="1"/>
 *               &lt;pattern value="[A-G]"/>
 *               &lt;pattern value=""/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="ICCode" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="13"/>
 *               &lt;pattern value="[0-9]{13}"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="CopCode" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="18"/>
 *               &lt;pattern value=".{18}"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="OperName" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="30"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="ClientSeqNo">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="18"/>
 *               &lt;pattern value=".{18}"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="Sign">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="201"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="SignDate">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="16"/>
 *               &lt;pattern value="yyyyMMddHH"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="Certificate" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="20"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="HostId">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="10"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="BillSeqNo" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="18"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="DomainId" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="1"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="Note" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="100"/>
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
@XmlType(name = "DecSignType", propOrder = {
    "operType",
    "icCode",
    "copCode",
    "operName",
    "clientSeqNo",
    "sign",
    "signDate",
    "certificate",
    "hostId",
    "billSeqNo",
    "domainId",
    "note"
})
public class DecSignType {

    @XmlElement(name = "OperType", required = true)
    protected String operType;
    @XmlElement(name = "ICCode")
    protected String icCode;
    @XmlElement(name = "CopCode")
    protected String copCode;
    @XmlElement(name = "OperName")
    protected String operName;
    @XmlElement(name = "ClientSeqNo", required = true)
    protected String clientSeqNo;
    @XmlElement(name = "Sign", required = true)
    protected String sign;
    @XmlElement(name = "SignDate", required = true)
    protected String signDate;
    @XmlElement(name = "Certificate")
    protected String certificate;
    @XmlElement(name = "HostId", required = true)
    protected String hostId;
    @XmlElement(name = "BillSeqNo")
    protected String billSeqNo;
    @XmlElement(name = "DomainId")
    protected String domainId;
    @XmlElement(name = "Note")
    protected String note;

    /**
     * 获取operType属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getOperType() {
        return operType;
    }

    /**
     * 设置operType属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setOperType(String value) {
        this.operType = value;
    }

    /**
     * 获取icCode属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getICCode() {
        return icCode;
    }

    /**
     * 设置icCode属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setICCode(String value) {
        this.icCode = value;
    }

    /**
     * 获取copCode属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getCopCode() {
        return copCode;
    }

    /**
     * 设置copCode属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setCopCode(String value) {
        this.copCode = value;
    }

    /**
     * 获取operName属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getOperName() {
        return operName;
    }

    /**
     * 设置operName属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setOperName(String value) {
        this.operName = value;
    }

    /**
     * 获取clientSeqNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getClientSeqNo() {
        return clientSeqNo;
    }

    /**
     * 设置clientSeqNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setClientSeqNo(String value) {
        this.clientSeqNo = value;
    }

    /**
     * 获取sign属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getSign() {
        return sign;
    }

    /**
     * 设置sign属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setSign(String value) {
        this.sign = value;
    }

    /**
     * 获取signDate属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getSignDate() {
        return signDate;
    }

    /**
     * 设置signDate属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setSignDate(String value) {
        this.signDate = value;
    }

    /**
     * 获取certificate属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getCertificate() {
        return certificate;
    }

    /**
     * 设置certificate属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setCertificate(String value) {
        this.certificate = value;
    }

    /**
     * 获取hostId属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getHostId() {
        return hostId;
    }

    /**
     * 设置hostId属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setHostId(String value) {
        this.hostId = value;
    }

    /**
     * 获取billSeqNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getBillSeqNo() {
        return billSeqNo;
    }

    /**
     * 设置billSeqNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setBillSeqNo(String value) {
        this.billSeqNo = value;
    }

    /**
     * 获取domainId属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getDomainId() {
        return domainId;
    }

    /**
     * 设置domainId属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setDomainId(String value) {
        this.domainId = value;
    }

    /**
     * 获取note属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getNote() {
        return note;
    }

    /**
     * 设置note属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setNote(String value) {
        this.note = value;
    }

}
