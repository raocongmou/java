package org.dromara.system.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Getter
@AllArgsConstructor
public enum IeTransportcotItemEnum {

    TRANSPORTCOT_ITEM("3","运输公司资料"),
    INSURCOT("2","保险公司资料"),

    ;



    private final String code;

    private final String desc;

    private final static Map<String, IeTransportcotItemEnum> MESSAGE_TYPE_ENUM_MAP = new ConcurrentHashMap<>(IeTransportcotItemEnum.values().length);

    static {
        for (IeTransportcotItemEnum messageType : IeTransportcotItemEnum.values()) {
            MESSAGE_TYPE_ENUM_MAP.put(messageType.code, messageType);
        }
    }

    public static IeTransportcotItemEnum getByCode(String code) {
        return MESSAGE_TYPE_ENUM_MAP.get(code);
    }
}
