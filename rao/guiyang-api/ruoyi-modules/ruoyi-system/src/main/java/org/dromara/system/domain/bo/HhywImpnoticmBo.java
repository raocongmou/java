package org.dromara.system.domain.bo;

import org.dromara.system.domain.HhywImpnoticm;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 商品明细表业务对象 hhyw_impnoticm
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Data
@AutoMapper(target = HhywImpnoticm.class, reverseConvertGenerate = false)
public class HhywImpnoticmBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 商品iD
     */
    @NotBlank(message = "商品iD不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtid;

    /**
     * 产品号
     */
    @NotBlank(message = "产品号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtno1;

    /**
     * 海关编码
     */
    @NotBlank(message = "海关编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtcodec;

    /**
     * 中文品名
     */
    @NotBlank(message = "中文品名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtnamec;

    /**
     * 英文品名
     */
    @NotBlank(message = "英文品名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtnamee;

    /**
     * 规格
     */
    @NotBlank(message = "规格不能为空", groups = { AddGroup.class, EditGroup.class })
    private String spec;

    /**
     * 单位
     */
    @NotBlank(message = "单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String uom;

    /**
     * 单价
     */
    @NotNull(message = "单价不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal unitprice;

    /**
     * 美元单价
     */
    @NotNull(message = "美元单价不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal unitpricea;

    /**
     * 数量
     */
    @NotNull(message = "数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal quantity;

    /**
     * 金额
     */
    @NotNull(message = "金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal subprice;

    /**
     * 美元金额
     */
    @NotNull(message = "美元金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal subpricea;

    /**
     * 溢装
     */
    @NotBlank(message = "溢装不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal overage;

    /**
     * 短装
     */
    @NotBlank(message = "短装不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal shortage;

    /**
     * 装运港
     */
    @NotBlank(message = "装运港不能为空", groups = { AddGroup.class, EditGroup.class })
    private String portshipping;

    /**
     * 目的港
     */
    @NotBlank(message = "目的港不能为空", groups = { AddGroup.class, EditGroup.class })
    private String portdestination;

    /**
     * 开证情况
     */
    @NotBlank(message = "开证情况不能为空", groups = { AddGroup.class, EditGroup.class })
    private String kzFlag;

    /**
     * 到单情况
     */
    @NotBlank(message = "到单情况不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ddFlag;

    /**
     * 入库情况
     */
    @NotBlank(message = "入库情况不能为空", groups = { AddGroup.class, EditGroup.class })
    private String rkFlag;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String comment;

    /**
     * 行记录ID
     */
    @NotNull(message = "行记录ID不能为空", groups = { EditGroup.class })
    private Long impnoticmid;

    /**
     * 主表ID
     */
    @NotNull(message = "主表ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long impnoticsid;

    /**
     * 包装转换比
     */
    @NotNull(message = "包装转换比不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long amountps;

    /**
     * 包装单位
     */
    @NotBlank(message = "包装单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String uom1;

    /**
     * 件数
     */
    @NotNull(message = "件数不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pieces;

    /**
     * 体积
     */
    @NotNull(message = "体积不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long volume;

    /**
     * 毛重

     */
    @NotNull(message = "毛重不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal grossweight;

    /**
     * 净重
     */
    @NotNull(message = "净重不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal netweight;

    /**
     * 体积单位
     */
    @NotBlank(message = "体积单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String volumeuom;

    /**
     * 重量单位
     */
    @NotBlank(message = "重量单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String weightuom;

    /**
     * 单据标识编码
     */
    @NotBlank(message = "单据标识编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String objectno;

    /**
     * 增值税率
     */
    @NotNull(message = "增值税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal atr;

    /**
     * 消费税率
     */
    @NotNull(message = "消费税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal trc;

    /**
     * 关税税率
     */
    @NotNull(message = "关税税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal trcst;

    /**
     * 增值税
     */
    @NotNull(message = "增值税不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal atramount;

    /**
     * 消费税率
     */
    @NotNull(message = "消费税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal trcamount;

    /**
     * 关税税率
     */
    @NotNull(message = "关税税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal trcstamount;

    /**
     * 税额
     */
    @NotNull(message = "税额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal taxamount;

    /**
     * 装船期
     */
    @NotNull(message = "装船期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date shippingdate;

    /**
     * 进口定单ID
     */
    @NotNull(message = "进口定单ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long impordersid;

    /**
     * 进口定单号
     */
    @NotBlank(message = "进口定单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String orderno;

    /**
     * 进口定单商品关联ID
     */
    @NotNull(message = "进口定单商品关联ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ordermid;

    /**
     * 不含税成本
     */
    @NotNull(message = "不含税成本不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal bhsdj;

    /**
     * 含税成本
     */
    @NotNull(message = "含税成本不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal hsdj;

    /**
     * 入库数量
     */
    @NotNull(message = "入库数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal rkSl;

    /**
     * 入库数量未确认
     */
    @NotNull(message = "入库数量未确认不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal rkSl1;

    /**
     * 可入库数量
     */
    @NotNull(message = "可入库数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal krkSl;

    /**
     * 扩展标记
     */
    @NotNull(message = "扩展标记不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag1;

    /**
     * 扩展标记
     */
    @NotNull(message = "扩展标记不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag2;

    /**
     * 系统日期
     */
    @NotNull(message = "系统日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date sysdate;



}
