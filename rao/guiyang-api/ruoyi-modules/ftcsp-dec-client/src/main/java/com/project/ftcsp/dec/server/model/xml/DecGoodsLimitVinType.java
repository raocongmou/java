package com.project.ftcsp.dec.server.model.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 许可证Vin
 *
 * <p>DecGoodsLimitVinType complex type的 Java 类。
 *
 * <p>以下模式片段指定包含在此类中的预期内容。
 *
 * <pre>
 * &lt;complexType name="DecGoodsLimitVinType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="LicenceNo">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="40"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="LicTypeCode">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="5"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="VinNo">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="5"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="BillLadDate" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="19"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="QualityQgp" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="100"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="MotorNo" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="100"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="VinCode" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="20"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="ChassisNo" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="20"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="InvoiceNum" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="19"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="ProdCnnm" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="500"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="ProdEnnm" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="500"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="ModelEn" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="500"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="PricePerUnit" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="14"/>
 *             &lt;/restriction>
 *           &lt;/simpleType>
 *         &lt;/element>
 *         &lt;element name="InvoiceNo" minOccurs="0">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="30"/>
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
@XmlType(name = "DecGoodsLimitVinType", propOrder = {
    "licenceNo",
    "licTypeCode",
    "vinNo",
    "billLadDate",
    "qualityQgp",
    "motorNo",
    "vinCode",
    "chassisNo",
    "invoiceNum",
    "prodCnnm",
    "prodEnnm",
    "modelEn",
    "pricePerUnit",
    "invoiceNo"
})
public class DecGoodsLimitVinType {

    @XmlElement(name = "LicenceNo", required = true)
    protected String licenceNo;
    @XmlElement(name = "LicTypeCode", required = true)
    protected String licTypeCode;
    @XmlElement(name = "VinNo", required = true)
    protected String vinNo;
    @XmlElement(name = "BillLadDate")
    protected String billLadDate;
    @XmlElement(name = "QualityQgp")
    protected String qualityQgp;
    @XmlElement(name = "MotorNo")
    protected String motorNo;
    @XmlElement(name = "VinCode")
    protected String vinCode;
    @XmlElement(name = "ChassisNo")
    protected String chassisNo;
    @XmlElement(name = "InvoiceNum")
    protected String invoiceNum;
    @XmlElement(name = "ProdCnnm")
    protected String prodCnnm;
    @XmlElement(name = "ProdEnnm")
    protected String prodEnnm;
    @XmlElement(name = "ModelEn")
    protected String modelEn;
    @XmlElement(name = "PricePerUnit")
    protected String pricePerUnit;
    @XmlElement(name = "InvoiceNo")
    protected String invoiceNo;

    /**
     * 获取licenceNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getLicenceNo() {
        return licenceNo;
    }

    /**
     * 设置licenceNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setLicenceNo(String value) {
        this.licenceNo = value;
    }

    /**
     * 获取licTypeCode属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getLicTypeCode() {
        return licTypeCode;
    }

    /**
     * 设置licTypeCode属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setLicTypeCode(String value) {
        this.licTypeCode = value;
    }

    /**
     * 获取vinNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getVinNo() {
        return vinNo;
    }

    /**
     * 设置vinNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setVinNo(String value) {
        this.vinNo = value;
    }

    /**
     * 获取billLadDate属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getBillLadDate() {
        return billLadDate;
    }

    /**
     * 设置billLadDate属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setBillLadDate(String value) {
        this.billLadDate = value;
    }

    /**
     * 获取qualityQgp属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getQualityQgp() {
        return qualityQgp;
    }

    /**
     * 设置qualityQgp属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setQualityQgp(String value) {
        this.qualityQgp = value;
    }

    /**
     * 获取motorNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getMotorNo() {
        return motorNo;
    }

    /**
     * 设置motorNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setMotorNo(String value) {
        this.motorNo = value;
    }

    /**
     * 获取vinCode属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getVinCode() {
        return vinCode;
    }

    /**
     * 设置vinCode属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setVinCode(String value) {
        this.vinCode = value;
    }

    /**
     * 获取chassisNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getChassisNo() {
        return chassisNo;
    }

    /**
     * 设置chassisNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setChassisNo(String value) {
        this.chassisNo = value;
    }

    /**
     * 获取invoiceNum属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getInvoiceNum() {
        return invoiceNum;
    }

    /**
     * 设置invoiceNum属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setInvoiceNum(String value) {
        this.invoiceNum = value;
    }

    /**
     * 获取prodCnnm属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getProdCnnm() {
        return prodCnnm;
    }

    /**
     * 设置prodCnnm属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setProdCnnm(String value) {
        this.prodCnnm = value;
    }

    /**
     * 获取prodEnnm属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getProdEnnm() {
        return prodEnnm;
    }

    /**
     * 设置prodEnnm属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setProdEnnm(String value) {
        this.prodEnnm = value;
    }

    /**
     * 获取modelEn属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getModelEn() {
        return modelEn;
    }

    /**
     * 设置modelEn属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setModelEn(String value) {
        this.modelEn = value;
    }

    /**
     * 获取pricePerUnit属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getPricePerUnit() {
        return pricePerUnit;
    }

    /**
     * 设置pricePerUnit属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setPricePerUnit(String value) {
        this.pricePerUnit = value;
    }

    /**
     * 获取invoiceNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getInvoiceNo() {
        return invoiceNo;
    }

    /**
     * 设置invoiceNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setInvoiceNo(String value) {
        this.invoiceNo = value;
    }

}
