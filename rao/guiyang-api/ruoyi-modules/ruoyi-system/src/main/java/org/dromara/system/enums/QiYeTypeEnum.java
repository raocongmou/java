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
public enum QiYeTypeEnum {

    SCQY("scqy", "生产企业"),
    WMQY("wmqy", "外贸企业");

    private final String code;
    private final String text;

    private final static Map<String, QiYeTypeEnum> QI_YE_TYPE_ENUM_MAP = new ConcurrentHashMap<>(QiYeTypeEnum.values().length);
    private final static Map<String, String> TEXT_TO_CODE_MAP = new ConcurrentHashMap<>(QiYeTypeEnum.values().length);

    static {
        for (QiYeTypeEnum messageType : QiYeTypeEnum.values()) {
            QI_YE_TYPE_ENUM_MAP.put(messageType.code, messageType);
            TEXT_TO_CODE_MAP.put(messageType.text, messageType.code);
        }
    }

    public static QiYeTypeEnum getByCode(String code) {
        return QI_YE_TYPE_ENUM_MAP.get(code);
    }

    public static String getInfoByCode(String code) {
        return getByCode(code).getText();
    }

    public static List<String> getTextList() {
        return Arrays.stream(values())
            .map(QiYeTypeEnum::getText)
            .collect(Collectors.toList());
    }

    public static String getCodeByText(String text) {
        return TEXT_TO_CODE_MAP.get(text);
    }
}
