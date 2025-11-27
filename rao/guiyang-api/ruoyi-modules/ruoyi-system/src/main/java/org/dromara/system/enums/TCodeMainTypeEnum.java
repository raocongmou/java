package org.dromara.system.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
*
 * @description:  海关基础数据类型枚举
 * @author: 陈洋(1275)
 * @date: 2025/1/10 15:20
 * @param:
 * @return:
 */
@Getter
@AllArgsConstructor
public enum TCodeMainTypeEnum {


    OPENPORT("OpenPort", "港口"),

    PORT("Port", "口岸"),

    DOMESNICREGION("DomesticRegion", "国内地区"),

    DOCSTATUS("DocStatus", "单据状态"),

    ORIGIN("Origin", "原产地地区"),

    REGION("Region", "国内地区"),

    TAXMODE("TaxMode", "征免性质"),

    INSPECTORG("InspectOrg", "检验检疫机构"),

    RELATEDREASON("RelatedReason", "关联理由"),

    SUPERVISE("Supervise", "监管方式"),

    CARGOOATTRIBUTE("CargoAttribute", "货物属性"),

    DLVTERM("Dlvterm", "成交方式"),

    TAXREDUCTION("TaxReduction", "征减免税方式"),

    USE("Use", "用途"),

    CUSTOMS("Customs", "关区代码"),

    TRANSMOD("TransMode", "运输方式"),

    COUNTRY("Country", "国别地区"),

    PACKAGE("package", "包装种类"),

    UNIT("Unit", "计量单位"),

    YWLX("ywlx", "业务类型"),

    CURRENCY("Currency", "货币"),

    LICENSETYPE("LicenseType", "企业产品许可类别"),

    CONTAINER("Container", "集装箱规格"),

    DANGERPACKAGE("DangerPackage", "危包规格"),

    CONTROLMA("ControlMa", "监管条件"),

    CIQCODE("CIQcode", "检验检疫"),





    ;

    private final String code;

    private final String desc;

    private final static Map<String, TCodeMainTypeEnum> MESSAGE_TYPE_ENUM_MAP = new ConcurrentHashMap<>(TCodeMainTypeEnum.values().length);

    static {
        for (TCodeMainTypeEnum messageType : TCodeMainTypeEnum.values()) {
            MESSAGE_TYPE_ENUM_MAP.put(messageType.code, messageType);
        }
    }

    public static TCodeMainTypeEnum getByCode(String code) {
        return MESSAGE_TYPE_ENUM_MAP.get(code);
    }

}
