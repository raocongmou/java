package org.dromara.system.service;

import org.dromara.system.domain.IaDepartmentx;
import org.dromara.system.domain.vo.IaDepartmentxVo;
import org.dromara.system.domain.bo.IaDepartmentxBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.system.domain.vo.OrganizationVo;

import java.util.Collection;
import java.util.List;

/**
 * 【请填写功能名称】Service接口
 *
 * @author Xsx
 * @date 2025-07-10
 */
public interface IIaDepartmentxService {

    /**
     * 查询【请填写功能名称】
     *
     * @param DeptID 主键
     * @return 【请填写功能名称】
     */
    IaDepartmentxVo queryById(Long DeptID);

    /**
     * 分页查询【请填写功能名称】列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 【请填写功能名称】分页列表
     */
    TableDataInfo<IaDepartmentxVo> queryPageList(IaDepartmentxBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的【请填写功能名称】列表
     *
     * @param bo 查询条件
     * @return 【请填写功能名称】列表
     */
    List<IaDepartmentxVo> queryList(IaDepartmentxBo bo);

    /**
     * 新增【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否新增成功
     */
    Boolean insertByBo(IaDepartmentxBo bo);

    /**
     * 修改【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否修改成功
     */
    Boolean updateByBo(IaDepartmentxBo bo);

    /**
     * 校验并批量删除【请填写功能名称】信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IaDepartmentxBo> IaDepartmentxBos);

    List<OrganizationVo> tree(IaDepartmentxBo bo);
}
