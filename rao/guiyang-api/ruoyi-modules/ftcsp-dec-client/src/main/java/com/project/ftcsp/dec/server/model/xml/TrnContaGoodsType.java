package com.project.ftcsp.dec.server.model.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 转关单集装箱、商品关系表信息
 *
 * <p>TrnContaGoodsType complex type的 Java 类。
 *
 * <p>以下模式片段指定包含在此类中的预期内容。
 *
 * <pre>
 * &lt;complexType name="TrnContaGoodsType">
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
 *         &lt;element name="GNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="ContaGoodsCount" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="ContaGoodsWeight" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TrnContaGoodsType", propOrder = {
    "contaNo",
    "gNo",
    "contaGoodsCount",
    "contaGoodsWeight"
})
public class TrnContaGoodsType {

    @XmlElement(name = "ContaNo", required = true)
    protected String contaNo;
    @XmlElement(name = "GNo", required = true)
    protected String gNo;
    @XmlElement(name = "ContaGoodsCount", required = true)
    protected String contaGoodsCount;
    @XmlElement(name = "ContaGoodsWeight", required = true)
    protected String contaGoodsWeight;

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
     * 获取gNo属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getGNo() {
        return gNo;
    }

    /**
     * 设置gNo属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setGNo(String value) {
        this.gNo = value;
    }

    /**
     * 获取contaGoodsCount属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getContaGoodsCount() {
        return contaGoodsCount;
    }

    /**
     * 设置contaGoodsCount属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setContaGoodsCount(String value) {
        this.contaGoodsCount = value;
    }

    /**
     * 获取contaGoodsWeight属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getContaGoodsWeight() {
        return contaGoodsWeight;
    }

    /**
     * 设置contaGoodsWeight属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setContaGoodsWeight(String value) {
        this.contaGoodsWeight = value;
    }

}
