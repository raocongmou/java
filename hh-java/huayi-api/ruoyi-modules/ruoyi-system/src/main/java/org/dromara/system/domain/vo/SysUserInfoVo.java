package org.dromara.system.domain.vo;

import lombok.Data;
import org.dromara.system.domain.VEmp;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 用户信息
 *
 * @author Michelle.Chung
 */
@Data
public class SysUserInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户信息
     */
    private SysUserVo user;

    /**
     * 角色ID列表
     */
    private List<Long> roleIds;

    /**
     * 已经关联的数据权限角色列表
     */
    private List<Long> dataRoleIds;
    /**
     * 角色列表
     */
    private List<SysRoleVo> roles;

    /**
     * 数据角色列表
     */
    private List<SysDataRoleVo> dataRoles;

    /**
     * 岗位ID列表
     */
    private List<Long> postIds;

    /**
     * 岗位列表
     */
    private List<SysPostVo> posts;


    /**
     * 部门id
     */
    private List<Long> deptId;

    private VEmp emp;

}
