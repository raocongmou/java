package org.dromara.system.domain.bo;

import org.dromara.system.domain.SysCusHsCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 海关编码业务对象 sys_cus_hs_code
 *
 * @author Xsx
 * @date 2025-01-10
 */
@Data
@AutoMapper(target = SysCusHsCode.class, reverseConvertGenerate = false)
public class SysCusHsCodeBo {

    /**
     * HS编码
     */
    @NotBlank(message = "HS编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String hscode;

    /**
     * 商品中文描述
     */
    @NotBlank(message = "商品中文描述不能为空", groups = { AddGroup.class, EditGroup.class })
    private String cnName;

    /**
     * 商品英文描述
     */
    private String enName;

    /**
     * 商品CIQ代码
     */
    private String ciqMa;

    /**
     * 出口关税
     */
    private String exNormalRate;

    /**
     * 出口退税
     */
    private String exReturnRate;

    /**
     * 出口增值税
     */
    private String exTaxRate;

    /**
     * 出口特殊税率
     */
    private String exSpecialRate;

    /**
     * 出口临时税率
     */
    private String exTempRate;

    /**
     * 申报要素
     */
    @NotBlank(message = "申报要素不能为空", groups = { AddGroup.class, EditGroup.class })
    private String gModel;

    /**
     * 监管条件
     */
    @NotBlank(message = "监管条件不能为空", groups = { AddGroup.class, EditGroup.class })
    private String controlMa;

    /**
     * 进口消费税
     */
    private String imConsumeRate;

    /**
     * 暂定进口税率
     */
    private String imTempRate;

    /**
     * 最惠国进口税率
     */
    private String imLowRate;

    /**
     * 普通进口税率
     */
    private String imNormalRate;

    /**
     * 进口增值税
     */
    private String imTaxRate;

    /**
     * 法定单位
     */
    @NotBlank(message = "法定单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String unit;

    /**
     * 法定第二单位
     */
    private String unit2;

    /**
     * 备注
     */
    private String noteS;

    /**
     * 法定单位名称
     */
    private String unitName;

    /**
     * 法定第二单位名称
     */
    private String unit2Name;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date hsUpdateTime;

    /**
     * 编码状态：（0:异常，1：正常）
     */
    private Long hsStatus;



}
