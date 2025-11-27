package org.dromara.system.service;

import org.dromara.system.domain.vo.DataPermissionsVo;
import org.dromara.system.domain.bo.DataPermissionsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 数据权限关联Service接口
 *
 * @author Xsx
 * @date 2024-12-24
 */
public interface IDataPermissionsService {

    Boolean insertMerge(DataPermissionsBo bo);

    Boolean removeMerge(Long[] ids);

    /**
     * 查询数据权限关联
     *
     * @param id 主键
     * @return 数据权限关联
     */
    DataPermissionsVo queryById(Long id);

    /**
     * 分页查询数据权限关联列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 数据权限关联分页列表
     */
    TableDataInfo<DataPermissionsVo> queryPageList(DataPermissionsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的数据权限关联列表
     *
     * @param bo 查询条件
     * @return 数据权限关联列表
     */
    List<DataPermissionsVo> queryList(DataPermissionsBo bo);

    /**
     * 新增数据权限关联
     *
     * @param bo 数据权限关联
     * @return 是否新增成功
     */
    Boolean insertByBo(DataPermissionsBo bo);

    /**
     * 修改数据权限关联
     *
     * @param bo 数据权限关联
     * @return 是否修改成功
     */
    Boolean updateByBo(DataPermissionsBo bo);

    /**
     * 校验并批量删除数据权限关联信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
