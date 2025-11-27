package org.dromara.system.domain.bo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.system.domain.IeVendors;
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
 * 国内公司业务对象 ie_vendors
 *
 * @author Xsx
 * @date 2025-03-05
 */
@Data
@AutoMapper(target = IeVendors.class, reverseConvertGenerate = false)
public class IeVendorsBo extends MyBaseEntity {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 供应商编号/国内公司号
     */
    private String vendorno;

    /**
     * 英文名
     */
//    @NotBlank(message = "英文名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamee;

    /**
     * 中文名
     */
//    @NotBlank(message = "中文名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamec;

    /**
     * 简称
     */
    //   @NotBlank(message = "简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String abbreviation;

    /**
     * 国家/地区
     */
    //   @NotBlank(message = "国家/地区不能为空", groups = { AddGroup.class, EditGroup.class })
    private String countrye;

    /**
     * 州/省
     */
//    @NotBlank(message = "州/省不能为空", groups = { AddGroup.class, EditGroup.class })
    private String statee;

    /**
     * 城市
     */
//    @NotBlank(message = "城市不能为空", groups = { AddGroup.class, EditGroup.class })
    private String citye;

    /**
     * 地址
     */
//    @NotBlank(message = "地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String coaddre;

    /**
     * 邮编
     */
    //   @NotBlank(message = "邮编不能为空", groups = { AddGroup.class, EditGroup.class })
    private String zipcode;

    /**
     * 电话
     */
    //   @NotBlank(message = "电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String phone;

    /**
     * 传真
     */
    //   @NotBlank(message = "传真不能为空", groups = { AddGroup.class, EditGroup.class })
    private String fax;

    /**
     * 电子邮箱
     */
    //  @NotBlank(message = "电子邮箱不能为空", groups = { AddGroup.class, EditGroup.class })
    private String email;

    /**
     * 信誉度
     */
    //   @NotBlank(message = "信誉度不能为空", groups = { AddGroup.class, EditGroup.class })
    private String grade;

    /**
     * 公司状态
     */
    //   @NotBlank(message = "公司状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private String status;

    /**
     * 公司类型
     */
    //   @NotBlank(message = "公司类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String cotype;

    /**
     * 年销售额
     */
    //   @NotNull(message = "年销售额不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long salevolume;

    /**
     * 概况描述
     */
    //   @NotBlank(message = "概况描述不能为空", groups = { AddGroup.class, EditGroup.class })
    private String facility;

    /**
     * $column.columnComment
     */
    //   @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String authority;

    /**
     * 竞争能力
     */
    //   @NotBlank(message = "竞争能力不能为空", groups = { AddGroup.class, EditGroup.class })
    private String competionsituation;

    /**
     * 所属公司
     */
    //   @NotBlank(message = "所属公司不能为空", groups = { AddGroup.class, EditGroup.class })
    private String specialremarks;

    /**
     * 税号
     */
    //   @NotBlank(message = "税号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String taxno;

    /**
     * 银行账户
     */
    //   @NotBlank(message = "银行账户不能为空", groups = { AddGroup.class, EditGroup.class })
    private String accountno;

    /**
     * 开户行
     */
    //   @NotBlank(message = "开户行不能为空", groups = { AddGroup.class, EditGroup.class })
    private String bankname;

    /**
     * 法人代表
     */
    //  @NotBlank(message = "法人代表不能为空", groups = { AddGroup.class, EditGroup.class })
    private String legalman;

    /**
     * 国内客户给公司的号
     */
    //  @NotBlank(message = "国内客户给公司的号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String spplyno;

    /**
     * 公司性质 V 供货商 C 客户 B 供货商客户 A 报关公司
     */
    //   @NotBlank(message = "公司性质 V 供货商 C 客户 B 供货商客户 A 报关公司不能为空", groups = { AddGroup.class, EditGroup.class })
    private String vndcst;

    /**
     * 共享标识 N 不共享 D 部门共享 Y 公司共享
     */
    //   @NotBlank(message = "共享标识 N 不共享 D 部门共享 Y 公司共享不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sharesign;

    /**
     * 网址
     */
    //   @NotBlank(message = "网址不能为空", groups = { AddGroup.class, EditGroup.class })
    @JsonProperty("ipName")
    private String ipName;

    /**
     * 联系人
     */
    //   @NotBlank(message = "联系人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contact;

    /**
     * 职务
     */
    //  @NotBlank(message = "职务不能为空", groups = { AddGroup.class, EditGroup.class })
    private String title;

    /**
     * 检验要求
     */
    //  @NotBlank(message = "检验要求不能为空", groups = { AddGroup.class, EditGroup.class })
    private String shipdesc;

    /**
     * 用户id
     */
    //   @NotNull(message = "用户id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long EmployeeId;

    /**
     * 部门
     */
    //   @NotNull(message = "部门不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long DeptId;

    /**
     * 建立日期
     */
    private Date ContactDate;

    /**
     * 评价
     */
    private String appraisement;

    /**
     * 录入人
     */
//    @NotNull(message = "录入人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empid;

    /**
     * 管理员
     */
    //   @NotNull(message = "管理员不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long mngid;

    /**
     * 注册时间
     */
    //   @NotNull(message = "注册时间不能为空", groups = { AddGroup.class, EditGroup.class })
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date mngDate;

    /**
     * 录入人修改 Y 是 N 否
     */
    private String mngFlag;

    /**
     * 营业执照号
     */
    //   @NotBlank(message = "营业执照号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String salesLicence;

    /**
     * 注册资本
     */
    //   @NotNull(message = "注册资本不能为空", groups = { AddGroup.class, EditGroup.class })
    private Double registeredCap;

    /**
     * 主营业务/经营范围
     */
    //   @NotBlank(message = "主营业务/经营范围不能为空", groups = { AddGroup.class, EditGroup.class })
    private String workingArea;

    /**
     * 联行号
     */
    //   @NotBlank(message = "联行号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String banknum;

    /**
     * 所属银行
     */
    //   @NotBlank(message = "所属银行不能为空", groups = { AddGroup.class, EditGroup.class })

    private String ownbank;

    /**
     * 启信宝 1 是 0 否
     */
    //  @NotNull(message = "启信宝 1 是 0 否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag1;

    /**
     * 启信宝类型 2 固定 1 变动 0 无
     */
    //  @NotNull(message = "启信宝类型 2 固定 1 变动 0 无不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag2;

    private String EmployeeNo;
    private String EmployeeName;

    /**
     * 质量状态
     */
    private String qastatus;

    private String contrlb;


    private Integer readflag;

    /**
     * 联系人信息
     */

    List<IeVendcontpersonBo> insertContpersonList;


    List<IeVendcontpersonBo> updateContpersonList;


    List<Long> deleteContpersonList;


    /**
     * 新增多账号
     */
    private List<IeBanksBo> insertAccountNoList;

    /**
     * 编辑多账号
     */
    private List<IeBanksBo> updateAccountNoList;

    /**
     * 删除多账号
     */
    private List<String> deleteAccountNoList;

    /**
     * 业务员信息
     */
    private List<IeVendemployeeBo> insertEmployeeList;


    private List<IeVendemployeeBo> updateEmployeeList;

    private List<Long> deleteEmployeeList;


}
