package org.dromara.system.service;

import org.dromara.system.domain.UserDept;
import org.dromara.system.domain.vo.UserDeptVo;
import org.dromara.system.domain.bo.UserDeptBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 部门用户关联Service接口
 *
 * @author Xsx
 * @date 2024-12-24
 */
public interface IUserDeptService {

    /**
     * 查询部门用户关联
     *
     * @param userId 主键
     * @return 部门用户关联
     */
    UserDeptVo queryById(Long userId);

    /**
     * 分页查询部门用户关联列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 部门用户关联分页列表
     */
    TableDataInfo<UserDeptVo> queryPageList(UserDeptBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的部门用户关联列表
     *
     * @param bo 查询条件
     * @return 部门用户关联列表
     */
    List<UserDeptVo> queryList(UserDeptBo bo);

    /**
     * 新增部门用户关联
     *
     * @param bo 部门用户关联
     * @return 是否新增成功
     */
    Boolean insertByBo(UserDeptBo bo);

    /**
     * 修改部门用户关联
     *
     * @param bo 部门用户关联
     * @return 是否修改成功
     */
    Boolean updateByBo(UserDeptBo bo);

    /**
     * 校验并批量删除部门用户关联信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
