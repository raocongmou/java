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
 * 进口到单辅助对象 hhyw_impnotics1
 *
 * @author Xsx
 * @date 2025-09-01
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_impnotics1")
public class HhywImpnotics1 extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 报关方式
     */
    @TableField("controlb")
    private String controlb;

    /**
     * 征收性质
     */
    @TableField("taxproperty")
    private String taxproperty;

    /**
     * 许可证
     */
    @TableField("permissionflag")
    private String permissionflag;

    /**
     * 许可证编号
     */
    @TableField("permissionno")
    private String permissionno;

    /**
     * 报关日期
     */
    @TableField("issuedate")
    private Date issuedate;

    /**
     * 提单归还日
     */
    @TableField("arrivedate")
    private Date arrivedate;

    /**
     * 报关包干费
     */
    @TableField("customsfee")
    private Long customsfee;

    /**
     * 报关包干费支付标记
     */
    @TableField("customsfeeflag")
    private String customsfeeflag;

    /**
     * 保费
     */
    @TableField("insurancefee")
    private Long insurancefee;

    /**
     * 保费支付标志
     */
    @TableField("insurancefeeflag")
    private String insurancefeeflag;

    /**
     * 理赔金额
     */
    @TableField("insuranceamount")
    private Long insuranceamount;

    /**
     * 货代公司编码
     */
    @TableField("shipplineno")
    private String shipplineno;

    /**
     * 货代公司名称
     */
    @TableField("shippline")
    private String shippline;

    /**
     * 运费
     */
    @TableField("shippfee1")
    private Long shippfee1;

    /**
     * 委托书
     */
    @TableField("wtbook")
    private String wtbook;

    /**
     * 免税
     */
    @TableField("isnotax")
    private String isnotax;

    /**
     * 报关公司编码
     */
    @TableField("bkno")
    private String bkno;

    /**
     * 报关公司名称
     */
    @TableField("bkname")
    private String bkname;

    /**
     * 保险公司编码
     */
    @TableField("insurno")
    private String insurno;

    /**
     * 保险公司名称
     */
    @TableField("insurconame")
    private String insurconame;



    /**
     * 关联主表ID
     */
    @TableField("impnoticsid")
    private Long impnoticsid;




}
