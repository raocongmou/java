package org.dromara.system.domain.vo;

import org.dromara.system.domain.PubOperatorx;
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





/**
 * 账号登录信息视图对象 Pub_OperatorX
 *
 * @author Xsx
 * @date 2025-07-03
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PubOperatorx.class)
public class PubOperatorxVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("OperatorID")
    private Long OperatorID;

    /**
     * 登录名
     */
    @ExcelProperty(value = "登录名")
    @JsonProperty("LogName")
    private String LogName;

    /**
     * 用户名
     */
    @ExcelProperty(value = "用户名")
    @JsonProperty("OperatorNo")
    private String OperatorNo;

    /**
     * 关联用户id
     */
    @ExcelProperty(value = "关联用户id")
    @JsonProperty("EmployeeID")
    private Long EmployeeID;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("Description")
    private String Description;

    /**
     * 密码
     */
    @ExcelProperty(value = "密码")
    @JsonProperty("PassWord")
    private String PassWord;

    /**
     * 昵称
     */
    @ExcelProperty(value = "昵称")
    @JsonProperty("UserName")
    private String UserName;


}
