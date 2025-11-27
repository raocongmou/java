package com.project.ftcsp.dec.server.model.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 企业承诺信息
 *
 * <p>DecCopPromiseType complex type的 Java 类。
 *
 * <p>以下模式片段指定包含在此类中的预期内容。
 *
 * <pre>
 * &lt;complexType name="DecCopPromiseType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="DeclaratioMaterialCode">
 *           &lt;simpleType>
 *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *               &lt;maxLength value="10"/>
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
@XmlType(name = "DecCopPromiseType", propOrder = {
    "declaratioMaterialCode"
})
public class DecCopPromiseType {

    @XmlElement(name = "DeclaratioMaterialCode", required = true)
    protected String declaratioMaterialCode;

    /**
     * 获取declaratioMaterialCode属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getDeclaratioMaterialCode() {
        return declaratioMaterialCode;
    }

    /**
     * 设置declaratioMaterialCode属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setDeclaratioMaterialCode(String value) {
        this.declaratioMaterialCode = value;
    }

}
