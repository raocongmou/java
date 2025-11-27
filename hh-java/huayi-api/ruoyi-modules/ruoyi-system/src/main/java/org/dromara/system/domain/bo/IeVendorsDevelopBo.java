package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeVendorsDevelop;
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
 * 启信宝对外投资业务对象 ie_vendors_develop
 *
 * @author Xsx
 * @date 2025-03-03
 */
@Data
@AutoMapper(target = IeVendorsDevelop.class, reverseConvertGenerate = false)
public class IeVendorsDevelopBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long infoid;

    /**
     * eid关联
     */
    private String eid;

    /**
     * 维度
     */
    private String changeTablename;


    private List<String> changeTablenames;
    /**
     * 类型
     */
    private String changeType;

    /**
     * 插入时间
     */
    private Date insertDate;

    /**
     * 许可文件编号
     */
    private String orderno;

    /**
     * 许可文件名称
     */
    private String ordername;

    /**
     * 有效期开始
     */
    private Date startDate;

    /**
     * 有效期结束
     */
    // @NotNull(message = "有效期结束不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date endDate;

    /**
     * 许可机关/本轮投资人
     */
    // @NotBlank(message = "许可机关/本轮投资人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String department;

    /**
     * 对外投资信息/许可内容/融资金额
     */
    // @NotBlank(message = "对外投资信息/许可内容/融资金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private String content;

    /**
     * 状态/融资轮次
     */
    // @NotBlank(message = "状态/融资轮次不能为空", groups = { AddGroup.class, EditGroup.class })
    private String status;

    /**
     * 标题
     */
    // @NotBlank(message = "标题不能为空", groups = { AddGroup.class, EditGroup.class })
    private String title;

    /**
     * 角色
     */
    // @NotBlank(message = "角色不能为空", groups = { AddGroup.class, EditGroup.class })
    private String role;

    /**
     * 地区名称
     */
    // @NotBlank(message = "地区名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String areaName;

    /**
     * 发布时间/融资日期
     */
    // @NotNull(message = "发布时间/融资日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date date1;



}
