package org.dromara.system.service;

import org.dromara.system.domain.RolelimitColumn;
import org.dromara.system.domain.vo.RolelimitColumnVo;
import org.dromara.system.domain.bo.RolelimitColumnBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 角色数据字段权限Service接口
 *
 * @author Xsx
 * @date 2024-12-16
 */
public interface IRolelimitColumnService {

    /**
     * 查询角色数据字段权限
     *
     * @param rolecolumnId 主键
     * @return 角色数据字段权限
     */
    RolelimitColumnVo queryById(Long rolecolumnId);

    /**
     * 分页查询角色数据字段权限列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 角色数据字段权限分页列表
     */
    TableDataInfo<RolelimitColumnVo> queryPageList(RolelimitColumnBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的角色数据字段权限列表
     *
     * @param bo 查询条件
     * @return 角色数据字段权限列表
     */
    List<RolelimitColumnVo> queryList(RolelimitColumnBo bo);

    /**
     * 新增角色数据字段权限
     *
     * @param bo 角色数据字段权限
     * @return 是否新增成功
     */
    Boolean insertByBo(RolelimitColumnBo bo);

    /**
     * 修改角色数据字段权限
     *
     * @param bo 角色数据字段权限
     * @return 是否修改成功
     */
    Boolean updateByBo(RolelimitColumnBo bo);

    /**
     * 校验并批量删除角色数据字段权限信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
