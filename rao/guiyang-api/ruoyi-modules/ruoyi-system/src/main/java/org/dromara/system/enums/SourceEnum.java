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
public enum SourceEnum {

    WZ(1L, "网站注册"),
    DR(2L, "导入"),
    GG(3L, "广告"),
    JS(4L, "转介绍"),
    SS(5L, "搜索引擎"),
    GS(6L, "公司资源"),
    DH(7L, "电话咨询"),
    GW(8L, "官网咨询"),
    GZH(8L, "公众号"),
    DY(8L, "抖音"),
    WX(9L, "企业微信");

    private final Long code;
    private final String info;

    private final static Map<Long, SourceEnum> SOURCE_ENUM_MAP = new ConcurrentHashMap<>(SourceEnum.values().length);
    private final static Map<String, SourceEnum> SOURCE_INFO_MAP = new ConcurrentHashMap<>(SourceEnum.values().length);

    static {
        for (SourceEnum messageType : SourceEnum.values()) {
            SOURCE_ENUM_MAP.put(messageType.code, messageType);
            SOURCE_INFO_MAP.put(messageType.info, messageType);
        }
    }

    public static SourceEnum getByCode(Long code) {
        return SOURCE_ENUM_MAP.get(code);
    }

    public static String getInfoByCode(Long code) {
        return getByCode(code).getInfo();
    }

    public static SourceEnum getByInfo(String info) {
        return SOURCE_INFO_MAP.get(info);
    }

    public static Long getCodeByInfo(String info) {
        SourceEnum source = getByInfo(info);
        return source != null ? source.getCode() : null;
    }

    public static List<String> getInfoList() {
        return Arrays.stream(SourceEnum.values())
            .map(SourceEnum::getInfo)
            .collect(Collectors.toList());
    }
}
