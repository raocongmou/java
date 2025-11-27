package org.dromara.system.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Getter
@AllArgsConstructor
public enum IndustryEnum {

    JR(1L, "金融业"),
    FDC(2L, "房地产"),
    SY(3L, "商业服务"),
    MY(4L, "贸易"),
    WL(5L, "运输物流"),
    FW(6L, "服务业"),
    WH(7L, "文化传媒"),
    IT(8L, "IT/互联网"),
    QT(9L, "其他");

    private final Long code;
    private final String info;

    private final static Map<Long, IndustryEnum> INDUSTRY_ENUM_MAP = new ConcurrentHashMap<>(IndustryEnum.values().length);
    private final static Map<String, IndustryEnum> INDUSTRY_INFO_MAP = new ConcurrentHashMap<>(IndustryEnum.values().length);

    static {
        for (IndustryEnum messageType : IndustryEnum.values()) {
            INDUSTRY_ENUM_MAP.put(messageType.code, messageType);
            INDUSTRY_INFO_MAP.put(messageType.info, messageType);
        }
    }

    public static IndustryEnum getByCode(Long code) {
        return INDUSTRY_ENUM_MAP.get(code);
    }

    public static String getInfoByCode(Long code) {
        return getByCode(code).getInfo();
    }

    public static IndustryEnum getByInfo(String info) {
        return INDUSTRY_INFO_MAP.get(info);
    }

    public static Long getCodeByInfo(String info) {
        IndustryEnum industry = getByInfo(info);
        return industry != null ? industry.getCode() : null;
    }

    public static List<String> getInfoList() {
        return Arrays.stream(IndustryEnum.values())
            .map(IndustryEnum::getInfo)
            .collect(Collectors.toList());
    }

}
