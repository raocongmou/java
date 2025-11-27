package org.dromara.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.system.domain.SysUserDatarole;
import org.dromara.system.domain.vo.SysUserDataroleVo;
import org.dromara.system.domain.bo.SysUserDataroleBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 用户和数据角色关联Service接口
 *
 * @author Xsx
 * @date 2024-12-17
 */
public interface ISysUserDataroleService extends IService<SysUserDatarole> {

    /**
     * 查询用户和数据角色关联
     *
     * @param userId 主键
     * @return 用户和数据角色关联
     */
    SysUserDataroleVo queryById(Long userId);

    /**
     * 分页查询用户和数据角色关联列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 用户和数据角色关联分页列表
     */
    TableDataInfo<SysUserDataroleVo> queryPageList(SysUserDataroleBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的用户和数据角色关联列表
     *
     * @param bo 查询条件
     * @return 用户和数据角色关联列表
     */
    List<SysUserDataroleVo> queryList(SysUserDataroleBo bo);

    /**
     * 新增用户和数据角色关联
     *
     * @param bo 用户和数据角色关联
     * @return 是否新增成功
     */
    Boolean insertByBo(SysUserDataroleBo bo);

    /**
     * 修改用户和数据角色关联
     *
     * @param bo 用户和数据角色关联
     * @return 是否修改成功
     */
    Boolean updateByBo(SysUserDataroleBo bo);

    /**
     * 校验并批量删除用户和数据角色关联信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
