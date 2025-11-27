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
 * 海关编码对象 sys_cus_hs_code
 *
 * @author Xsx
 * @date 2025-01-10
 */
@Data
@DS("sqlserverdb")
@TableName("sys_cus_hs_code")
public class SysCusHsCode {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * HS编码
     */
    @TableId(value = "hscode", type = IdType.INPUT)
    private String hscode;

    /**
     * 商品中文描述
     */
    @TableField("cn_name")
    private String cnName;

    /**
     * 商品英文描述
     */
    @TableField("en_name")
    private String enName;

    /**
     * 商品CIQ代码
     */
    @TableField("ciq_ma")
    private String ciqMa;

    /**
     * 出口关税
     */
    @TableField("ex_normal_rate")
    private String exNormalRate;

    /**
     * 出口退税
     */
    @TableField("ex_return_rate")
    private String exReturnRate;

    /**
     * 出口增值税
     */
    @TableField("ex_tax_rate")
    private String exTaxRate;

    /**
     * 出口特殊税率
     */
    @TableField("ex_special_rate")
    private String exSpecialRate;

    /**
     * 出口临时税率
     */
    @TableField("ex_temp_rate")
    private String exTempRate;

    /**
     * 申报要素
     */
    @TableField("g_model")
    private String gModel;

    /**
     * 监管条件
     */
    @TableField("control_ma")
    private String controlMa;

    /**
     * 进口消费税
     */
    @TableField("im_consume_rate")
    private String imConsumeRate;

    /**
     * 暂定进口税率
     */
    @TableField("im_temp_rate")
    private String imTempRate;

    /**
     * 最惠国进口税率
     */
    @TableField("im_low_rate")
    private String imLowRate;

    /**
     * 普通进口税率
     */
    @TableField("im_normal_rate")
    private String imNormalRate;

    /**
     * 进口增值税
     */
    @TableField("im_tax_rate")
    private String imTaxRate;

    /**
     * 法定单位
     */
    @TableField("unit")
    private String unit;

    /**
     * 法定第二单位
     */
    @TableField("unit2")
    private String unit2;

    /**
     * 备注
     */
    @TableField("note_s")
    private String noteS;

    /**
     * 法定单位名称
     */
    @TableField("unit_name")
    private String unitName;

    /**
     * 法定第二单位名称
     */
    @TableField("unit2_name")
    private String unit2Name;

    /**
     * 更新时间
     */
    @TableField("hs_update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date hsUpdateTime;

    /**
     * 编码状态：（0:异常，1：正常）
     */
    @TableField("hs_status")
    private Long hsStatus;




}
