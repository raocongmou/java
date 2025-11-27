package org.dromara.system.domain.bo;

import org.dromara.system.domain.HhywWarehouseloc;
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
 * 仓库主业务对象 hhyw_warehouseloc
 *
 * @author Xsx
 * @date 2025-09-02
 */
@Data
@AutoMapper(target = HhywWarehouseloc.class, reverseConvertGenerate = false)
public class HhywWarehouselocBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    private Long pkid;

    /**
     * 仓库编码
     */
    @NotBlank(message = "仓库编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String warelocno;

    /**
     * 仓库简称
     */
    @NotBlank(message = "仓库简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String wareloc;

    /**
     * 数据类型
     */
    private String type;

    /**
     * 仓库名称
     */
    @NotBlank(message = "仓库名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String warename;

    /**
     * 仓库地址
     */
    @NotBlank(message = "仓库地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String addr;

    /**
     * 注册资本
     */
    private BigDecimal regcapital;

    /**
     * 状态
     */
    @NotBlank(message = "状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private String state;

    /**
     * 备注
     */
    private String remark;

    /**
     * 库存上限
     */
    private BigDecimal totalvalue;

    /**
     * 打印名称
     */
    private String printname;

    /**
     * 预留
     */
    private String custno;

    /**
     * 预留
     */
    private String custname;

    /**
     * 仓库组
     */
    private String warelocgroup;

    /**
     * 电话
     */
    private String phone;

    /**
     * 传真
     */
    private String fax;

    /**
     * 联系人
     */
    private String contact;

    /**
     * 仓库类型
     */
    @NotBlank(message = "仓库类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String waretype;

    /**
     * 地区
     */
    private String area;

    /**
     * 预留
     */
    private Long flag1;

    /**
     * 预留
     */
    private Long flag2;

    /**
     * 系统日期
     */
    private Date sysdate;



}
