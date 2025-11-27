package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeVendorsException;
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
import java.util.List;

/**
 * 启信宝融资情况业务对象 ie_vendors_exception
 *
 * @author Xsx
 * @date 2025-03-03
 */
@Data
@AutoMapper(target = IeVendorsException.class, reverseConvertGenerate = false)
public class IeVendorsExceptionBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    private Long infoid;

    /**
     * 维度
     */
    private String changeTablename;

    // @NotBlank(message = "维度不能为空", groups = { AddGroup.class, EditGroup.class })
    private List<String> changeTablenames;

    /**
     * 类型
     */
    // @NotBlank(message = "类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String changeType;

    /**
     * eid关联
     */
    // @NotBlank(message = "eid关联不能为空", groups = { AddGroup.class, EditGroup.class })
    private String eid;

    /**
     * 注册号/登记编号
     */
    // @NotBlank(message = "注册号/登记编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String number;

    /**
     * 登记日期/股权出质设立登记日期/协助公示通知书文号
     */
    // @NotNull(message = "登记日期/股权出质设立登记日期/协助公示通知书文号不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date infoDate;

    /**
     * 被担保债权数额/出质股权数额/股权数额
     */
    // @NotBlank(message = "被担保债权数额/出质股权数额/股权数额不能为空", groups = { AddGroup.class, EditGroup.class })
    private String amount;

    /**
     * 状态
     */
    // @NotBlank(message = "状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private String status;

    /**
     * 作出决定机关
     */
    // @NotBlank(message = "作出决定机关不能为空", groups = { AddGroup.class, EditGroup.class })
    private String court;

    /**
     * 案由
     */
    // @NotBlank(message = "案由不能为空", groups = { AddGroup.class, EditGroup.class })
    private String caseCause;

    /**
     * 公示时间
     */
    // @NotNull(message = "公示时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date hearingDate;

    /**
     * 标题
     */
    // @NotBlank(message = "标题不能为空", groups = { AddGroup.class, EditGroup.class })
    private String title;

    /**
     * 结果
     */
    // @NotBlank(message = "结果不能为空", groups = { AddGroup.class, EditGroup.class })
    private String result;

    /**
     * 公示信息
     */
    // @NotBlank(message = "公示信息不能为空", groups = { AddGroup.class, EditGroup.class })
    private String tags;

    /**
     * 被担保债权种类
     */
    // @NotBlank(message = "被担保债权种类不能为空", groups = { AddGroup.class, EditGroup.class })
    private String type;

    /**
     * 出质人名称/被执行人姓名
     */
    // @NotBlank(message = "出质人名称/被执行人姓名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String people;

    /**
     * 质权人名称
     */
    // @NotBlank(message = "质权人名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String people01;

    /**
     * 角色
     */
    // @NotBlank(message = "角色不能为空", groups = { AddGroup.class, EditGroup.class })
    private String role;

    /**
     * 移入原因
     */
    // @NotBlank(message = "移入原因不能为空", groups = { AddGroup.class, EditGroup.class })
    private String inReason;

    /**
     * 移入时间
     */
    // @NotNull(message = "移入时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date inDate;

    /**
     * 移出原因
     */
    // @NotBlank(message = "移出原因不能为空", groups = { AddGroup.class, EditGroup.class })
    private String outReason;

    /**
     * 移出时间
     */
    // @NotNull(message = "移出时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date outDate;

    /**
     * 已阅标识
     */
    // @NotNull(message = "已阅标识不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long readflag;

    /**
     * 阅读时间
     */
    // @NotNull(message = "阅读时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date readdate;

    /**
     * 阅读人
     */
    // @NotNull(message = "阅读人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long readman;



}
