package org.dromara.system.service;

import org.dromara.system.domain.HrJobpostx;
import org.dromara.system.domain.vo.HrJobpostxVo;
import org.dromara.system.domain.bo.HrJobpostxBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 【请填写功能名称】Service接口
 *
 * @author Xsx
 * @date 2025-07-10
 */
public interface IHrJobpostxService {

    /**
     * 查询【请填写功能名称】
     *
     * @param JobPostID 主键
     * @return 【请填写功能名称】
     */
    HrJobpostxVo queryById(Long JobPostID);

    /**
     * 分页查询【请填写功能名称】列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 【请填写功能名称】分页列表
     */
    TableDataInfo<HrJobpostxVo> queryPageList(HrJobpostxBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的【请填写功能名称】列表
     *
     * @param bo 查询条件
     * @return 【请填写功能名称】列表
     */
    List<HrJobpostxVo> queryList(HrJobpostxBo bo);

    /**
     * 新增【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否新增成功
     */
    Boolean insertByBo(HrJobpostxBo bo);

    /**
     * 修改【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否修改成功
     */
    Boolean updateByBo(HrJobpostxBo bo);

    /**
     * 校验并批量删除【请填写功能名称】信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<HrJobpostxBo> HrJobpostxBos);
}
