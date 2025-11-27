package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 启信宝经营信息对象 ie_vendors_base
 *
 * @author Xsx
 * @date 2025-03-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_vendors_base")
public class IeVendorsBase extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @TableId(value = "infoid", type = IdType.AUTO)
    private Long infoid;

    /**
     * 维度
     */
    @TableField("changeTablename")
    private String changeTablename;

    /**
     * 类型
     */
    @TableField("changeType")
    private String changeType;

    /**
     * eid关联
     */
    @TableField("eid")
    private String eid;

    /**
     * 公告号
     */
    @TableField("number")
    private String number;

    /**
     * 专利名称
     */
    @TableField("name")
    private String name;

    /**
     * 描述
     */
    @TableField("brief")
    private String brief;

    /**
     * 公告日期
     */
    @TableField("date1")
    private Date date1;

    /**
     * 专利类型
     */
    @TableField("type_name1")
    private String typeName1;

    /**
     * $column.columnComment
     */
    @TableField("status1")
    private String status1;




}
