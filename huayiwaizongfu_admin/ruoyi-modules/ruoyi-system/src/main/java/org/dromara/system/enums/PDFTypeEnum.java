package org.dromara.system.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * <b>请输入名称</b>
 * <pre>
 * 描述<br/>
 * 作用：；<br/>
 * 限制：；<br/>
 * </pre>
 *
 * @author 陈洋（1275）
 * @date 2025/1/15 12:18
 */
@Getter
@AllArgsConstructor
public enum PDFTypeEnum {


    ENCASEMENT("encasement", "装箱单"),
    ENCASEMENTEN("encasementEn", "装箱单（英文）"),
    CUSTOMER_LEARNANCE("custLearance", "报关单"),
    CUSTOMER_LEARNANCE_SA("custLearanceSa", "报关单销售外商"),
    INVOICE("invoice", "报关发票"),
    INVOICEEN("invoiceEn", "报关发票（英文）"),
    CONSIGNMENTBILL("consignmentBill", "托运单"),
    CONSIGNMENTBILLMAIN("consignmentBillMain", "托运单总公司"),
    EXPORT_DETAIL("exportDetail", "出口明细单"),
    INVOFIVEINONE("invoFiveInOne", "出口单证一键打印"),
    INVOFIVEINONENOD("invoFiveInOneNod", "出口单证一键打印（无明细单）"),
    SALES_CONFIRM("salesConfirm", "合同"),
    SALES_CONTRACT_REFUND("salesContractRefund", "售货合同（退税专用）"),
    SALES_CONTRACT_FOREIGN("salesContractForeign", "售货合同外商版"),
    PROFORMA_INVOICE("proformaInvoice", "形式发票"),
    PROFORMA_INVOICE_REFUND("proformaInvoiceRefund", "形式发票退税版"),
    PROFORMA_INVOICE_FOREIGN("proformaInvoiceForeign", "形式发票外商版"),
    BILLING_INFORMATION("billingInformation", "开票资料"),
    BILLING_INFORMATION_A("billingInformationA", "开票资料A"),
    PURCHASE_CONTRACT("purchaseContract", "采购合同"),
//    SETTLEMENT_EXPORT("settlementExport", "出口结算单"),
//    SETTLEMENT_EXPORT_PAYMENT("settlementExportPayment", "出口结算单（付款）"),
//    SETTLEMENT_EXPORT_FOREIGN("settlementExportForeign", "出口结算单（对外）"),
    JIESUAN("jiesuan", "出口结算单"),
    JIESUANDUIWAI("jiesuanDuiwai", "出口结算单-对外"),
    FUWUHT("fuwuht", "服务合同"),
    KAIPIAOZL("kaipiaozl", "开票资料"),
    SHOUGOUHT("shougouht", "收购合同"),
    FUKUANSQD("fukuansqd", "付款申请单"),
    SQFUKUAN("sqfukuan", "申请付款通知单"),
    SQFUKUANM("sqfukuanm", "申请付款通知单（明细）")
    ;

    private final String code;

    private final String desc;

    private final static Map<String, PDFTypeEnum> MESSAGE_TYPE_ENUM_MAP = new ConcurrentHashMap<>(PDFTypeEnum.values().length);

    static {
        for (PDFTypeEnum messageType : PDFTypeEnum.values()) {
            MESSAGE_TYPE_ENUM_MAP.put(messageType.code, messageType);
        }
    }

    public static PDFTypeEnum getByCode(String code) {
        return MESSAGE_TYPE_ENUM_MAP.get(code);
    }
}
