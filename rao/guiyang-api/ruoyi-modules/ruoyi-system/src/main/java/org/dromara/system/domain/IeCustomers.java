package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 境外客户信息对象 ie_customers
 *
 * @author Xsx
 * @date 2025-01-22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("ie_customers")
public class IeCustomers extends MyBaseEntity {


    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 公司号
     */
    @TableId(value = "custno")
    private String custno;

    /**
     * 公司名称（英文）
     */
    @TableField("conamee")
    private String conamee;

    /**
     * 公司名称（中文）
     */
    @TableField("conamec")
    private String conamec;

    /**
     * 公司简称
     */
    @TableField("abbreviation")
    private String abbreviation;

    /**
     * 地址（英文）
     */
    @TableField("coaddre")
    private String coaddre;

    /**
     * 地址（中文）
     */
    @TableField("coaddrc")
    private String coaddrc;

    /**
     * 城市（英文）
     */
    @TableField("citye")
    private String citye;

    /**
     * 城市（中文）
     */
    @TableField("cityc")
    private String cityc;

    /**
     * 州/省（英文）
     */
    @TableField("statee")
    private String statee;

    /**
     * 州/省（中文）
     */
    @TableField("statec")
    private String statec;

    /**
     * 国家地区（英文）
     */
    @TableField("countrye")
    private String countrye;

    /**
     * 国家地区（中文）
     */
    @TableField("countryc")
    private String countryc;

    /**
     * 邮编
     */
    @TableField("zipcode")
    private String zipcode;

    /**
     * 联系人（英文）
     */
    @TableField("contacte")
    private String contacte;

    /**
     * 联系人（中文）
     */
    @TableField("contactc")
    private String contactc;

    /**
     * 职务（英文）
     */
    @TableField("titlee")
    private String titlee;

    /**
     * 职务（中文）
     */
    @TableField("titlec")
    private String titlec;

    /**
     * 电话
     */
    @TableField("phone")
    private String phone;

    /**
     * 传真
     */
    @TableField("fax")
    private String fax;

    /**
     * 电子邮件
     */
    @TableField("email")
    private String email;

    /**
     * 收货人
     */
    @TableField("consignee")
    private String consignee;

    /**
     * 发票
     */
    @TableField("invoices")
    private Integer invoices;

    /**
     * 装箱单
     */
    @TableField("packinglist")
    private Integer packinglist;

    /**
     * 有证书
     */
    @TableField("havecertificate")
    private String havecertificate;

    /**
     * 证书
     */
    @TableField("certificate")
    private Integer certificate;

    /**
     * 许可证
     */
    @TableField("licensee")
    private String licensee;

    /**
     * 类型
     */
    @TableField("type")
    private String type;

    /**
     * 类别
     */
    @TableField("category")
    private String category;

    /**
     * 状态
     */
    @TableField("status")
    private String status;

    /**
     * 销售量
     */
    @TableField("salesvol")
    private BigDecimal salesvol;

    /**
     * 潜在采购
     */
    @TableField("potentialpchs")
    private BigDecimal potentialpchs;

    /**
     * 市场覆盖
     */
    @TableField("marketcoverage")
    private String marketcoverage;

    /**
     * 初始联系
     */
    @TableField("initcontact")
    private String initcontact;

    /**
     * 客户类型
     */
    @TableField("custtype")
    private String custtype;

    /**
     * 信用等级
     */
    @TableField("creditrate")
    private String creditrate;

    /**
     * 信用控制
     */
    @TableField("credithold")
    private String credithold;

    /**
     * 账户开始日期
     */
    @TableField("acctstartdate")
    private Date acctstartdate;

    /**
     * 收款
     */
    @TableField("collection")
    private String collection;

    /**
     * 客户ID
     */
    @TableField("custid")
    private String custid;

    /**
     * 关联子公司
     */
    @TableField("relatedsub")
    private String relatedsub;

    /**
     * 税号
     */
    @TableField("taxno")
    private String taxno;

    /**
     * 账号
     */
    @TableField("accountno")
    private String accountno;

    /**
     * 开户行
     */
    @TableField("bankname")
    private String bankname;

    /**
     * 信用额度
     */
    @TableField("creditquota")
    private Integer creditquota;

    /**
     * 法人代表
     */
    @TableField("legalperson")
    private String legalperson;

    /**
     * 分类名称
     */
    @TableField("fenlmc")
    private String fenlmc;

    /**
     * 供应商号
     */
    @TableField("spplyno")
    private String spplyno;

    /**
     * 进出口
     */
    @TableField("impexp")
    private String impexp;

    /**
     * 公司共享（N 不共享 Y 公司共享 D 部门共享）
     */
    @TableField("sharesign")
    private String sharesign;

    /**
     * IP名称
     */
    @TableField("IPName")
    private String IPName;

    /**
     * 注销（Y 注销 N 未注销）
     */
    @TableField("controlb")
    private String controlb;

    /**
     * 创建日期
     */
    @TableField("issuedate")
    private Date issuedate;

    /**
     * 管理员id
     */
    @TableField("managerid")
    private Integer managerid;

    /**
     * 管理日期
     */
    @TableField("managedate")
    private Date managedate;

    /**
     * 质检数量
     */
    @TableField("qualitynum")
    private Integer qualitynum;

    /**
     * 业务员id
     */
    @TableField("EmployeeID")
    private Integer employeeID;

    /**
     * 组ID
     */
    @TableField("GroupID")
    private Integer groupID;

    /**
     * 部门id
     */
    @TableField("DeptID")
    private Integer deptID;


    /**
     * 公司评价
     */
    @TableField("UserCommit")
    private String userCommit;

    /**
     * 部门（英文）
     */
    @TableField("DeptnameE")
    private String deptnameE;

    /**
     * 部门（中文）
     */
    @TableField("Deptname")
    private String deptname;

    /**
     * 移动电话
     */
    @TableField("BP")
    private String bp;

    /**
     * 密码
     */
    @TableField("Pwd")
    private String pwd;

    /**
     * 录入人
     */
    @TableField("Empid")
    private Integer empid;

    /**
     * 录入人修改（Y 允许修改 N 不允许修改）
     */
    @TableField("MngFlag")
    private String mngFlag;

    /**
     * 销售许可
     */
    @TableField("SalesLicence")
    private String salesLicence;

    /**
     * 注册资本（万USD）
     */
    @TableField("RegisteredCap")
    private BigDecimal registeredCap;

    /**
     * 经营范围
     */
    @TableField("WorkingArea")
    private String workingArea;

    /**
     * 等级
     */
    @TableField("grade")
    private String grade;

}
