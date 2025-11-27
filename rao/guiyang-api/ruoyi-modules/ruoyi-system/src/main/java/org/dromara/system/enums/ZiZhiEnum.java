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
public enum ZiZhiEnum {

    YB("yb", "一般纳税人"),
    XGM("xgm", "小规模纳税人");

    private final String code;
    private final String text;

    private final static Map<String, ZiZhiEnum> ZI_ZHI_ENUM_MAP = new ConcurrentHashMap<>(ZiZhiEnum.values().length);
    private final static Map<String, String> TEXT_TO_CODE_MAP = new ConcurrentHashMap<>(ZiZhiEnum.values().length);

    static {
        for (ZiZhiEnum messageType : ZiZhiEnum.values()) {
            ZI_ZHI_ENUM_MAP.put(messageType.code, messageType);
            TEXT_TO_CODE_MAP.put(messageType.text, messageType.code);
        }
    }

    public static ZiZhiEnum getByCode(String code) {
        return ZI_ZHI_ENUM_MAP.get(code);
    }

    public static String getInfoByCode(String code) {
        return getByCode(code).getText();
    }

    public static List<String> getTextList() {
        return Arrays.stream(values())
            .map(ZiZhiEnum::getText)
            .collect(Collectors.toList());
    }

    public static String getCodeByText(String text) {
        return TEXT_TO_CODE_MAP.get(text);
    }
}
