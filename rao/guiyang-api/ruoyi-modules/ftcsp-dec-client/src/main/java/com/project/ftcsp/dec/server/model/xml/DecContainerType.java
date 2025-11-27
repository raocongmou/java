package com.project.ftcsp.dec.server.model.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 报关单集装箱信息
 *
 * <p>DecContainerType complex type的 Java 类。
 *
 * <p>以下模式片段指定包含在此类中的预期内容。
 *
 * <pre>
 * &lt;complexType name="DecContainerType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="ContainerId">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="11"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="ContainerMd">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="32"/>
 *               &lt;pattern value=""/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="GoodsNo" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="255"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="LclFlag" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;length value="1"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="GoodsContaWt" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="ContainerWt" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DecContainerType", propOrder = {
        "containerId",
        "containerMd",
        "goodsNo",
        "lclFlag",
        "goodsContaWt",
        "containerWt"
})
public class DecContainerType {

    @XmlElement(name = "ContainerId", required = true)
    protected String containerId;
    @XmlElement(name = "ContainerMd", required = true)
    protected String containerMd;
    @XmlElement(name = "GoodsNo")
    protected String goodsNo;
    @XmlElement(name = "LclFlag")
    protected String lclFlag;
    @XmlElement(name = "GoodsContaWt")
    protected String goodsContaWt;
    @XmlElement(name = "ContainerWt")
    protected String containerWt;

    /**
     * 获取containerId属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getContainerId() {
        return containerId;
    }

    /**
     * 设置containerId属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setContainerId(String value) {
        this.containerId = value;
    }

    /**
     * 获取containerMd属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getContainerMd() {
        return containerMd;
    }

    /**
     * 设置containerMd属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setContainerMd(String value) {
        this.containerMd = value;
    }

    /**
     * 获取goodsNo属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getGoodsNo() {
        return goodsNo;
    }

    /**
     * 设置goodsNo属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setGoodsNo(String value) {
        this.goodsNo = value;
    }

    /**
     * 获取lclFlag属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getLclFlag() {
        return lclFlag;
    }

    /**
     * 设置lclFlag属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setLclFlag(String value) {
        this.lclFlag = value;
    }

    /**
     * 获取goodsContaWt属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getGoodsContaWt() {
        return goodsContaWt;
    }

    /**
     * 设置goodsContaWt属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setGoodsContaWt(String value) {
        this.goodsContaWt = value;
    }

    /**
     * 获取containerWt属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getContainerWt() {
        return containerWt == null ? "0" : containerWt.trim().equals("") ? "0" : containerWt.trim();
    }

    /**
     * 设置containerWt属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setContainerWt(String value) {
        this.containerWt = value;
    }

}
