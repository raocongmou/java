package org.dromara.system.enums;


import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Getter
@AllArgsConstructor
public enum YesNoEnum {


    YES(1L, "是"),
    NO(0L, "否");

    private final Long code;
    private final String info;

    private final static Map<Long, YesNoEnum> YES_NO_ENUM_MAP = new ConcurrentHashMap<>(YesNoEnum.values().length);

    static {
        for (YesNoEnum messageType : YesNoEnum.values()) {
            YES_NO_ENUM_MAP.put(messageType.code, messageType);
        }
    }

    public static YesNoEnum getByCode(Long code) {
        return YES_NO_ENUM_MAP.get(code);
    }

    public static String getInfoByCode(Long code) {
        return getByCode(code).getInfo();
    }
}
