package org.dromara.system.modules.tax.refund.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.system.modules.tax.refund.domain.dto.TsCkhw;

import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * ckhw业务对象 ts_ckhw
 *
 * @author xy
 * @date 2025-05-12
 */
@Data
@AutoMapper(target = TsCkhw.class, reverseConvertGenerate = false)
@Builder
public class TsCkhwBo extends MyBaseEntity {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long pkid;

    /**
     * 企业海关代码
     */
    @NotBlank(message = "企业海关代码不能为空", groups = {AddGroup.class, EditGroup.class})
    private String cocode;

    /**
     * 企业社会信用统一代码
     */
    @NotBlank(message = "企业社会信用统一代码不能为空", groups = {AddGroup.class, EditGroup.class})
    private String taxno;

    /**
     * 申报标识（0/1）
     */
    @NotNull(message = "申报标识（0/1）不能为空", groups = {AddGroup.class, EditGroup.class})
    private Integer sbFlag;

    /**
     * 导入标识（默认0，暂时不用处理）
     */
    @NotNull(message = "导入标识（默认0，暂时不用处理）不能为空", groups = {AddGroup.class, EditGroup.class})
    private Integer impFlag;

    /**
     * 申报年月
     */
    @NotBlank(message = "申报年月不能为空", groups = {AddGroup.class, EditGroup.class})
    private String sbym;

    /**
     * 申报批次
     */
    @NotBlank(message = "申报批次不能为空", groups = {AddGroup.class, EditGroup.class})
    private String sbpc;

    /**
     * 序号
     */
    @NotBlank(message = "序号不能为空", groups = {AddGroup.class, EditGroup.class})
    private String xh;

    /**
     * 关联号（申报年月+流水号+5位的序号+关单商品项号）
     */
    @NotBlank(message = "关联号（申报年月+流水号+5位的序号+关单商品项号）不能为空", groups = {AddGroup.class, EditGroup.class})
    private String relno;

    /**
     * 报关单（18位的报关单号+3位的流水号）
     */
    @NotBlank(message = "报关单（18位的报关单号+3位的流水号）不能为空", groups = {AddGroup.class, EditGroup.class})
    private String bgd;

    /**
     * 代理出口货物证明号
     */
    @NotBlank(message = "代理出口货物证明号不能为空", groups = {AddGroup.class, EditGroup.class})
    private String dlzm;

    /**
     * 出口发票
     */
    @NotBlank(message = "出口发票不能为空", groups = {AddGroup.class, EditGroup.class})
    private String invno;

    /**
     * 出口发票商品ID（默认0，暂时不使用此字段）
     */
    @NotNull(message = "出口发票商品ID（默认0，暂时不使用此字段）不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long invmid;

    /**
     * 报关单商品项号
     */
    @NotBlank(message = "报关单商品项号不能为空", groups = {AddGroup.class, EditGroup.class})
    private String gno;

    /**
     * 出口日期
     */
    @NotNull(message = "出口日期不能为空", groups = {AddGroup.class, EditGroup.class})
    private LocalDateTime expdate;

    /**
     * 出口商品代码
     */
    @NotBlank(message = "出口商品代码不能为空", groups = {AddGroup.class, EditGroup.class})
    private String taxcode;

    /**
     * 出口商品名称
     */
    @NotBlank(message = "出口商品名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String taxname;

    /**
     * 计量单位
     */
    @NotBlank(message = "计量单位不能为空", groups = {AddGroup.class, EditGroup.class})
    private String unit;

    /**
     * 申报商品代码
     */
    @NotBlank(message = "申报商品代码不能为空", groups = {AddGroup.class, EditGroup.class})
    private String sbcode;

    /**
     * 申报商品名称
     */
    @NotBlank(message = "申报商品名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String sbname;

    /**
     * 出口数量
     */
    @NotNull(message = "出口数量不能为空", groups = {AddGroup.class, EditGroup.class})
    private BigDecimal qty;

    /**
     * 美元离岸价
     */
    @NotNull(message = "美元离岸价不能为空", groups = {AddGroup.class, EditGroup.class})
    private BigDecimal amt;

    /**
     * 退（免）税业务类型代码
     */
    @NotBlank(message = "退（免）税业务类型代码不能为空", groups = {AddGroup.class, EditGroup.class})
    private String ywlxcode;

    /**
     * 退（免）税业务类型
     */
    @NotBlank(message = "退（免）税业务类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String ywlx;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = {AddGroup.class, EditGroup.class})
    private String notes;

    /**
     * 退库标识（默认0，暂时不用）
     */
    @NotNull(message = "退库标识（默认0，暂时不用）不能为空", groups = {AddGroup.class, EditGroup.class})
    private Integer tkFlag;

    /**
     * 退库日期
     */
    @NotNull(message = "退库日期不能为空", groups = {AddGroup.class, EditGroup.class})
    private LocalDateTime tkDate;

    /**
     * 申报日期
     */
    @NotNull(message = "申报日期不能为空", groups = {AddGroup.class, EditGroup.class})
    private LocalDateTime sbDate;

    /**
     * 实际申报年月
     */
    @NotBlank(message = "实际申报年月不能为空", groups = {AddGroup.class, EditGroup.class})
    private String sbym1;

    /**
     * 实际申报标识（0/1，默认0）
     */
    @NotNull(message = "实际申报标识（0/1，默认0）不能为空", groups = {AddGroup.class, EditGroup.class})
    private Integer sbFlag1;

    /**
     * 实际申报日期
     */
    @NotNull(message = "实际申报日期不能为空", groups = {AddGroup.class, EditGroup.class})
    private LocalDateTime sbDate1;

    /**
     * 申报人ID
     */
    @NotNull(message = "申报人ID不能为空", groups = {AddGroup.class, EditGroup.class})
    private Long empid;

    /**
     * 国内启运方式
     */
    @NotBlank(message = "国内启运方式不能为空", groups = {AddGroup.class, EditGroup.class})
    private String qyfs;

    /**
     * 海关总署认证企业类型
     */
    @NotBlank(message = "海关总署认证企业类型不能为空", groups = {AddGroup.class, EditGroup.class})
    private String qylx;


}
