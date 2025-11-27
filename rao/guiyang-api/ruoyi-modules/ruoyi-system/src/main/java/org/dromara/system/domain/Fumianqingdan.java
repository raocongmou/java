package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 负面清单对象 fumianqingdan
 *
 * @author Xsx
 * @date 2025-07-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("fumianqingdan")
public class Fumianqingdan extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 企业名称
     */
    @TableField("cname")
    private String cname;

    /**
     * 统一社会信用代码
     */
    @TableField("code")
    private String code;

    /**
     * 成立时间
     */
    @TableField("startdate")
    private Date startdate;


    /**
     * 注册资本(万元)
     */
    @TableField("amount")
    private BigDecimal amount;

    /**
     * 企业类型
     */
    @TableField("qiyetype")
    private String qiyetype;

    /**
     * 纳税人资质
     */
    @TableField("zizhi")
    private String zizhi;

    /**
     * 行政处罚
     */
    @TableField("chufa")
    private String chufa;

    /**
     * 纳税信用等级
     */
    @TableField("nslevel")
    private String nslevel;


    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    @TableField("create_time")
    private Date createTime;
}
