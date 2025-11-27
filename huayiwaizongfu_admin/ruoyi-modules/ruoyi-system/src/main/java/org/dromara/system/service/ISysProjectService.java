package org.dromara.system.service;

import org.dromara.system.domain.SysProject;
import org.dromara.system.domain.vo.SysProjectVo;
import org.dromara.system.domain.bo.SysProjectBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 项目Service接口
 *
 * @author Xsx
 * @date 2024-12-24
 */
public interface ISysProjectService {

    /**
     * 查询项目
     *
     * @param projectId 主键
     * @return 项目
     */
    SysProjectVo queryById(Long projectId);

    /**
     * 分页查询项目列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 项目分页列表
     */
    TableDataInfo<SysProjectVo> queryPageList(SysProjectBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的项目列表
     *
     * @param bo 查询条件
     * @return 项目列表
     */
    List<SysProjectVo> queryList(SysProjectBo bo);

    /**
     * 新增项目
     *
     * @param bo 项目
     * @return 是否新增成功
     */
    Boolean insertByBo(SysProjectBo bo);

    /**
     * 修改项目
     *
     * @param bo 项目
     * @return 是否修改成功
     */
    Boolean updateByBo(SysProjectBo bo);

    /**
     * 校验并批量删除项目信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
