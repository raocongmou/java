package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeCustomerpdt;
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
 * 商品准入业务对象 ie_customerpdt
 *
 * @author Xsx
 * @date 2025-08-15
 */
@Data
@AutoMapper(target = IeCustomerpdt.class, reverseConvertGenerate = false)
public class IeCustomerpdtBo extends MyBaseEntity {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 所属用户id
     */
//    @NotNull(message = "所属用户id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long custid;
    private String custno;

    /**
     * 海关编码
     */
//    @NotBlank(message = "海关编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String hscode;

    /**
     * 中文品名
     */
//    @NotBlank(message = "中文品名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtnamec;

    /**
     * 英文品名
     */
//    @NotBlank(message = "英文品名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtnamee;

    /**
     * 货源地
     */
//    @NotBlank(message = "货源地不能为空", groups = { AddGroup.class, EditGroup.class })
    private String district;

    /**
     * 唛头
     */
//    @NotBlank(message = "唛头不能为空", groups = { AddGroup.class, EditGroup.class })
    private String shipmark;

    /**
     * 申报要素
     */
//    @NotBlank(message = "申报要素不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sbys;

    /**
     * 第一法定单位
     */
//    @NotBlank(message = "第一法定单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String unit1;

    /**
     * 第二法定单位
     */
//    @NotBlank(message = "第二法定单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String unit2;

    /**
     * 增值税率
     */
//    @NotNull(message = "增值税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal atr;

    /**
     * 退税率
     */
//    @NotNull(message = "退税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal dtra;

    /**
     * 主键
     */
//    @NotNull(message = "主键不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pkid;

    /**
     * 受理状态 N 未受理 Y 已受理  E 受理完成 B 退回 D 不予受理
     */
//    @NotBlank(message = "受理状态 N 未受理 Y 已受理  E 受理完成 B 退回 D 不予受理不能为空", groups = { AddGroup.class, EditGroup.class })
    private String shouliStatus;

    /**
     * 受理日期
     */
//    @NotNull(message = "受理日期不能为空", groups = { AddGroup.class, EditGroup.class })
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date shouliDate;

    /**
     * 提交状态 N 未提交 Y 已提交
     */
//    @NotBlank(message = "提交状态 N 未提交 Y 已提交不能为空", groups = { AddGroup.class, EditGroup.class })
    private String tijiaoStatus;

    /**
     * 提交日期
     */
//    @NotNull(message = "提交日期不能为空", groups = { AddGroup.class, EditGroup.class })
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date tijiaoDate;

    /**
     * 退回不予受理原因
     */
//    @NotBlank(message = "退回不予受理原因不能为空", groups = { AddGroup.class, EditGroup.class })
    private String denymsg1;

    /**
     * 货源地编码
     */
//    @NotBlank(message = "货源地编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String districtcode;

    private Date createtime;

}
