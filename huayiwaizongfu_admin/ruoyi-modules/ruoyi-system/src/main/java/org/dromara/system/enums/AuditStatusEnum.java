package org.dromara.system.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;



@Getter
@AllArgsConstructor
public enum AuditStatusEnum {


    D1("D1","审批后修改"),
    Y("Y","审批同意"),
    N("N","审批不同意"),
    S("S","申请审批"),
    S1("S1","异常申请审批"),
    UN("UN","同意撤消"),
    UP("UP","上报"),
    Y1("Y1","异常审批同意"),
    N1("N1","异常审批不同意"),
    U1("U1","异常审批上报"),
    UA("UA","异常同意撤消"),
    Y2("Y2","同意(无需审批)"),
    D("D","未申请审批")

    ;



    private final String code;

    private final String desc;

    private final static Map<String, AuditStatusEnum> MESSAGE_TYPE_ENUM_MAP = new ConcurrentHashMap<>(AuditStatusEnum.values().length);

    static {
        for (AuditStatusEnum messageType : AuditStatusEnum.values()) {
            MESSAGE_TYPE_ENUM_MAP.put(messageType.code, messageType);
        }
    }

    public static AuditStatusEnum getByCode(String code) {
        return MESSAGE_TYPE_ENUM_MAP.get(code);
    }
}
