package org.dromara.system.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Getter
@AllArgsConstructor
public enum NumberEnum {

    ZERO(0, 0),
    ONE(1, 1),
    TWO(2, 2),
    THREE(3, 3),
    FOUR(4, 4),
    FIVE(5, 5),
    SIX(6, 6),
    SEVEN(7, 7),
    EIGHT(8, 8),
    NINE(9, 9),
    TEN(10, 10);

    private final Integer code;
    private final Integer info;

    private final static Map<Integer, NumberEnum> NUMBER_ENUM_MAP = new ConcurrentHashMap<>(NumberEnum.values().length);

    static {
        for (NumberEnum messageType : NumberEnum.values()) {
            NUMBER_ENUM_MAP.put(messageType.code, messageType);
        }
    }

    public static NumberEnum getByCode(Integer code) {
        return NUMBER_ENUM_MAP.get(code);
    }

    public static Integer getInfoByCode(Integer code) {
        return getByCode(code).getInfo();
    }
}
