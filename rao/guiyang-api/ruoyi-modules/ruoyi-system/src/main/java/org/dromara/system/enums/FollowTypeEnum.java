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
public enum FollowTypeEnum {

    JR("1", "电话"),
    FDC("2", "上门拜访"),
    SY("3", "微信"),
    MY("4", "短信");

    private final String code;
    private final String info;

    private final static Map<String, FollowTypeEnum> FOLLOW_TYPE_ENUM_MAP = new ConcurrentHashMap<>(FollowTypeEnum.values().length);
    private final static Map<String, FollowTypeEnum> FOLLOW_TYPE_INFO_MAP = new ConcurrentHashMap<>(FollowTypeEnum.values().length);

    static {
        for (FollowTypeEnum messageType : FollowTypeEnum.values()) {
            FOLLOW_TYPE_ENUM_MAP.put(messageType.code, messageType);
            FOLLOW_TYPE_INFO_MAP.put(messageType.info, messageType);
        }
    }

    public static FollowTypeEnum getByCode(String code) {
        return FOLLOW_TYPE_ENUM_MAP.get(code);
    }

    public static String getInfoByCode(String code) {
        return getByCode(code).getInfo();
    }

    public static FollowTypeEnum getByInfo(String info) {
        return FOLLOW_TYPE_INFO_MAP.get(info);
    }

    public static String getCodeByInfo(String info) {
        FollowTypeEnum industry = getByInfo(info);
        return industry != null ? industry.getCode() : null;
    }

    public static List<String> getInfoList() {
        return Arrays.stream(FollowTypeEnum.values())
            .map(FollowTypeEnum::getInfo)
            .collect(Collectors.toList());
    }
}
