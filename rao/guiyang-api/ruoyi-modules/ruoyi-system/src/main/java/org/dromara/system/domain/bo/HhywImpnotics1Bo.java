package org.dromara.system.domain.bo;

import org.dromara.system.domain.HhywImpnotics1;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 进口到单辅助业务对象 hhyw_impnotics1
 *
 * @author Xsx
 * @date 2025-09-01
 */
@Data
@AutoMapper(target = HhywImpnotics1.class, reverseConvertGenerate = false)
public class HhywImpnotics1Bo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 报关方式
     */
    @NotBlank(message = "报关方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String controlb;

    /**
     * 征收性质
     */
    @NotBlank(message = "征收性质不能为空", groups = { AddGroup.class, EditGroup.class })
    private String taxproperty;

    /**
     * 许可证
     */
    @NotNull(message = "许可证不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long permissionflag;

    /**
     * 许可证编号
     */
    @NotBlank(message = "许可证编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String permissionno;

    /**
     * 报关日期
     */
    @NotNull(message = "报关日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date issuedate;

    /**
     * 提单归还日
     */
    @NotNull(message = "提单归还日不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date arrivedate;

    /**
     * 报关包干费
     */
    @NotNull(message = "报关包干费不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long customsfee;

    /**
     * 报关包干费支付标记
     */
    @NotNull(message = "报关包干费支付标记不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long customsfeeflag;

    /**
     * 保费
     */
    @NotNull(message = "保费不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long insurancefee;

    /**
     * 保费支付标志
     */
    @NotNull(message = "保费支付标志不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long insurancefeeflag;

    /**
     * 理赔金额
     */
    @NotNull(message = "理赔金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long insuranceamount;

    /**
     * 货代公司编码
     */
    @NotBlank(message = "货代公司编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String shipplineno;

    /**
     * 货代公司名称
     */
    @NotBlank(message = "货代公司名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String shippline;

    /**
     * 运费
     */
    @NotNull(message = "运费不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long shippfee1;

    /**
     * 委托书
     */
    @NotBlank(message = "委托书不能为空", groups = { AddGroup.class, EditGroup.class })
    private String wtbook;

    /**
     * 免税
     */
    @NotBlank(message = "免税不能为空", groups = { AddGroup.class, EditGroup.class })
    private String isnotax;

    /**
     * 报关公司编码
     */
    @NotBlank(message = "报关公司编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String bkno;

    /**
     * 报关公司名称
     */
    @NotBlank(message = "报关公司名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String bkname;

    /**
     * 保险公司编码
     */
    @NotBlank(message = "保险公司编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String insurno;

    /**
     * 保险公司名称
     */
    @NotBlank(message = "保险公司名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String insurconame;


    /**
     * 关联主表ID
     */
    @NotNull(message = "关联主表ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long impnoticsid;



}
