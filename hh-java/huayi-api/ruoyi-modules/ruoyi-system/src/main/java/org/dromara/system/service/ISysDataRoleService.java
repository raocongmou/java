package org.dromara.system.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.dromara.system.domain.vo.SysDataRoleVo;
import org.dromara.system.domain.bo.SysDataRoleBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 数据权限角色信息Service接口
 *
 * @author Xsx
 * @date 2024-12-17
 */
public interface ISysDataRoleService {

    /**
     * 查询数据权限角色信息
     *
     * @param dataroleId 主键
     * @return 数据权限角色信息
     */
    SysDataRoleVo queryById(Long dataroleId);

    /**
     * 分页查询数据权限角色信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 数据权限角色信息分页列表
     */
    TableDataInfo<SysDataRoleVo> queryPageList(SysDataRoleBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的数据权限角色信息列表
     *
     * @param bo 查询条件
     * @return 数据权限角色信息列表
     */
    List<SysDataRoleVo> queryList(SysDataRoleBo bo);

    List<SysDataRoleVo> selectVoListWithoutSuper(SysDataRoleBo bo);

    Page<SysDataRoleVo> selectVoListPageWithoutSuper(SysDataRoleBo bo, PageQuery pageQuery);

    List<Long> selectRoleListByUserId(Long userId);

    /**
     * 新增数据权限角色信息
     *
     * @param bo 数据权限角色信息
     * @return 是否新增成功
     */
    Boolean insertByBo(SysDataRoleBo bo);

    /**
     * 修改数据权限角色信息
     *
     * @param bo 数据权限角色信息
     * @return 是否修改成功
     */
    Boolean updateByBo(SysDataRoleBo bo);

    /**
     * 校验并批量删除数据权限角色信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
