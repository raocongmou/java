package org.dromara.system.domain.vo;

import cn.hutool.core.map.MapUtil;
import com.baomidou.mybatisplus.annotation.TableField;
import org.dromara.system.domain.ReviewedUserinfo;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;


/**
 * 首页注册的待审核用户信息视图对象 reviewed_userinfo
 *
 * @author Xsx
 * @date 2025-07-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = ReviewedUserinfo.class)
public class ReviewedUserinfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 注册类型  u 注册客户 c 注册服务商
     */
    @ExcelProperty(value = "注册类型  u 注册客户 c 注册服务商 ")
    @JsonProperty("formtype")
    private String formtype;

    @JsonProperty("formtypename")
    private String formtypename;

    public String getFormtypename(){

        switch (this.formtype) {
            case "u":
                return "客户注册";
            case "c":
                return "服务商注册";
            default:
                return null;
        }
    }

    /**
     * 公司/个人名称
     */
    @ExcelProperty(value = "公司/个人名称")
    @JsonProperty("title")
    private String title;

    /**
     * 公司地址
     */
    @ExcelProperty(value = "公司地址")
    @JsonProperty("addr")
    private String addr;

    /**
     * 类型 0  外综服企业  1  物流服务商  2 生产企业 3 贸易公司  4 个人
     */
    @ExcelProperty(value = "类型 0  外综服企业  1  物流服务商  2 生产企业 3 贸易公司  4 个人")
    @JsonProperty("type")
    private String type;
    @JsonProperty("typename")
    private String typename;

    public String getTypename(){

        switch (this.type) {
            case "0":
                return "外综服企业";
            case "1":
                return "物流服务商";
            case "2":
                return "生产企业";
            case "3":
                return "贸易公司";
            case "4":
                return "个人";
            default:
                return null;
        }
    }


    /**
     * 注册用户名
     */
    @ExcelProperty(value = "注册用户名")
    @JsonProperty("username")
    private String username;

    /**
     * 注册密码
     */
    @ExcelProperty(value = "注册密码")
    @JsonProperty("password")
    private String password;

    /**
     * 联系电话
     */
    @ExcelProperty(value = "联系电话")
    @JsonProperty("mobile")
    private String mobile;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    @JsonProperty("createtime")
    private Date createtime;



    /**
     * 是否已创建登录信息
     */
    @JsonProperty("is_create")
    private Integer isCreate;

    @JsonProperty("is_createtitle")
    private String isCreateTitle;

    public String getIsCreateTitle(){

        switch (this.isCreate) {
            case 0:
                return "未创建";
            case 1:
                return "已创建";
            default:
                return null;
        }
    }

    /**
     * 0 未审核 1 已审核 2 审核不通过
     */
    @JsonProperty("status")
    private Integer status;
    @JsonProperty("status_title")
    private String statusTitle;

    public String getStatusTitle(){

        switch (this.status) {
            case 0:
                return "未审核";
            case 1:
                return "已审核";
            case 2:
                return "审核不通过";
            default:
                return null;
        }
    }


    /**
     * 查看时间
     */
    @JsonProperty("accepted_time")
    private Date acceptedTime;

    /**
     *是否已查看条款 0 否 1 是
     */
    @JsonProperty("accepted_terms")
    private String acceptedTerms;
    /**
     * 查看IP
     */
    @JsonProperty("accepted_ip")
    private String acceptedIp;

    @JsonProperty("company_title")
    private String companyTitle;

}
