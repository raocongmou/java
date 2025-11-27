package org.dromara.system.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Getter
@AllArgsConstructor
public enum ContactBlackListTypeEnum {

    //DELAYCUS
    //GCHMD
    //YCML
    //HZSHMD
    //WSHMD
    // 非实时结汇
    DELAYCUS("DELAYCUS", "FK06"),
    // 工厂黑名单
    GCHMD("GCHMD", "FK03"),
    // 验厂名录
    YCML("YCML", "FK02"),
    // 合作商黑名单
    HZSHMD("HZSHMD", "FK04"),
    // 外商黑名单
    WSHMD("WSHMD", "FK05");


    private final String code;

    private final String desc;

    private final static Map<String, ContactBlackListTypeEnum> MESSAGE_TYPE_ENUM_MAP = new ConcurrentHashMap<>(ContactBlackListTypeEnum.values().length);

    static {
        for (ContactBlackListTypeEnum messageType : ContactBlackListTypeEnum.values()) {
            MESSAGE_TYPE_ENUM_MAP.put(messageType.code, messageType);
        }
    }

    public static ContactBlackListTypeEnum getByCode(String code) {
        return MESSAGE_TYPE_ENUM_MAP.get(code);
    }
}
