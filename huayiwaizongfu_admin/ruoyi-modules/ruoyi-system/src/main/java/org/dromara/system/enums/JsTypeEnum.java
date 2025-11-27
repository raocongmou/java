package org.dromara.system.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Getter
@AllArgsConstructor
public enum JsTypeEnum {

    R("R", "手续费率(报关RMB)"),
    S("S", "手续费率"),
    K("K", "手续费率(开票RMB)"),
    D("D", "买断价(固定)"),
    M("M", "买断价");

    private final String code;
    private final String info;

    private final static Map<String, JsTypeEnum> JS_TYPE_ENUM_MAP = new ConcurrentHashMap<>(YesNoEnum.values().length);

    static {
        for (JsTypeEnum messageType : JsTypeEnum.values()) {
            JS_TYPE_ENUM_MAP.put(messageType.code, messageType);
        }
    }

    public static JsTypeEnum getByCode(String code) {
        return JS_TYPE_ENUM_MAP.get(code);
    }

    public static String getInfoByCode(String code) {
        return getByCode(code).getInfo();
    }
}
