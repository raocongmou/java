package org.dromara.system.domain.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Data
public class OrganizationVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 部门
     */
    private Long deptId;

    /**
     * 部门编码
     */
    private String deptNo;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 员工
     */
    private Long employeeId;

    /**
     * 员工编号
     */
    private String employeeNo;

    /**
     * 员工名称
     */
    private String employeeName;

    /**
     * 岗位名称
     */
    private String postName;

    /**
     * 创建时间
     */
    private Date createTime;

    private List<OrganizationVo> children;
}
