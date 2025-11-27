package com.project.ftcsp.dec.server.model.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;



/**
 * 标记号码附件
 *
 * <p>DecMarkLobType complex type的 Java 类。
 *
 * <p>以下模式片段指定包含在此类中的预期内容。
 *
 * <pre>
 * &lt;complexType name="DecMarkLobType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="AttachName">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="80"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="AttachType" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="2"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="Attachment" type="{http://www.w3.org/2001/XMLSchema}base64Binary"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DecMarkLobType", propOrder = {
    "attachName",
    "attachType",
    "attachment"
})
public class DecMarkLobType {

    @XmlElement(name = "AttachName", required = true)
    protected String attachName;
    @XmlElement(name = "AttachType")
    protected String attachType;
    @XmlElement(name = "Attachment", required = true)
    protected byte[] attachment;

    /**
     * 获取attachName属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getAttachName() {
        return attachName;
    }

    /**
     * 设置attachName属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setAttachName(String value) {
        this.attachName = value;
    }

    /**
     * 获取attachType属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getAttachType() {
        return attachType;
    }

    /**
     * 设置attachType属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setAttachType(String value) {
        this.attachType = value;
    }

    /**
     * 获取attachment属性的值。
     *
     * @return
     *     possible object is
     *     byte[]
     */
    public byte[] getAttachment() {
        return attachment;
    }

    /**
     * 设置attachment属性的值。
     *
     * @param value
     *     allowed object is
     *     byte[]
     */
    public void setAttachment(byte[] value) {
        this.attachment = value;
    }

}
