package org.dromara.system.domain.bo;

import org.dromara.system.domain.IeCustomers;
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
 * 境外客户信息业务对象 ie_customers
 *
 * @author Xsx
 * @date 2025-01-22
 */
@Data
@AutoMapper(target = IeCustomers.class, reverseConvertGenerate = false)
public class IeCustomersBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 公司号
     */
    private String custno;

    /**
     * 公司名称（英文）
     */
    @NotEmpty(groups = {AddGroup.class, EditGroup.class},message = "公司英文名称不能为空")
    private String conamee;

    /**
     * 公司名称（中文）
     */
    private String conamec;

    /**
     * 公司简称
     */
    @NotEmpty(groups = {AddGroup.class, EditGroup.class},message = "公司简称不能为空")
    private String abbreviation;

    /**
     * 地址（英文）
     */
    private String coaddre;

    /**
     * 地址（中文）
     */
    private String coaddrc;

    /**
     * 城市（英文）
     */
    private String citye;

    /**
     * 城市（中文）
     */
    private String cityc;

    /**
     * 州/省（英文）
     */
    private String statee;

    /**
     * 州/省（中文）
     */
    private String statec;

    /**
     * 国家地区（英文）
     */
    @NotEmpty(groups = {AddGroup.class, EditGroup.class},message = "国家英文名称不能为空")
    private String countrye;

    /**
     * 国家地区（中文）
     */
    @NotEmpty(groups = {AddGroup.class, EditGroup.class},message = "国家中文名称不能为空")
    private String countryc;

    /**
     * 邮编
     */
    private String zipcode;

    /**
     * 联系人（英文）
     */
    private String contacte;

    /**
     * 联系人（中文）
     */
    private String contactc;

    /**
     * 职务（英文）
     */
    private String titlee;

    /**
     * 职务（中文）
     */
    private String titlec;

    /**
     * 电话
     */
    private String phone;

    /**
     * 传真
     */
    private String fax;

    /**
     * 电子邮件
     */
    private String email;

    /**
     * 收货人
     */
    private String consignee;

    /**
     * 发票
     */
    private Integer invoices;

    /**
     * 装箱单
     */
    private Integer packinglist;

    /**
     * 有证书
     */
    private String havecertificate;

    /**
     * 证书
     */
    private Integer certificate;

    /**
     * 许可证
     */
    private String licensee;

    /**
     * 类型
     */
    private String type;

    /**
     * 类别
     */
    private String category;

    /**
     * 状态
     */
    private String status;

    /**
     * 销售量
     */
    private BigDecimal salesvol;

    /**
     * 潜在采购
     */
    private BigDecimal potentialpchs;

    /**
     * 市场覆盖
     */
    private String marketcoverage;

    /**
     * 初始联系
     */
    private String initcontact;

    /**
     * 客户类型
     */
    private String custtype;

    /**
     * 信用等级
     */
    private String creditrate;

    /**
     * 信用控制
     */
    private String credithold;

    /**
     * 账户开始日期
     */
    private Date acctstartdate;

    /**
     * 收款
     */
    private String collection;

    /**
     * 客户ID
     */
    private String custid;

    /**
     * 关联子公司
     */
    private String relatedsub;

    /**
     * 税号
     */
    private String taxno;

    /**
     * 账号
     */
    private String accountno;

    /**
     * 开户行
     */
    private String bankname;

    /**
     * 信用额度
     */
    private Integer creditquota;

    /**
     * 法人代表
     */
    private String legalperson;

    /**
     * 分类名称
     */
    private String fenlmc;

    /**
     * 供应商号
     */
    private String spplyno;

    /**
     * 进出口
     */
    private String impexp;

    /**
     * 公司共享（N 不共享 Y 公司共享 D 部门共享）
     */
    private String sharesign;

    /**
     * IP名称
     */
    private String IPName;

    /**
     * 注销（Y 注销 N 未注销）
     */
    private String controlb;

    /**
     * 创建日期
     */
    private Date issuedate;

    /**
     * 管理员id
     */
    private Integer managerid;

    /**
     * 管理日期
     */
    private Date managedate;

    /**
     * 质检数量
     */
    private Integer qualitynum;

    /**
     * 业务员id
     */
    private Integer employeeID;

    /**
     * 组ID
     */
    private Integer groupID;

    /**
     * 部门id
     */
    private Integer deptID;

    /**
     * 公司评价
     */
    private String userCommit;

    /**
     * 部门（英文）
     */
    private String deptnameE;

    /**
     * 部门（中文）
     */
    private String deptname;

    /**
     * 移动电话
     */
    private String bp;

    /**
     * 密码
     */
    private String pwd;

    /**
     * 录入人
     */
    private Integer empid;

    /**
     * 录入人修改（Y 允许修改 N 不允许修改）
     */
    private String mngFlag;

    /**
     * 销售许可
     */
    private String salesLicence;

    /**
     * 注册资本（万USD）
     */
    private BigDecimal registeredCap;

    /**
     * 经营范围
     */
    private String workingArea;

    /**
     * 等级
     */
    private String grade;
}
