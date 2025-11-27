package org.dromara.system.dto;

import lombok.Data;

import java.util.Date;


@Data
public class LogChange {
    /**
     * 字段英文名
     */
    private String fieldName;

    /**
     * 字段中文名
     */
    private String chineseName;

    /**
     * 变更前的值
     */
    private Object oldValue;

    /**
     * 变更后的值
     */
    private Object newValue;

    /**
     * 变更前值的显示文本
     */
    private String oldValueDisplay;

    /**
     * 变更后值的显示文本
     */
    private String newValueDisplay;

    /**
     * 字段显示顺序
     */
    private Integer order;

    /**
     * 字段数据类型
     */
    private String fieldType;

    /**
     * 变更时间
     */
    private Date changeTime;

    /**
     * 是否重要变更（用于标记关键字段变更）
     */
    private Boolean important;

    /**
     * 变更描述
     */
    private String description;
}
