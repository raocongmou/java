package org.dromara.system.domain.vo;

import lombok.Data;
import org.dromara.system.domain.HrEmployeex;

import java.io.Serial;
import java.io.Serializable;
import java.util.Set;

/**
 * 登录用户信息
 *
 * @author Michelle.Chung
 */
@Data
public class UserInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户基本信息
     */
    private SysUserVo user;

    /**
     * 菜单权限
     */
    private Set<String> permissions;

    /**
     * 角色权限
     */
    private Set<String> roles;

    /**
     * HR_EmployeeX 用户信息
     */
    private HrEmployeex employeex;

}
