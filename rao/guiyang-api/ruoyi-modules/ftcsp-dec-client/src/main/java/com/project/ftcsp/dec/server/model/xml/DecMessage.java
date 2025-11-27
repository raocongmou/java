package com.project.ftcsp.dec.server.model.xml;

import jakarta.xml.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


/**
 * <p>anonymous complex type的 Java 类。
 *
 * <p>以下模式片段指定包含在此类中的预期内容。
 *
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="DecHead" type="{http://www.chinaport.gov.cn/dec}DecHeadType"/>
 *         &lt;element name="DecLists">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="DecList" type="{http://www.chinaport.gov.cn/dec}DecListItemType" maxOccurs="50" minOccurs="0"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="DecContainers">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="Container" type="{http://www.chinaport.gov.cn/dec}DecContainerType" maxOccurs="500" minOccurs="0"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="DecLicenseDocus">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="LicenseDocu" type="{http://www.chinaport.gov.cn/dec}DecLicenseType" maxOccurs="7" minOccurs="0"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="DecRequestCerts" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="DecRequestCert" type="{http://www.chinaport.gov.cn/dec}DecRequestCertType" maxOccurs="unbounded" minOccurs="0"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="DecOtherPacks" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="DecOtherPack" type="{http://www.chinaport.gov.cn/dec}DecOtherPackType" maxOccurs="unbounded" minOccurs="0"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="DecCopLimits" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="DecCopLimit" type="{http://www.chinaport.gov.cn/dec}DecCopLimitType" maxOccurs="unbounded" minOccurs="0"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="DecUsers" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="DecUser" type="{http://www.chinaport.gov.cn/dec}DecUserType" maxOccurs="unbounded" minOccurs="0"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="DecMarkLobs" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="DecMarkLob" type="{http://www.chinaport.gov.cn/dec}DecMarkLobType" maxOccurs="unbounded" minOccurs="0"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="DecFreeTxt" type="{http://www.chinaport.gov.cn/dec}DecFreeTxtType"/>
 *         &lt;element name="DecSign" type="{http://www.chinaport.gov.cn/dec}DecSignType"/>
 *         &lt;element name="TrnHead" type="{http://www.chinaport.gov.cn/dec}TrnHeadType" minOccurs="0"/>
 *         &lt;element name="TrnList" type="{http://www.chinaport.gov.cn/dec}TrnListType" minOccurs="0"/>
 *         &lt;element name="TrnContainers" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="TrnContainer" type="{http://www.chinaport.gov.cn/dec}TrnContainerType" maxOccurs="500" minOccurs="0"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="TrnContaGoodsList" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="TrnContaGoods" type="{http://www.chinaport.gov.cn/dec}TrnContaGoodsType" maxOccurs="unbounded" minOccurs="0"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="EdocRealation" type="{http://www.chinaport.gov.cn/dec}Edoc_RealationType" maxOccurs="10"/>
 *         &lt;element name="EcoRelation" type="{http://www.chinaport.gov.cn/dec}ECO_RealationType" maxOccurs="20" minOccurs="0"/>
 *         &lt;element name="SddTax" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="SddTaxHead">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="FileName" minOccurs="0">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;maxLength value="64"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="SeqNo" minOccurs="0">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;maxLength value="18"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="SddNo" minOccurs="0">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;maxLength value="18"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="IEFlag" minOccurs="0">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;length value="1"/>
 *                                   &lt;pattern value="[IE]"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="DeclPort" minOccurs="0">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;length value="4"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="DDate" minOccurs="0">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;maxLength value="10"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="TradeCo" minOccurs="0">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;length value="10"/>
 *                                   &lt;pattern value="[0-9]{10}"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="TradeName" minOccurs="0">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;maxLength value="70"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="InRatio" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             &lt;element name="TradeMode" minOccurs="0">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;length value="4"/>
 *                                   &lt;pattern value="[0-9]{4}"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="CutMode" minOccurs="0">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;length value="3"/>
 *                                   &lt;pattern value="[0-9]{3}"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="TransMode" minOccurs="0">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;length value="1"/>
 *                                   &lt;pattern value="[1-6]"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="FeeMark" minOccurs="0">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;length value="1"/>
 *                                   &lt;pattern value="[1-3]"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="FeeCurr" minOccurs="0">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;length value="3"/>
 *                                   &lt;pattern value=""/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="FeeRate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             &lt;element name="InsurMark" minOccurs="0">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;length value="1"/>
 *                                   &lt;pattern value="[13]"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="InsurCurr" minOccurs="0">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;length value="3"/>
 *                                   &lt;pattern value=""/>
 *                                   &lt;pattern value=""/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="InsurRate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             &lt;element name="OtherMark" minOccurs="0">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;length value="1"/>
 *                                   &lt;pattern value="[1-3]"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="OtherCurr" minOccurs="0">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;length value="3"/>
 *                                   &lt;pattern value=""/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="OtherRate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             &lt;element name="ManualNo" minOccurs="0">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;maxLength value="12"/>
 *                                   &lt;pattern value="[A-Z][0-9A-Z]{11}"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="TradeCoScc" minOccurs="0">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;length value="18"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="GrossWt" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             &lt;element name="NoteS" minOccurs="0">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;maxLength value="255"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="LegalLiability">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;maxLength value="255"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="Sign">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;maxLength value="255"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="MessId" minOccurs="0">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;maxLength value="255"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="CertSeqNo" minOccurs="0">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;maxLength value="255"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="Status" minOccurs="0">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;maxLength value="255"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="F_DATE" minOccurs="0">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;maxLength value="10"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                             &lt;element name="TAX_NO">
 *                               &lt;simpleType>
 *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                   &lt;maxLength value="18"/>
 *                                 &lt;/restriction>
 *                               &lt;/simpleType>
 *                             &lt;/element>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="SddTaxLists">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="SddTaxList" maxOccurs="50">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="GNo">
 *                                         &lt;simpleType>
 *                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                             &lt;maxLength value="9"/>
 *                                           &lt;/restriction>
 *                                         &lt;/simpleType>
 *                                       &lt;/element>
 *                                       &lt;element name="CodeTs" minOccurs="0">
 *                                         &lt;simpleType>
 *                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                             &lt;maxLength value="10"/>
 *                                           &lt;/restriction>
 *                                         &lt;/simpleType>
 *                                       &lt;/element>
 *                                       &lt;element name="GName" minOccurs="0">
 *                                         &lt;simpleType>
 *                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                             &lt;maxLength value="255"/>
 *                                           &lt;/restriction>
 *                                         &lt;/simpleType>
 *                                       &lt;/element>
 *                                       &lt;element name="OriginCountry" minOccurs="0">
 *                                         &lt;simpleType>
 *                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                             &lt;length value="3"/>
 *                                             &lt;pattern value="[0-9]{3}"/>
 *                                           &lt;/restriction>
 *                                         &lt;/simpleType>
 *                                       &lt;/element>
 *                                       &lt;element name="AgreementId" minOccurs="0">
 *                                         &lt;simpleType>
 *                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                             &lt;maxLength value="3"/>
 *                                           &lt;/restriction>
 *                                         &lt;/simpleType>
 *                                       &lt;/element>
 *                                       &lt;element name="Qty1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="Unit1" minOccurs="0">
 *                                         &lt;simpleType>
 *                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                             &lt;length value="3"/>
 *                                             &lt;pattern value="[0-9]{3}"/>
 *                                           &lt;/restriction>
 *                                         &lt;/simpleType>
 *                                       &lt;/element>
 *                                       &lt;element name="Qty2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="Unit2" minOccurs="0">
 *                                         &lt;simpleType>
 *                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                             &lt;length value="3"/>
 *                                             &lt;pattern value="[0-9]{3}"/>
 *                                           &lt;/restriction>
 *                                         &lt;/simpleType>
 *                                       &lt;/element>
 *                                       &lt;element name="TradeCurr" minOccurs="0">
 *                                         &lt;simpleType>
 *                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                             &lt;length value="3"/>
 *                                             &lt;pattern value=""/>
 *                                           &lt;/restriction>
 *                                         &lt;/simpleType>
 *                                       &lt;/element>
 *                                       &lt;element name="DeclPrice" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="DeclTotal" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="DutyMode" minOccurs="0">
 *                                         &lt;simpleType>
 *                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                             &lt;maxLength value="1"/>
 *                                             &lt;pattern value="[0-9]"/>
 *                                           &lt;/restriction>
 *                                         &lt;/simpleType>
 *                                       &lt;/element>
 *                                       &lt;element name="Antidumping" minOccurs="0">
 *                                         &lt;simpleType>
 *                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                             &lt;maxLength value="1"/>
 *                                           &lt;/restriction>
 *                                         &lt;/simpleType>
 *                                       &lt;/element>
 *                                       &lt;element name="Antisubsidy" minOccurs="0">
 *                                         &lt;simpleType>
 *                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                             &lt;maxLength value="1"/>
 *                                           &lt;/restriction>
 *                                         &lt;/simpleType>
 *                                       &lt;/element>
 *                                       &lt;element name="DutyValue" minOccurs="0">
 *                                         &lt;simpleType>
 *                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                             &lt;maxLength value="20"/>
 *                                           &lt;/restriction>
 *                                         &lt;/simpleType>
 *                                       &lt;/element>
 *                                       &lt;element name="DutyRate" minOccurs="0">
 *                                         &lt;simpleType>
 *                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                             &lt;maxLength value="20"/>
 *                                           &lt;/restriction>
 *                                         &lt;/simpleType>
 *                                       &lt;/element>
 *                                       &lt;element name="QtyDutyRate" minOccurs="0">
 *                                         &lt;simpleType>
 *                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                             &lt;maxLength value="20"/>
 *                                           &lt;/restriction>
 *                                         &lt;/simpleType>
 *                                       &lt;/element>
 *                                       &lt;element name="RegRate" minOccurs="0">
 *                                         &lt;simpleType>
 *                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                             &lt;maxLength value="20"/>
 *                                           &lt;/restriction>
 *                                         &lt;/simpleType>
 *                                       &lt;/element>
 *                                       &lt;element name="QtyRegRate" minOccurs="0">
 *                                         &lt;simpleType>
 *                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                             &lt;maxLength value="20"/>
 *                                           &lt;/restriction>
 *                                         &lt;/simpleType>
 *                                       &lt;/element>
 *                                       &lt;element name="TaxRate" minOccurs="0">
 *                                         &lt;simpleType>
 *                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                             &lt;maxLength value="20"/>
 *                                           &lt;/restriction>
 *                                         &lt;/simpleType>
 *                                       &lt;/element>
 *                                       &lt;element name="AntidumpingRate" minOccurs="0">
 *                                         &lt;simpleType>
 *                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                             &lt;maxLength value="20"/>
 *                                           &lt;/restriction>
 *                                         &lt;/simpleType>
 *                                       &lt;/element>
 *                                       &lt;element name="AntisubsidyRate" minOccurs="0">
 *                                         &lt;simpleType>
 *                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                             &lt;maxLength value="20"/>
 *                                           &lt;/restriction>
 *                                         &lt;/simpleType>
 *                                       &lt;/element>
 *                                       &lt;element name="TrashfundRate" minOccurs="0">
 *                                         &lt;simpleType>
 *                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                             &lt;maxLength value="20"/>
 *                                           &lt;/restriction>
 *                                         &lt;/simpleType>
 *                                       &lt;/element>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="SddTaxDetails">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="SddTaxDetail" maxOccurs="500">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="GNo">
 *                                         &lt;simpleType>
 *                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                             &lt;maxLength value="9"/>
 *                                           &lt;/restriction>
 *                                         &lt;/simpleType>
 *                                       &lt;/element>
 *                                       &lt;element name="TaxType">
 *                                         &lt;simpleType>
 *                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                             &lt;maxLength value="1"/>
 *                                           &lt;/restriction>
 *                                         &lt;/simpleType>
 *                                       &lt;/element>
 *                                       &lt;element name="RealTax">
 *                                         &lt;simpleType>
 *                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                                             &lt;maxLength value="20"/>
 *                                           &lt;/restriction>
 *                                         &lt;/simpleType>
 *                                       &lt;/element>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="DecRisk" type="{http://www.chinaport.gov.cn/dec}DecRiskType" minOccurs="0"/>
 *         &lt;element name="DecCopPromises" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="DecCopPromise" type="{http://www.chinaport.gov.cn/dec}DecCopPromiseType" maxOccurs="unbounded" minOccurs="0"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="DecRoyaltyFee" type="{http://www.chinaport.gov.cn/dec}DecRoyaltyFeeType" minOccurs="0"/>
 *       &lt;/sequence>
 *       &lt;attribute name="Version" type="{http://www.w3.org/2001/XMLSchema}float" fixed="4.6" />
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "decHead",
    "decLists",
    "decContainers",
    "decLicenseDocus",
    "decRequestCerts",
    "decOtherPacks",
    "decCopLimits",
    "decUsers",
    "decMarkLobs",
    "decFreeTxt",
    "decSign",
    "trnHead",
    "trnList",
    "trnContainers",
    "trnContaGoodsList",
    "edocRealation",
    "ecoRelation",
    "sddTax",
    "decRisk",
    "decCopPromises",
    "decRoyaltyFee"
})
@XmlRootElement(name = "DecMessage")
public class DecMessage {

    @XmlElement(name = "DecHead", required = true)
    protected DecHeadType decHead;
    @XmlElement(name = "DecLists", required = true)
    protected DecLists decLists;
    @XmlElement(name = "DecContainers", required = true)
    protected DecContainers decContainers;
    @XmlElement(name = "DecLicenseDocus", required = true)
    protected DecLicenseDocus decLicenseDocus;
    @XmlElement(name = "DecRequestCerts")
    protected DecRequestCerts decRequestCerts;
    @XmlElement(name = "DecOtherPacks")
    protected DecOtherPacks decOtherPacks;
    @XmlElement(name = "DecCopLimits")
    protected DecCopLimits decCopLimits;
    @XmlElement(name = "DecUsers")
    protected DecUsers decUsers;
    @XmlElement(name = "DecMarkLobs")
    protected DecMarkLobs decMarkLobs;
    @XmlElement(name = "DecFreeTxt", required = true)
    protected DecFreeTxtType decFreeTxt;
    @XmlElement(name = "DecSign", required = true)
    protected DecSignType decSign;
    @XmlElement(name = "TrnHead")
    protected TrnHeadType trnHead;
    @XmlElement(name = "TrnList")
    protected TrnListType trnList;
    @XmlElement(name = "TrnContainers")
    protected TrnContainers trnContainers;
    @XmlElement(name = "TrnContaGoodsList")
    protected TrnContaGoodsList trnContaGoodsList;
    @XmlElement(name = "EdocRealation", required = true)
    protected List<EdocRealationType> edocRealation;
    @XmlElement(name = "EcoRelation")
    protected List<ECORealationType> ecoRelation;
    @XmlElement(name = "SddTax")
    protected SddTax sddTax;
    @XmlElement(name = "DecRisk")
    protected DecRiskType decRisk;
    @XmlElement(name = "DecCopPromises")
    protected DecCopPromises decCopPromises;
    @XmlElement(name = "DecRoyaltyFee")
    protected DecRoyaltyFeeType decRoyaltyFee;
    @XmlAttribute(name = "Version")
    protected Float version;

    /**
     * 获取decHead属性的值。
     *
     * @return
     *     possible object is
     *     {@link DecHeadType }
     *
     */
    public DecHeadType getDecHead() {
        return decHead;
    }

    /**
     * 设置decHead属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link DecHeadType }
     *
     */
    public void setDecHead(DecHeadType value) {
        this.decHead = value;
    }

    /**
     * 获取decLists属性的值。
     *
     * @return
     *     possible object is
     *     {@link DecLists }
     *
     */
    public DecLists getDecLists() {
        return decLists;
    }

    /**
     * 设置decLists属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link DecLists }
     *
     */
    public void setDecLists(DecLists value) {
        this.decLists = value;
    }

    /**
     * 获取decContainers属性的值。
     *
     * @return
     *     possible object is
     *     {@link DecContainers }
     *
     */
    public DecContainers getDecContainers() {
        return decContainers;
    }

    /**
     * 设置decContainers属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link DecContainers }
     *
     */
    public void setDecContainers(DecContainers value) {
        this.decContainers = value;
    }

    /**
     * 获取decLicenseDocus属性的值。
     *
     * @return
     *     possible object is
     *     {@link DecLicenseDocus }
     *
     */
    public DecLicenseDocus getDecLicenseDocus() {
        return decLicenseDocus;
    }

    /**
     * 设置decLicenseDocus属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link DecLicenseDocus }
     *
     */
    public void setDecLicenseDocus(DecLicenseDocus value) {
        this.decLicenseDocus = value;
    }

    /**
     * 获取decRequestCerts属性的值。
     *
     * @return
     *     possible object is
     *     {@link DecRequestCerts }
     *
     */
    public DecRequestCerts getDecRequestCerts() {
        return decRequestCerts;
    }

    /**
     * 设置decRequestCerts属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link DecRequestCerts }
     *
     */
    public void setDecRequestCerts(DecRequestCerts value) {
        this.decRequestCerts = value;
    }

    /**
     * 获取decOtherPacks属性的值。
     *
     * @return
     *     possible object is
     *     {@link DecOtherPacks }
     *
     */
    public DecOtherPacks getDecOtherPacks() {
        return decOtherPacks;
    }

    /**
     * 设置decOtherPacks属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link DecOtherPacks }
     *
     */
    public void setDecOtherPacks(DecOtherPacks value) {
        this.decOtherPacks = value;
    }

    /**
     * 获取decCopLimits属性的值。
     *
     * @return
     *     possible object is
     *     {@link DecCopLimits }
     *
     */
    public DecCopLimits getDecCopLimits() {
        return decCopLimits;
    }

    /**
     * 设置decCopLimits属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link DecCopLimits }
     *
     */
    public void setDecCopLimits(DecCopLimits value) {
        this.decCopLimits = value;
    }

    /**
     * 获取decUsers属性的值。
     *
     * @return
     *     possible object is
     *     {@link DecUsers }
     *
     */
    public DecUsers getDecUsers() {
        return decUsers;
    }

    /**
     * 设置decUsers属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link DecUsers }
     *
     */
    public void setDecUsers(DecUsers value) {
        this.decUsers = value;
    }

    /**
     * 获取decMarkLobs属性的值。
     *
     * @return
     *     possible object is
     *     {@link DecMarkLobs }
     *
     */
    public DecMarkLobs getDecMarkLobs() {
        return decMarkLobs;
    }

    /**
     * 设置decMarkLobs属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link DecMarkLobs }
     *
     */
    public void setDecMarkLobs(DecMarkLobs value) {
        this.decMarkLobs = value;
    }

    /**
     * 获取decFreeTxt属性的值。
     *
     * @return
     *     possible object is
     *     {@link DecFreeTxtType }
     *
     */
    public DecFreeTxtType getDecFreeTxt() {
        return decFreeTxt;
    }

    /**
     * 设置decFreeTxt属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link DecFreeTxtType }
     *
     */
    public void setDecFreeTxt(DecFreeTxtType value) {
        this.decFreeTxt = value;
    }

    /**
     * 获取decSign属性的值。
     *
     * @return
     *     possible object is
     *     {@link DecSignType }
     *
     */
    public DecSignType getDecSign() {
        return decSign;
    }

    /**
     * 设置decSign属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link DecSignType }
     *
     */
    public void setDecSign(DecSignType value) {
        this.decSign = value;
    }

    /**
     * 获取trnHead属性的值。
     *
     * @return
     *     possible object is
     *     {@link TrnHeadType }
     *
     */
    public TrnHeadType getTrnHead() {
        return trnHead;
    }

    /**
     * 设置trnHead属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link TrnHeadType }
     *
     */
    public void setTrnHead(TrnHeadType value) {
        this.trnHead = value;
    }

    /**
     * 获取trnList属性的值。
     *
     * @return
     *     possible object is
     *     {@link TrnListType }
     *
     */
    public TrnListType getTrnList() {
        return trnList;
    }

    /**
     * 设置trnList属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link TrnListType }
     *
     */
    public void setTrnList(TrnListType value) {
        this.trnList = value;
    }

    /**
     * 获取trnContainers属性的值。
     *
     * @return
     *     possible object is
     *     {@link TrnContainers }
     *
     */
    public TrnContainers getTrnContainers() {
        return trnContainers;
    }

    /**
     * 设置trnContainers属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link TrnContainers }
     *
     */
    public void setTrnContainers(TrnContainers value) {
        this.trnContainers = value;
    }

    /**
     * 获取trnContaGoodsList属性的值。
     *
     * @return
     *     possible object is
     *     {@link TrnContaGoodsList }
     *
     */
    public TrnContaGoodsList getTrnContaGoodsList() {
        return trnContaGoodsList;
    }

    /**
     * 设置trnContaGoodsList属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link TrnContaGoodsList }
     *
     */
    public void setTrnContaGoodsList(TrnContaGoodsList value) {
        this.trnContaGoodsList = value;
    }

    /**
     * Gets the value of the edocRealation property.
     *
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the edocRealation property.
     *
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getEdocRealation().add(newItem);
     * </pre>
     *
     *
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link EdocRealationType }
     *
     *
     */
    public List<EdocRealationType> getEdocRealation() {
        if (edocRealation == null) {
            edocRealation = new ArrayList<EdocRealationType>();
        }
        return this.edocRealation;
    }

    /**
     * Gets the value of the ecoRelation property.
     *
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the ecoRelation property.
     *
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getEcoRelation().add(newItem);
     * </pre>
     *
     *
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ECORealationType }
     *
     *
     */
    public List<ECORealationType> getEcoRelation() {
        if (ecoRelation == null) {
            ecoRelation = new ArrayList<ECORealationType>();
        }
        return this.ecoRelation;
    }

    /**
     * 获取sddTax属性的值。
     *
     * @return
     *     possible object is
     *     {@link SddTax }
     *
     */
    public SddTax getSddTax() {
        return sddTax;
    }

    /**
     * 设置sddTax属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link SddTax }
     *
     */
    public void setSddTax(SddTax value) {
        this.sddTax = value;
    }

    /**
     * 获取decRisk属性的值。
     *
     * @return
     *     possible object is
     *     {@link DecRiskType }
     *
     */
    public DecRiskType getDecRisk() {
        return decRisk;
    }

    /**
     * 设置decRisk属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link DecRiskType }
     *
     */
    public void setDecRisk(DecRiskType value) {
        this.decRisk = value;
    }

    /**
     * 获取decCopPromises属性的值。
     *
     * @return
     *     possible object is
     *     {@link DecCopPromises }
     *
     */
    public DecCopPromises getDecCopPromises() {
        return decCopPromises;
    }

    /**
     * 设置decCopPromises属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link DecCopPromises }
     *
     */
    public void setDecCopPromises(DecCopPromises value) {
        this.decCopPromises = value;
    }

    /**
     * 获取decRoyaltyFee属性的值。
     *
     * @return
     *     possible object is
     *     {@link DecRoyaltyFeeType }
     *
     */
    public DecRoyaltyFeeType getDecRoyaltyFee() {
        return decRoyaltyFee;
    }

    /**
     * 设置decRoyaltyFee属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link DecRoyaltyFeeType }
     *
     */
    public void setDecRoyaltyFee(DecRoyaltyFeeType value) {
        this.decRoyaltyFee = value;
    }

    /**
     * 获取version属性的值。
     *
     * @return
     *     possible object is
     *     {@link Float }
     *
     */
    public float getVersion() {
        if (version == null) {
            return  4.6F;
        } else {
            return version;
        }
    }

    /**
     * 设置version属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link Float }
     *
     */
    public void setVersion(Float value) {
        this.version = value;
    }


    /**
     * <p>anonymous complex type的 Java 类。
     *
     * <p>以下模式片段指定包含在此类中的预期内容。
     *
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="Container" type="{http://www.chinaport.gov.cn/dec}DecContainerType" maxOccurs="500" minOccurs="0"/>
     *       &lt;/sequence>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     *
     *
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "container"
    })
    public static class DecContainers {

        @XmlElement(name = "Container")
        protected List<DecContainerType> container;

        /**
         * Gets the value of the container property.
         *
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the container property.
         *
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getContainer().add(newItem);
         * </pre>
         *
         *
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link DecContainerType }
         *
         *
         */
        public List<DecContainerType> getContainer() {
            if (container == null) {
                container = new ArrayList<DecContainerType>();
            }
            return this.container;
        }

    }


    /**
     * <p>anonymous complex type的 Java 类。
     *
     * <p>以下模式片段指定包含在此类中的预期内容。
     *
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="DecCopLimit" type="{http://www.chinaport.gov.cn/dec}DecCopLimitType" maxOccurs="unbounded" minOccurs="0"/>
     *       &lt;/sequence>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     *
     *
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "decCopLimit"
    })
    public static class DecCopLimits {

        @XmlElement(name = "DecCopLimit")
        protected List<DecCopLimitType> decCopLimit;

        /**
         * Gets the value of the decCopLimit property.
         *
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the decCopLimit property.
         *
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getDecCopLimit().add(newItem);
         * </pre>
         *
         *
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link DecCopLimitType }
         *
         *
         */
        public List<DecCopLimitType> getDecCopLimit() {
            if (decCopLimit == null) {
                decCopLimit = new ArrayList<DecCopLimitType>();
            }
            return this.decCopLimit;
        }

    }


    /**
     * <p>anonymous complex type的 Java 类。
     *
     * <p>以下模式片段指定包含在此类中的预期内容。
     *
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="DecCopPromise" type="{http://www.chinaport.gov.cn/dec}DecCopPromiseType" maxOccurs="unbounded" minOccurs="0"/>
     *       &lt;/sequence>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     *
     *
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "decCopPromise"
    })
    public static class DecCopPromises {

        @XmlElement(name = "DecCopPromise")
        protected List<DecCopPromiseType> decCopPromise;

        /**
         * Gets the value of the decCopPromise property.
         *
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the decCopPromise property.
         *
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getDecCopPromise().add(newItem);
         * </pre>
         *
         *
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link DecCopPromiseType }
         *
         *
         */
        public List<DecCopPromiseType> getDecCopPromise() {
            if (decCopPromise == null) {
                decCopPromise = new ArrayList<DecCopPromiseType>();
            }
            return this.decCopPromise;
        }

    }


    /**
     * <p>anonymous complex type的 Java 类。
     *
     * <p>以下模式片段指定包含在此类中的预期内容。
     *
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="LicenseDocu" type="{http://www.chinaport.gov.cn/dec}DecLicenseType" maxOccurs="7" minOccurs="0"/>
     *       &lt;/sequence>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     *
     *
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "licenseDocu"
    })
    public static class DecLicenseDocus {

        @XmlElement(name = "LicenseDocu")
        protected List<DecLicenseType> licenseDocu;

        /**
         * Gets the value of the licenseDocu property.
         *
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the licenseDocu property.
         *
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getLicenseDocu().add(newItem);
         * </pre>
         *
         *
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link DecLicenseType }
         *
         *
         */
        public List<DecLicenseType> getLicenseDocu() {
            if (licenseDocu == null) {
                licenseDocu = new ArrayList<DecLicenseType>();
            }
            return this.licenseDocu;
        }

    }


    /**
     * <p>anonymous complex type的 Java 类。
     *
     * <p>以下模式片段指定包含在此类中的预期内容。
     *
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="DecList" type="{http://www.chinaport.gov.cn/dec}DecListItemType" maxOccurs="50" minOccurs="0"/>
     *       &lt;/sequence>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     *
     *
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "decList"
    })
    public static class DecLists {

        @XmlElement(name = "DecList")
        protected List<DecListItemType> decList;

        /**
         * Gets the value of the decList property.
         *
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the decList property.
         *
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getDecList().add(newItem);
         * </pre>
         *
         *
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link DecListItemType }
         *
         *
         */
        public List<DecListItemType> getDecList() {
            if (decList == null) {
                decList = new ArrayList<DecListItemType>();
            }
            return this.decList;
        }

    }


    /**
     * <p>anonymous complex type的 Java 类。
     *
     * <p>以下模式片段指定包含在此类中的预期内容。
     *
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="DecMarkLob" type="{http://www.chinaport.gov.cn/dec}DecMarkLobType" maxOccurs="unbounded" minOccurs="0"/>
     *       &lt;/sequence>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     *
     *
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "decMarkLob"
    })
    public static class DecMarkLobs {

        @XmlElement(name = "DecMarkLob")
        protected List<DecMarkLobType> decMarkLob;

        /**
         * Gets the value of the decMarkLob property.
         *
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the decMarkLob property.
         *
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getDecMarkLob().add(newItem);
         * </pre>
         *
         *
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link DecMarkLobType }
         *
         *
         */
        public List<DecMarkLobType> getDecMarkLob() {
            if (decMarkLob == null) {
                decMarkLob = new ArrayList<DecMarkLobType>();
            }
            return this.decMarkLob;
        }

    }


    /**
     * <p>anonymous complex type的 Java 类。
     *
     * <p>以下模式片段指定包含在此类中的预期内容。
     *
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="DecOtherPack" type="{http://www.chinaport.gov.cn/dec}DecOtherPackType" maxOccurs="unbounded" minOccurs="0"/>
     *       &lt;/sequence>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     *
     *
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "decOtherPack"
    })
    public static class DecOtherPacks {

        @XmlElement(name = "DecOtherPack")
        protected List<DecOtherPackType> decOtherPack;

        /**
         * Gets the value of the decOtherPack property.
         *
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the decOtherPack property.
         *
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getDecOtherPack().add(newItem);
         * </pre>
         *
         *
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link DecOtherPackType }
         *
         *
         */
        public List<DecOtherPackType> getDecOtherPack() {
            if (decOtherPack == null) {
                decOtherPack = new ArrayList<DecOtherPackType>();
            }
            return this.decOtherPack;
        }

    }


    /**
     * <p>anonymous complex type的 Java 类。
     *
     * <p>以下模式片段指定包含在此类中的预期内容。
     *
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="DecRequestCert" type="{http://www.chinaport.gov.cn/dec}DecRequestCertType" maxOccurs="unbounded" minOccurs="0"/>
     *       &lt;/sequence>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     *
     *
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "decRequestCert"
    })
    public static class DecRequestCerts {

        @XmlElement(name = "DecRequestCert")
        protected List<DecRequestCertType> decRequestCert;

        /**
         * Gets the value of the decRequestCert property.
         *
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the decRequestCert property.
         *
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getDecRequestCert().add(newItem);
         * </pre>
         *
         *
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link DecRequestCertType }
         *
         *
         */
        public List<DecRequestCertType> getDecRequestCert() {
            if (decRequestCert == null) {
                decRequestCert = new ArrayList<DecRequestCertType>();
            }
            return this.decRequestCert;
        }

    }


    /**
     * <p>anonymous complex type的 Java 类。
     *
     * <p>以下模式片段指定包含在此类中的预期内容。
     *
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="DecUser" type="{http://www.chinaport.gov.cn/dec}DecUserType" maxOccurs="unbounded" minOccurs="0"/>
     *       &lt;/sequence>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     *
     *
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "decUser"
    })
    public static class DecUsers {

        @XmlElement(name = "DecUser")
        protected List<DecUserType> decUser;

        /**
         * Gets the value of the decUser property.
         *
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the decUser property.
         *
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getDecUser().add(newItem);
         * </pre>
         *
         *
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link DecUserType }
         *
         *
         */
        public List<DecUserType> getDecUser() {
            if (decUser == null) {
                decUser = new ArrayList<DecUserType>();
            }
            return this.decUser;
        }

    }


    /**
     * <p>anonymous complex type的 Java 类。
     *
     * <p>以下模式片段指定包含在此类中的预期内容。
     *
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="SddTaxHead">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="FileName" minOccurs="0">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;maxLength value="64"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="SeqNo" minOccurs="0">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;maxLength value="18"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="SddNo" minOccurs="0">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;maxLength value="18"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="IEFlag" minOccurs="0">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;length value="1"/>
     *                         &lt;pattern value="[IE]"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="DeclPort" minOccurs="0">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;length value="4"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="DDate" minOccurs="0">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;maxLength value="10"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="TradeCo" minOccurs="0">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;length value="10"/>
     *                         &lt;pattern value="[0-9]{10}"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="TradeName" minOccurs="0">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;maxLength value="70"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="InRatio" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   &lt;element name="TradeMode" minOccurs="0">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;length value="4"/>
     *                         &lt;pattern value="[0-9]{4}"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="CutMode" minOccurs="0">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;length value="3"/>
     *                         &lt;pattern value="[0-9]{3}"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="TransMode" minOccurs="0">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;length value="1"/>
     *                         &lt;pattern value="[1-6]"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="FeeMark" minOccurs="0">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;length value="1"/>
     *                         &lt;pattern value="[1-3]"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="FeeCurr" minOccurs="0">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;length value="3"/>
     *                         &lt;pattern value=""/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="FeeRate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   &lt;element name="InsurMark" minOccurs="0">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;length value="1"/>
     *                         &lt;pattern value="[13]"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="InsurCurr" minOccurs="0">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;length value="3"/>
     *                         &lt;pattern value=""/>
     *                         &lt;pattern value=""/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="InsurRate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   &lt;element name="OtherMark" minOccurs="0">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;length value="1"/>
     *                         &lt;pattern value="[1-3]"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="OtherCurr" minOccurs="0">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;length value="3"/>
     *                         &lt;pattern value=""/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="OtherRate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   &lt;element name="ManualNo" minOccurs="0">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;maxLength value="12"/>
     *                         &lt;pattern value="[A-Z][0-9A-Z]{11}"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="TradeCoScc" minOccurs="0">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;length value="18"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="GrossWt" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   &lt;element name="NoteS" minOccurs="0">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;maxLength value="255"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="LegalLiability">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;maxLength value="255"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="Sign">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;maxLength value="255"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="MessId" minOccurs="0">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;maxLength value="255"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="CertSeqNo" minOccurs="0">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;maxLength value="255"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="Status" minOccurs="0">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;maxLength value="255"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="F_DATE" minOccurs="0">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;maxLength value="10"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                   &lt;element name="TAX_NO">
     *                     &lt;simpleType>
     *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                         &lt;maxLength value="18"/>
     *                       &lt;/restriction>
     *                     &lt;/simpleType>
     *                   &lt;/element>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *         &lt;element name="SddTaxLists">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="SddTaxList" maxOccurs="50">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="GNo">
     *                               &lt;simpleType>
     *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                                   &lt;maxLength value="9"/>
     *                                 &lt;/restriction>
     *                               &lt;/simpleType>
     *                             &lt;/element>
     *                             &lt;element name="CodeTs" minOccurs="0">
     *                               &lt;simpleType>
     *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                                   &lt;maxLength value="10"/>
     *                                 &lt;/restriction>
     *                               &lt;/simpleType>
     *                             &lt;/element>
     *                             &lt;element name="GName" minOccurs="0">
     *                               &lt;simpleType>
     *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                                   &lt;maxLength value="255"/>
     *                                 &lt;/restriction>
     *                               &lt;/simpleType>
     *                             &lt;/element>
     *                             &lt;element name="OriginCountry" minOccurs="0">
     *                               &lt;simpleType>
     *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                                   &lt;length value="3"/>
     *                                   &lt;pattern value="[0-9]{3}"/>
     *                                 &lt;/restriction>
     *                               &lt;/simpleType>
     *                             &lt;/element>
     *                             &lt;element name="AgreementId" minOccurs="0">
     *                               &lt;simpleType>
     *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                                   &lt;maxLength value="3"/>
     *                                 &lt;/restriction>
     *                               &lt;/simpleType>
     *                             &lt;/element>
     *                             &lt;element name="Qty1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="Unit1" minOccurs="0">
     *                               &lt;simpleType>
     *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                                   &lt;length value="3"/>
     *                                   &lt;pattern value="[0-9]{3}"/>
     *                                 &lt;/restriction>
     *                               &lt;/simpleType>
     *                             &lt;/element>
     *                             &lt;element name="Qty2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="Unit2" minOccurs="0">
     *                               &lt;simpleType>
     *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                                   &lt;length value="3"/>
     *                                   &lt;pattern value="[0-9]{3}"/>
     *                                 &lt;/restriction>
     *                               &lt;/simpleType>
     *                             &lt;/element>
     *                             &lt;element name="TradeCurr" minOccurs="0">
     *                               &lt;simpleType>
     *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                                   &lt;length value="3"/>
     *                                   &lt;pattern value=""/>
     *                                 &lt;/restriction>
     *                               &lt;/simpleType>
     *                             &lt;/element>
     *                             &lt;element name="DeclPrice" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="DeclTotal" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="DutyMode" minOccurs="0">
     *                               &lt;simpleType>
     *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                                   &lt;maxLength value="1"/>
     *                                   &lt;pattern value="[0-9]"/>
     *                                 &lt;/restriction>
     *                               &lt;/simpleType>
     *                             &lt;/element>
     *                             &lt;element name="Antidumping" minOccurs="0">
     *                               &lt;simpleType>
     *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                                   &lt;maxLength value="1"/>
     *                                 &lt;/restriction>
     *                               &lt;/simpleType>
     *                             &lt;/element>
     *                             &lt;element name="Antisubsidy" minOccurs="0">
     *                               &lt;simpleType>
     *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                                   &lt;maxLength value="1"/>
     *                                 &lt;/restriction>
     *                               &lt;/simpleType>
     *                             &lt;/element>
     *                             &lt;element name="DutyValue" minOccurs="0">
     *                               &lt;simpleType>
     *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                                   &lt;maxLength value="20"/>
     *                                 &lt;/restriction>
     *                               &lt;/simpleType>
     *                             &lt;/element>
     *                             &lt;element name="DutyRate" minOccurs="0">
     *                               &lt;simpleType>
     *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                                   &lt;maxLength value="20"/>
     *                                 &lt;/restriction>
     *                               &lt;/simpleType>
     *                             &lt;/element>
     *                             &lt;element name="QtyDutyRate" minOccurs="0">
     *                               &lt;simpleType>
     *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                                   &lt;maxLength value="20"/>
     *                                 &lt;/restriction>
     *                               &lt;/simpleType>
     *                             &lt;/element>
     *                             &lt;element name="RegRate" minOccurs="0">
     *                               &lt;simpleType>
     *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                                   &lt;maxLength value="20"/>
     *                                 &lt;/restriction>
     *                               &lt;/simpleType>
     *                             &lt;/element>
     *                             &lt;element name="QtyRegRate" minOccurs="0">
     *                               &lt;simpleType>
     *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                                   &lt;maxLength value="20"/>
     *                                 &lt;/restriction>
     *                               &lt;/simpleType>
     *                             &lt;/element>
     *                             &lt;element name="TaxRate" minOccurs="0">
     *                               &lt;simpleType>
     *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                                   &lt;maxLength value="20"/>
     *                                 &lt;/restriction>
     *                               &lt;/simpleType>
     *                             &lt;/element>
     *                             &lt;element name="AntidumpingRate" minOccurs="0">
     *                               &lt;simpleType>
     *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                                   &lt;maxLength value="20"/>
     *                                 &lt;/restriction>
     *                               &lt;/simpleType>
     *                             &lt;/element>
     *                             &lt;element name="AntisubsidyRate" minOccurs="0">
     *                               &lt;simpleType>
     *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                                   &lt;maxLength value="20"/>
     *                                 &lt;/restriction>
     *                               &lt;/simpleType>
     *                             &lt;/element>
     *                             &lt;element name="TrashfundRate" minOccurs="0">
     *                               &lt;simpleType>
     *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                                   &lt;maxLength value="20"/>
     *                                 &lt;/restriction>
     *                               &lt;/simpleType>
     *                             &lt;/element>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *         &lt;element name="SddTaxDetails">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="SddTaxDetail" maxOccurs="500">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="GNo">
     *                               &lt;simpleType>
     *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                                   &lt;maxLength value="9"/>
     *                                 &lt;/restriction>
     *                               &lt;/simpleType>
     *                             &lt;/element>
     *                             &lt;element name="TaxType">
     *                               &lt;simpleType>
     *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                                   &lt;maxLength value="1"/>
     *                                 &lt;/restriction>
     *                               &lt;/simpleType>
     *                             &lt;/element>
     *                             &lt;element name="RealTax">
     *                               &lt;simpleType>
     *                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *                                   &lt;maxLength value="20"/>
     *                                 &lt;/restriction>
     *                               &lt;/simpleType>
     *                             &lt;/element>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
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
    @XmlType(name = "", propOrder = {
        "sddTaxHead",
        "sddTaxLists",
        "sddTaxDetails"
    })
    public static class SddTax {

        @XmlElement(name = "SddTaxHead", required = true)
        protected SddTaxHead sddTaxHead;
        @XmlElement(name = "SddTaxLists", required = true)
        protected SddTaxLists sddTaxLists;
        @XmlElement(name = "SddTaxDetails", required = true)
        protected SddTaxDetails sddTaxDetails;

        /**
         * 获取sddTaxHead属性的值。
         *
         * @return
         *     possible object is
         *     {@link SddTaxHead }
         *
         */
        public SddTaxHead getSddTaxHead() {
            return sddTaxHead;
        }

        /**
         * 设置sddTaxHead属性的值。
         *
         * @param value
         *     allowed object is
         *     {@link SddTaxHead }
         *
         */
        public void setSddTaxHead(SddTaxHead value) {
            this.sddTaxHead = value;
        }

        /**
         * 获取sddTaxLists属性的值。
         *
         * @return
         *     possible object is
         *     {@link SddTaxLists }
         *
         */
        public SddTaxLists getSddTaxLists() {
            return sddTaxLists;
        }

        /**
         * 设置sddTaxLists属性的值。
         *
         * @param value
         *     allowed object is
         *     {@link SddTaxLists }
         *
         */
        public void setSddTaxLists(SddTaxLists value) {
            this.sddTaxLists = value;
        }

        /**
         * 获取sddTaxDetails属性的值。
         *
         * @return
         *     possible object is
         *     {@link SddTaxDetails }
         *
         */
        public SddTaxDetails getSddTaxDetails() {
            return sddTaxDetails;
        }

        /**
         * 设置sddTaxDetails属性的值。
         *
         * @param value
         *     allowed object is
         *     {@link SddTaxDetails }
         *
         */
        public void setSddTaxDetails(SddTaxDetails value) {
            this.sddTaxDetails = value;
        }


        /**
         * <p>anonymous complex type的 Java 类。
         *
         * <p>以下模式片段指定包含在此类中的预期内容。
         *
         * <pre>
         * &lt;complexType>
         *   &lt;complexContent>
         *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *       &lt;sequence>
         *         &lt;element name="SddTaxDetail" maxOccurs="500">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="GNo">
         *                     &lt;simpleType>
         *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *                         &lt;maxLength value="9"/>
         *                       &lt;/restriction>
         *                     &lt;/simpleType>
         *                   &lt;/element>
         *                   &lt;element name="TaxType">
         *                     &lt;simpleType>
         *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *                         &lt;maxLength value="1"/>
         *                       &lt;/restriction>
         *                     &lt;/simpleType>
         *                   &lt;/element>
         *                   &lt;element name="RealTax">
         *                     &lt;simpleType>
         *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *                         &lt;maxLength value="20"/>
         *                       &lt;/restriction>
         *                     &lt;/simpleType>
         *                   &lt;/element>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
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
        @XmlType(name = "", propOrder = {
            "sddTaxDetail"
        })
        public static class SddTaxDetails {

            @XmlElement(name = "SddTaxDetail", required = true)
            protected List<SddTaxDetail> sddTaxDetail;

            /**
             * Gets the value of the sddTaxDetail property.
             *
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the JAXB object.
             * This is why there is not a <CODE>set</CODE> method for the sddTaxDetail property.
             *
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getSddTaxDetail().add(newItem);
             * </pre>
             *
             *
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link SddTaxDetail }
             *
             *
             */
            public List<SddTaxDetail> getSddTaxDetail() {
                if (sddTaxDetail == null) {
                    sddTaxDetail = new ArrayList<SddTaxDetail>();
                }
                return this.sddTaxDetail;
            }


            /**
             * <p>anonymous complex type的 Java 类。
             *
             * <p>以下模式片段指定包含在此类中的预期内容。
             *
             * <pre>
             * &lt;complexType>
             *   &lt;complexContent>
             *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *       &lt;sequence>
             *         &lt;element name="GNo">
             *           &lt;simpleType>
             *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
             *               &lt;maxLength value="9"/>
             *             &lt;/restriction>
             *           &lt;/simpleType>
             *         &lt;/element>
             *         &lt;element name="TaxType">
             *           &lt;simpleType>
             *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
             *               &lt;maxLength value="1"/>
             *             &lt;/restriction>
             *           &lt;/simpleType>
             *         &lt;/element>
             *         &lt;element name="RealTax">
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
            @XmlType(name = "", propOrder = {
                "gNo",
                "taxType",
                "realTax"
            })
            public static class SddTaxDetail {

                @XmlElement(name = "GNo", required = true)
                protected String gNo;
                @XmlElement(name = "TaxType", required = true)
                protected String taxType;
                @XmlElement(name = "RealTax", required = true)
                protected String realTax;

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
                 * 获取taxType属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getTaxType() {
                    return taxType;
                }

                /**
                 * 设置taxType属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setTaxType(String value) {
                    this.taxType = value;
                }

                /**
                 * 获取realTax属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getRealTax() {
                    return realTax;
                }

                /**
                 * 设置realTax属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setRealTax(String value) {
                    this.realTax = value;
                }

            }

        }


        /**
         * <p>anonymous complex type的 Java 类。
         *
         * <p>以下模式片段指定包含在此类中的预期内容。
         *
         * <pre>
         * &lt;complexType>
         *   &lt;complexContent>
         *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *       &lt;sequence>
         *         &lt;element name="FileName" minOccurs="0">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;maxLength value="64"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="SeqNo" minOccurs="0">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;maxLength value="18"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="SddNo" minOccurs="0">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;maxLength value="18"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="IEFlag" minOccurs="0">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;length value="1"/>
         *               &lt;pattern value="[IE]"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="DeclPort" minOccurs="0">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;length value="4"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="DDate" minOccurs="0">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;maxLength value="10"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="TradeCo" minOccurs="0">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;length value="10"/>
         *               &lt;pattern value="[0-9]{10}"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="TradeName" minOccurs="0">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;maxLength value="70"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="InRatio" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="TradeMode" minOccurs="0">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;length value="4"/>
         *               &lt;pattern value="[0-9]{4}"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="CutMode" minOccurs="0">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;length value="3"/>
         *               &lt;pattern value="[0-9]{3}"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="TransMode" minOccurs="0">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;length value="1"/>
         *               &lt;pattern value="[1-6]"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="FeeMark" minOccurs="0">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;length value="1"/>
         *               &lt;pattern value="[1-3]"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="FeeCurr" minOccurs="0">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;length value="3"/>
         *               &lt;pattern value=""/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="FeeRate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="InsurMark" minOccurs="0">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;length value="1"/>
         *               &lt;pattern value="[13]"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="InsurCurr" minOccurs="0">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;length value="3"/>
         *               &lt;pattern value=""/>
         *               &lt;pattern value=""/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="InsurRate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="OtherMark" minOccurs="0">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;length value="1"/>
         *               &lt;pattern value="[1-3]"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="OtherCurr" minOccurs="0">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;length value="3"/>
         *               &lt;pattern value=""/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="OtherRate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="ManualNo" minOccurs="0">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;maxLength value="12"/>
         *               &lt;pattern value="[A-Z][0-9A-Z]{11}"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="TradeCoScc" minOccurs="0">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;length value="18"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="GrossWt" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="NoteS" minOccurs="0">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;maxLength value="255"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="LegalLiability">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;maxLength value="255"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="Sign">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;maxLength value="255"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="MessId" minOccurs="0">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;maxLength value="255"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="CertSeqNo" minOccurs="0">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;maxLength value="255"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="Status" minOccurs="0">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;maxLength value="255"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="F_DATE" minOccurs="0">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;maxLength value="10"/>
         *             &lt;/restriction>
         *           &lt;/simpleType>
         *         &lt;/element>
         *         &lt;element name="TAX_NO">
         *           &lt;simpleType>
         *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *               &lt;maxLength value="18"/>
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
        @XmlType(name = "", propOrder = {
            "fileName",
            "seqNo",
            "sddNo",
            "ieFlag",
            "declPort",
            "dDate",
            "tradeCo",
            "tradeName",
            "inRatio",
            "tradeMode",
            "cutMode",
            "transMode",
            "feeMark",
            "feeCurr",
            "feeRate",
            "insurMark",
            "insurCurr",
            "insurRate",
            "otherMark",
            "otherCurr",
            "otherRate",
            "manualNo",
            "tradeCoScc",
            "grossWt",
            "noteS",
            "legalLiability",
            "sign",
            "messId",
            "certSeqNo",
            "status",
            "fdate",
            "taxno"
        })
        public static class SddTaxHead {

            @XmlElement(name = "FileName")
            protected String fileName;
            @XmlElement(name = "SeqNo")
            protected String seqNo;
            @XmlElement(name = "SddNo")
            protected String sddNo;
            @XmlElement(name = "IEFlag")
            protected String ieFlag;
            @XmlElement(name = "DeclPort")
            protected String declPort;
            @XmlElement(name = "DDate")
            protected String dDate;
            @XmlElement(name = "TradeCo")
            protected String tradeCo;
            @XmlElement(name = "TradeName")
            protected String tradeName;
            @XmlElement(name = "InRatio")
            protected String inRatio;
            @XmlElement(name = "TradeMode")
            protected String tradeMode;
            @XmlElement(name = "CutMode")
            protected String cutMode;
            @XmlElement(name = "TransMode")
            protected String transMode;
            @XmlElement(name = "FeeMark")
            protected String feeMark;
            @XmlElement(name = "FeeCurr")
            protected String feeCurr;
            @XmlElement(name = "FeeRate")
            protected String feeRate;
            @XmlElement(name = "InsurMark")
            protected String insurMark;
            @XmlElement(name = "InsurCurr")
            protected String insurCurr;
            @XmlElement(name = "InsurRate")
            protected String insurRate;
            @XmlElement(name = "OtherMark")
            protected String otherMark;
            @XmlElement(name = "OtherCurr")
            protected String otherCurr;
            @XmlElement(name = "OtherRate")
            protected String otherRate;
            @XmlElement(name = "ManualNo")
            protected String manualNo;
            @XmlElement(name = "TradeCoScc")
            protected String tradeCoScc;
            @XmlElement(name = "GrossWt")
            protected String grossWt;
            @XmlElement(name = "NoteS")
            protected String noteS;
            @XmlElement(name = "LegalLiability", required = true)
            protected String legalLiability;
            @XmlElement(name = "Sign", required = true)
            protected String sign;
            @XmlElement(name = "MessId")
            protected String messId;
            @XmlElement(name = "CertSeqNo")
            protected String certSeqNo;
            @XmlElement(name = "Status")
            protected String status;
            @XmlElement(name = "F_DATE")
            protected String fdate;
            @XmlElement(name = "TAX_NO", required = true)
            protected String taxno;

            /**
             * 获取fileName属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getFileName() {
                return fileName;
            }

            /**
             * 设置fileName属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setFileName(String value) {
                this.fileName = value;
            }

            /**
             * 获取seqNo属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getSeqNo() {
                return seqNo;
            }

            /**
             * 设置seqNo属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setSeqNo(String value) {
                this.seqNo = value;
            }

            /**
             * 获取sddNo属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getSddNo() {
                return sddNo;
            }

            /**
             * 设置sddNo属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setSddNo(String value) {
                this.sddNo = value;
            }

            /**
             * 获取ieFlag属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getIEFlag() {
                return ieFlag;
            }

            /**
             * 设置ieFlag属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setIEFlag(String value) {
                this.ieFlag = value;
            }

            /**
             * 获取declPort属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getDeclPort() {
                return declPort;
            }

            /**
             * 设置declPort属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setDeclPort(String value) {
                this.declPort = value;
            }

            /**
             * 获取dDate属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getDDate() {
                return dDate;
            }

            /**
             * 设置dDate属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setDDate(String value) {
                this.dDate = value;
            }

            /**
             * 获取tradeCo属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getTradeCo() {
                return tradeCo;
            }

            /**
             * 设置tradeCo属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setTradeCo(String value) {
                this.tradeCo = value;
            }

            /**
             * 获取tradeName属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getTradeName() {
                return tradeName;
            }

            /**
             * 设置tradeName属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setTradeName(String value) {
                this.tradeName = value;
            }

            /**
             * 获取inRatio属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getInRatio() {
                return inRatio;
            }

            /**
             * 设置inRatio属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setInRatio(String value) {
                this.inRatio = value;
            }

            /**
             * 获取tradeMode属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getTradeMode() {
                return tradeMode;
            }

            /**
             * 设置tradeMode属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setTradeMode(String value) {
                this.tradeMode = value;
            }

            /**
             * 获取cutMode属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getCutMode() {
                return cutMode;
            }

            /**
             * 设置cutMode属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setCutMode(String value) {
                this.cutMode = value;
            }

            /**
             * 获取transMode属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getTransMode() {
                return transMode;
            }

            /**
             * 设置transMode属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setTransMode(String value) {
                this.transMode = value;
            }

            /**
             * 获取feeMark属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getFeeMark() {
                return feeMark;
            }

            /**
             * 设置feeMark属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setFeeMark(String value) {
                this.feeMark = value;
            }

            /**
             * 获取feeCurr属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getFeeCurr() {
                return feeCurr;
            }

            /**
             * 设置feeCurr属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setFeeCurr(String value) {
                this.feeCurr = value;
            }

            /**
             * 获取feeRate属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getFeeRate() {
                return feeRate;
            }

            /**
             * 设置feeRate属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setFeeRate(String value) {
                this.feeRate = value;
            }

            /**
             * 获取insurMark属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getInsurMark() {
                return insurMark;
            }

            /**
             * 设置insurMark属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setInsurMark(String value) {
                this.insurMark = value;
            }

            /**
             * 获取insurCurr属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getInsurCurr() {
                return insurCurr;
            }

            /**
             * 设置insurCurr属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setInsurCurr(String value) {
                this.insurCurr = value;
            }

            /**
             * 获取insurRate属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getInsurRate() {
                return insurRate;
            }

            /**
             * 设置insurRate属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setInsurRate(String value) {
                this.insurRate = value;
            }

            /**
             * 获取otherMark属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getOtherMark() {
                return otherMark;
            }

            /**
             * 设置otherMark属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setOtherMark(String value) {
                this.otherMark = value;
            }

            /**
             * 获取otherCurr属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getOtherCurr() {
                return otherCurr;
            }

            /**
             * 设置otherCurr属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setOtherCurr(String value) {
                this.otherCurr = value;
            }

            /**
             * 获取otherRate属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getOtherRate() {
                return otherRate;
            }

            /**
             * 设置otherRate属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setOtherRate(String value) {
                this.otherRate = value;
            }

            /**
             * 获取manualNo属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getManualNo() {
                return manualNo;
            }

            /**
             * 设置manualNo属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setManualNo(String value) {
                this.manualNo = value;
            }

            /**
             * 获取tradeCoScc属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getTradeCoScc() {
                return tradeCoScc;
            }

            /**
             * 设置tradeCoScc属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setTradeCoScc(String value) {
                this.tradeCoScc = value;
            }

            /**
             * 获取grossWt属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getGrossWt() {
                return grossWt;
            }

            /**
             * 设置grossWt属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setGrossWt(String value) {
                this.grossWt = value;
            }

            /**
             * 获取noteS属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getNoteS() {
                return noteS;
            }

            /**
             * 设置noteS属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setNoteS(String value) {
                this.noteS = value;
            }

            /**
             * 获取legalLiability属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getLegalLiability() {
                return legalLiability;
            }

            /**
             * 设置legalLiability属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setLegalLiability(String value) {
                this.legalLiability = value;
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
             * 获取messId属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getMessId() {
                return messId;
            }

            /**
             * 设置messId属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setMessId(String value) {
                this.messId = value;
            }

            /**
             * 获取certSeqNo属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getCertSeqNo() {
                return certSeqNo;
            }

            /**
             * 设置certSeqNo属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setCertSeqNo(String value) {
                this.certSeqNo = value;
            }

            /**
             * 获取status属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getStatus() {
                return status;
            }

            /**
             * 设置status属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setStatus(String value) {
                this.status = value;
            }

            /**
             * 获取fdate属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getFDATE() {
                return fdate;
            }

            /**
             * 设置fdate属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setFDATE(String value) {
                this.fdate = value;
            }

            /**
             * 获取taxno属性的值。
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getTAXNO() {
                return taxno;
            }

            /**
             * 设置taxno属性的值。
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setTAXNO(String value) {
                this.taxno = value;
            }

        }


        /**
         * <p>anonymous complex type的 Java 类。
         *
         * <p>以下模式片段指定包含在此类中的预期内容。
         *
         * <pre>
         * &lt;complexType>
         *   &lt;complexContent>
         *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *       &lt;sequence>
         *         &lt;element name="SddTaxList" maxOccurs="50">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="GNo">
         *                     &lt;simpleType>
         *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *                         &lt;maxLength value="9"/>
         *                       &lt;/restriction>
         *                     &lt;/simpleType>
         *                   &lt;/element>
         *                   &lt;element name="CodeTs" minOccurs="0">
         *                     &lt;simpleType>
         *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *                         &lt;maxLength value="10"/>
         *                       &lt;/restriction>
         *                     &lt;/simpleType>
         *                   &lt;/element>
         *                   &lt;element name="GName" minOccurs="0">
         *                     &lt;simpleType>
         *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *                         &lt;maxLength value="255"/>
         *                       &lt;/restriction>
         *                     &lt;/simpleType>
         *                   &lt;/element>
         *                   &lt;element name="OriginCountry" minOccurs="0">
         *                     &lt;simpleType>
         *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *                         &lt;length value="3"/>
         *                         &lt;pattern value="[0-9]{3}"/>
         *                       &lt;/restriction>
         *                     &lt;/simpleType>
         *                   &lt;/element>
         *                   &lt;element name="AgreementId" minOccurs="0">
         *                     &lt;simpleType>
         *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *                         &lt;maxLength value="3"/>
         *                       &lt;/restriction>
         *                     &lt;/simpleType>
         *                   &lt;/element>
         *                   &lt;element name="Qty1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="Unit1" minOccurs="0">
         *                     &lt;simpleType>
         *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *                         &lt;length value="3"/>
         *                         &lt;pattern value="[0-9]{3}"/>
         *                       &lt;/restriction>
         *                     &lt;/simpleType>
         *                   &lt;/element>
         *                   &lt;element name="Qty2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="Unit2" minOccurs="0">
         *                     &lt;simpleType>
         *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *                         &lt;length value="3"/>
         *                         &lt;pattern value="[0-9]{3}"/>
         *                       &lt;/restriction>
         *                     &lt;/simpleType>
         *                   &lt;/element>
         *                   &lt;element name="TradeCurr" minOccurs="0">
         *                     &lt;simpleType>
         *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *                         &lt;length value="3"/>
         *                         &lt;pattern value=""/>
         *                       &lt;/restriction>
         *                     &lt;/simpleType>
         *                   &lt;/element>
         *                   &lt;element name="DeclPrice" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="DeclTotal" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="DutyMode" minOccurs="0">
         *                     &lt;simpleType>
         *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *                         &lt;maxLength value="1"/>
         *                         &lt;pattern value="[0-9]"/>
         *                       &lt;/restriction>
         *                     &lt;/simpleType>
         *                   &lt;/element>
         *                   &lt;element name="Antidumping" minOccurs="0">
         *                     &lt;simpleType>
         *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *                         &lt;maxLength value="1"/>
         *                       &lt;/restriction>
         *                     &lt;/simpleType>
         *                   &lt;/element>
         *                   &lt;element name="Antisubsidy" minOccurs="0">
         *                     &lt;simpleType>
         *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *                         &lt;maxLength value="1"/>
         *                       &lt;/restriction>
         *                     &lt;/simpleType>
         *                   &lt;/element>
         *                   &lt;element name="DutyValue" minOccurs="0">
         *                     &lt;simpleType>
         *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *                         &lt;maxLength value="20"/>
         *                       &lt;/restriction>
         *                     &lt;/simpleType>
         *                   &lt;/element>
         *                   &lt;element name="DutyRate" minOccurs="0">
         *                     &lt;simpleType>
         *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *                         &lt;maxLength value="20"/>
         *                       &lt;/restriction>
         *                     &lt;/simpleType>
         *                   &lt;/element>
         *                   &lt;element name="QtyDutyRate" minOccurs="0">
         *                     &lt;simpleType>
         *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *                         &lt;maxLength value="20"/>
         *                       &lt;/restriction>
         *                     &lt;/simpleType>
         *                   &lt;/element>
         *                   &lt;element name="RegRate" minOccurs="0">
         *                     &lt;simpleType>
         *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *                         &lt;maxLength value="20"/>
         *                       &lt;/restriction>
         *                     &lt;/simpleType>
         *                   &lt;/element>
         *                   &lt;element name="QtyRegRate" minOccurs="0">
         *                     &lt;simpleType>
         *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *                         &lt;maxLength value="20"/>
         *                       &lt;/restriction>
         *                     &lt;/simpleType>
         *                   &lt;/element>
         *                   &lt;element name="TaxRate" minOccurs="0">
         *                     &lt;simpleType>
         *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *                         &lt;maxLength value="20"/>
         *                       &lt;/restriction>
         *                     &lt;/simpleType>
         *                   &lt;/element>
         *                   &lt;element name="AntidumpingRate" minOccurs="0">
         *                     &lt;simpleType>
         *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *                         &lt;maxLength value="20"/>
         *                       &lt;/restriction>
         *                     &lt;/simpleType>
         *                   &lt;/element>
         *                   &lt;element name="AntisubsidyRate" minOccurs="0">
         *                     &lt;simpleType>
         *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *                         &lt;maxLength value="20"/>
         *                       &lt;/restriction>
         *                     &lt;/simpleType>
         *                   &lt;/element>
         *                   &lt;element name="TrashfundRate" minOccurs="0">
         *                     &lt;simpleType>
         *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
         *                         &lt;maxLength value="20"/>
         *                       &lt;/restriction>
         *                     &lt;/simpleType>
         *                   &lt;/element>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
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
        @XmlType(name = "", propOrder = {
            "sddTaxList"
        })
        public static class SddTaxLists {

            @XmlElement(name = "SddTaxList", required = true)
            protected List<SddTaxList> sddTaxList;

            /**
             * Gets the value of the sddTaxList property.
             *
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the JAXB object.
             * This is why there is not a <CODE>set</CODE> method for the sddTaxList property.
             *
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getSddTaxList().add(newItem);
             * </pre>
             *
             *
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link SddTaxList }
             *
             *
             */
            public List<SddTaxList> getSddTaxList() {
                if (sddTaxList == null) {
                    sddTaxList = new ArrayList<SddTaxList>();
                }
                return this.sddTaxList;
            }


            /**
             * <p>anonymous complex type的 Java 类。
             *
             * <p>以下模式片段指定包含在此类中的预期内容。
             *
             * <pre>
             * &lt;complexType>
             *   &lt;complexContent>
             *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *       &lt;sequence>
             *         &lt;element name="GNo">
             *           &lt;simpleType>
             *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
             *               &lt;maxLength value="9"/>
             *             &lt;/restriction>
             *           &lt;/simpleType>
             *         &lt;/element>
             *         &lt;element name="CodeTs" minOccurs="0">
             *           &lt;simpleType>
             *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
             *               &lt;maxLength value="10"/>
             *             &lt;/restriction>
             *           &lt;/simpleType>
             *         &lt;/element>
             *         &lt;element name="GName" minOccurs="0">
             *           &lt;simpleType>
             *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
             *               &lt;maxLength value="255"/>
             *             &lt;/restriction>
             *           &lt;/simpleType>
             *         &lt;/element>
             *         &lt;element name="OriginCountry" minOccurs="0">
             *           &lt;simpleType>
             *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
             *               &lt;length value="3"/>
             *               &lt;pattern value="[0-9]{3}"/>
             *             &lt;/restriction>
             *           &lt;/simpleType>
             *         &lt;/element>
             *         &lt;element name="AgreementId" minOccurs="0">
             *           &lt;simpleType>
             *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
             *               &lt;maxLength value="3"/>
             *             &lt;/restriction>
             *           &lt;/simpleType>
             *         &lt;/element>
             *         &lt;element name="Qty1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="Unit1" minOccurs="0">
             *           &lt;simpleType>
             *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
             *               &lt;length value="3"/>
             *               &lt;pattern value="[0-9]{3}"/>
             *             &lt;/restriction>
             *           &lt;/simpleType>
             *         &lt;/element>
             *         &lt;element name="Qty2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="Unit2" minOccurs="0">
             *           &lt;simpleType>
             *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
             *               &lt;length value="3"/>
             *               &lt;pattern value="[0-9]{3}"/>
             *             &lt;/restriction>
             *           &lt;/simpleType>
             *         &lt;/element>
             *         &lt;element name="TradeCurr" minOccurs="0">
             *           &lt;simpleType>
             *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
             *               &lt;length value="3"/>
             *               &lt;pattern value=""/>
             *             &lt;/restriction>
             *           &lt;/simpleType>
             *         &lt;/element>
             *         &lt;element name="DeclPrice" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="DeclTotal" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="DutyMode" minOccurs="0">
             *           &lt;simpleType>
             *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
             *               &lt;maxLength value="1"/>
             *               &lt;pattern value="[0-9]"/>
             *             &lt;/restriction>
             *           &lt;/simpleType>
             *         &lt;/element>
             *         &lt;element name="Antidumping" minOccurs="0">
             *           &lt;simpleType>
             *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
             *               &lt;maxLength value="1"/>
             *             &lt;/restriction>
             *           &lt;/simpleType>
             *         &lt;/element>
             *         &lt;element name="Antisubsidy" minOccurs="0">
             *           &lt;simpleType>
             *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
             *               &lt;maxLength value="1"/>
             *             &lt;/restriction>
             *           &lt;/simpleType>
             *         &lt;/element>
             *         &lt;element name="DutyValue" minOccurs="0">
             *           &lt;simpleType>
             *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
             *               &lt;maxLength value="20"/>
             *             &lt;/restriction>
             *           &lt;/simpleType>
             *         &lt;/element>
             *         &lt;element name="DutyRate" minOccurs="0">
             *           &lt;simpleType>
             *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
             *               &lt;maxLength value="20"/>
             *             &lt;/restriction>
             *           &lt;/simpleType>
             *         &lt;/element>
             *         &lt;element name="QtyDutyRate" minOccurs="0">
             *           &lt;simpleType>
             *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
             *               &lt;maxLength value="20"/>
             *             &lt;/restriction>
             *           &lt;/simpleType>
             *         &lt;/element>
             *         &lt;element name="RegRate" minOccurs="0">
             *           &lt;simpleType>
             *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
             *               &lt;maxLength value="20"/>
             *             &lt;/restriction>
             *           &lt;/simpleType>
             *         &lt;/element>
             *         &lt;element name="QtyRegRate" minOccurs="0">
             *           &lt;simpleType>
             *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
             *               &lt;maxLength value="20"/>
             *             &lt;/restriction>
             *           &lt;/simpleType>
             *         &lt;/element>
             *         &lt;element name="TaxRate" minOccurs="0">
             *           &lt;simpleType>
             *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
             *               &lt;maxLength value="20"/>
             *             &lt;/restriction>
             *           &lt;/simpleType>
             *         &lt;/element>
             *         &lt;element name="AntidumpingRate" minOccurs="0">
             *           &lt;simpleType>
             *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
             *               &lt;maxLength value="20"/>
             *             &lt;/restriction>
             *           &lt;/simpleType>
             *         &lt;/element>
             *         &lt;element name="AntisubsidyRate" minOccurs="0">
             *           &lt;simpleType>
             *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
             *               &lt;maxLength value="20"/>
             *             &lt;/restriction>
             *           &lt;/simpleType>
             *         &lt;/element>
             *         &lt;element name="TrashfundRate" minOccurs="0">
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
            @XmlType(name = "", propOrder = {
                "gNo",
                "codeTs",
                "gName",
                "originCountry",
                "agreementId",
                "qty1",
                "unit1",
                "qty2",
                "unit2",
                "tradeCurr",
                "declPrice",
                "declTotal",
                "dutyMode",
                "antidumping",
                "antisubsidy",
                "dutyValue",
                "dutyRate",
                "qtyDutyRate",
                "regRate",
                "qtyRegRate",
                "taxRate",
                "antidumpingRate",
                "antisubsidyRate",
                "trashfundRate"
            })
            public static class SddTaxList {

                @XmlElement(name = "GNo", required = true)
                protected String gNo;
                @XmlElement(name = "CodeTs")
                protected String codeTs;
                @XmlElement(name = "GName")
                protected String gName;
                @XmlElement(name = "OriginCountry")
                protected String originCountry;
                @XmlElement(name = "AgreementId")
                protected String agreementId;
                @XmlElement(name = "Qty1")
                protected String qty1;
                @XmlElement(name = "Unit1")
                protected String unit1;
                @XmlElement(name = "Qty2")
                protected String qty2;
                @XmlElement(name = "Unit2")
                protected String unit2;
                @XmlElement(name = "TradeCurr")
                protected String tradeCurr;
                @XmlElement(name = "DeclPrice")
                protected String declPrice;
                @XmlElement(name = "DeclTotal")
                protected String declTotal;
                @XmlElement(name = "DutyMode")
                protected String dutyMode;
                @XmlElement(name = "Antidumping")
                protected String antidumping;
                @XmlElement(name = "Antisubsidy")
                protected String antisubsidy;
                @XmlElement(name = "DutyValue")
                protected String dutyValue;
                @XmlElement(name = "DutyRate")
                protected String dutyRate;
                @XmlElement(name = "QtyDutyRate")
                protected String qtyDutyRate;
                @XmlElement(name = "RegRate")
                protected String regRate;
                @XmlElement(name = "QtyRegRate")
                protected String qtyRegRate;
                @XmlElement(name = "TaxRate")
                protected String taxRate;
                @XmlElement(name = "AntidumpingRate")
                protected String antidumpingRate;
                @XmlElement(name = "AntisubsidyRate")
                protected String antisubsidyRate;
                @XmlElement(name = "TrashfundRate")
                protected String trashfundRate;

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
                 * 获取codeTs属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getCodeTs() {
                    return codeTs;
                }

                /**
                 * 设置codeTs属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setCodeTs(String value) {
                    this.codeTs = value;
                }

                /**
                 * 获取gName属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getGName() {
                    return gName;
                }

                /**
                 * 设置gName属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setGName(String value) {
                    this.gName = value;
                }

                /**
                 * 获取originCountry属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getOriginCountry() {
                    return originCountry;
                }

                /**
                 * 设置originCountry属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setOriginCountry(String value) {
                    this.originCountry = value;
                }

                /**
                 * 获取agreementId属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getAgreementId() {
                    return agreementId;
                }

                /**
                 * 设置agreementId属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setAgreementId(String value) {
                    this.agreementId = value;
                }

                /**
                 * 获取qty1属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getQty1() {
                    return qty1;
                }

                /**
                 * 设置qty1属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setQty1(String value) {
                    this.qty1 = value;
                }

                /**
                 * 获取unit1属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getUnit1() {
                    return unit1;
                }

                /**
                 * 设置unit1属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setUnit1(String value) {
                    this.unit1 = value;
                }

                /**
                 * 获取qty2属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getQty2() {
                    return qty2;
                }

                /**
                 * 设置qty2属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setQty2(String value) {
                    this.qty2 = value;
                }

                /**
                 * 获取unit2属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getUnit2() {
                    return unit2;
                }

                /**
                 * 设置unit2属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setUnit2(String value) {
                    this.unit2 = value;
                }

                /**
                 * 获取tradeCurr属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getTradeCurr() {
                    return tradeCurr;
                }

                /**
                 * 设置tradeCurr属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setTradeCurr(String value) {
                    this.tradeCurr = value;
                }

                /**
                 * 获取declPrice属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getDeclPrice() {
                    return declPrice;
                }

                /**
                 * 设置declPrice属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setDeclPrice(String value) {
                    this.declPrice = value;
                }

                /**
                 * 获取declTotal属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getDeclTotal() {
                    return declTotal;
                }

                /**
                 * 设置declTotal属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setDeclTotal(String value) {
                    this.declTotal = value;
                }

                /**
                 * 获取dutyMode属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getDutyMode() {
                    return dutyMode;
                }

                /**
                 * 设置dutyMode属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setDutyMode(String value) {
                    this.dutyMode = value;
                }

                /**
                 * 获取antidumping属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getAntidumping() {
                    return antidumping;
                }

                /**
                 * 设置antidumping属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setAntidumping(String value) {
                    this.antidumping = value;
                }

                /**
                 * 获取antisubsidy属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getAntisubsidy() {
                    return antisubsidy;
                }

                /**
                 * 设置antisubsidy属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setAntisubsidy(String value) {
                    this.antisubsidy = value;
                }

                /**
                 * 获取dutyValue属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getDutyValue() {
                    return dutyValue;
                }

                /**
                 * 设置dutyValue属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setDutyValue(String value) {
                    this.dutyValue = value;
                }

                /**
                 * 获取dutyRate属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getDutyRate() {
                    return dutyRate;
                }

                /**
                 * 设置dutyRate属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setDutyRate(String value) {
                    this.dutyRate = value;
                }

                /**
                 * 获取qtyDutyRate属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getQtyDutyRate() {
                    return qtyDutyRate;
                }

                /**
                 * 设置qtyDutyRate属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setQtyDutyRate(String value) {
                    this.qtyDutyRate = value;
                }

                /**
                 * 获取regRate属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getRegRate() {
                    return regRate;
                }

                /**
                 * 设置regRate属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setRegRate(String value) {
                    this.regRate = value;
                }

                /**
                 * 获取qtyRegRate属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getQtyRegRate() {
                    return qtyRegRate;
                }

                /**
                 * 设置qtyRegRate属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setQtyRegRate(String value) {
                    this.qtyRegRate = value;
                }

                /**
                 * 获取taxRate属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getTaxRate() {
                    return taxRate;
                }

                /**
                 * 设置taxRate属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setTaxRate(String value) {
                    this.taxRate = value;
                }

                /**
                 * 获取antidumpingRate属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getAntidumpingRate() {
                    return antidumpingRate;
                }

                /**
                 * 设置antidumpingRate属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setAntidumpingRate(String value) {
                    this.antidumpingRate = value;
                }

                /**
                 * 获取antisubsidyRate属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getAntisubsidyRate() {
                    return antisubsidyRate;
                }

                /**
                 * 设置antisubsidyRate属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setAntisubsidyRate(String value) {
                    this.antisubsidyRate = value;
                }

                /**
                 * 获取trashfundRate属性的值。
                 *
                 * @return
                 *     possible object is
                 *     {@link String }
                 *
                 */
                public String getTrashfundRate() {
                    return trashfundRate;
                }

                /**
                 * 设置trashfundRate属性的值。
                 *
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *
                 */
                public void setTrashfundRate(String value) {
                    this.trashfundRate = value;
                }

            }

        }

    }


    /**
     * <p>anonymous complex type的 Java 类。
     *
     * <p>以下模式片段指定包含在此类中的预期内容。
     *
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="TrnContaGoods" type="{http://www.chinaport.gov.cn/dec}TrnContaGoodsType" maxOccurs="unbounded" minOccurs="0"/>
     *       &lt;/sequence>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     *
     *
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "trnContaGoods"
    })
    public static class TrnContaGoodsList {

        @XmlElement(name = "TrnContaGoods")
        protected List<TrnContaGoodsType> trnContaGoods;

        /**
         * Gets the value of the trnContaGoods property.
         *
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the trnContaGoods property.
         *
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getTrnContaGoods().add(newItem);
         * </pre>
         *
         *
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link TrnContaGoodsType }
         *
         *
         */
        public List<TrnContaGoodsType> getTrnContaGoods() {
            if (trnContaGoods == null) {
                trnContaGoods = new ArrayList<TrnContaGoodsType>();
            }
            return this.trnContaGoods;
        }

    }


    /**
     * <p>anonymous complex type的 Java 类。
     *
     * <p>以下模式片段指定包含在此类中的预期内容。
     *
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="TrnContainer" type="{http://www.chinaport.gov.cn/dec}TrnContainerType" maxOccurs="500" minOccurs="0"/>
     *       &lt;/sequence>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     *
     *
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "trnContainer"
    })
    public static class TrnContainers {

        @XmlElement(name = "TrnContainer")
        protected List<TrnContainerType> trnContainer;

        /**
         * Gets the value of the trnContainer property.
         *
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the trnContainer property.
         *
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getTrnContainer().add(newItem);
         * </pre>
         *
         *
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link TrnContainerType }
         *
         *
         */
        public List<TrnContainerType> getTrnContainer() {
            if (trnContainer == null) {
                trnContainer = new ArrayList<TrnContainerType>();
            }
            return this.trnContainer;
        }

    }

}
