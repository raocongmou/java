package org.dromara.system.service;

import org.dromara.system.domain.IeSysRiskBasedata;
import org.dromara.system.domain.vo.IeSysRiskBasedataVo;
import org.dromara.system.domain.bo.IeSysRiskBasedataBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 风险表Service接口
 *
 * @author Xsx
 * @date 2025-03-14
 */
public interface IIeSysRiskBasedataService {

    /**
     * 查询风险表
     *
     * @param pkid 主键
     * @return 风险表
     */
    IeSysRiskBasedataVo queryById(Long pkid);

    /**
     * 分页查询风险表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 风险表分页列表
     */
    TableDataInfo<IeSysRiskBasedataVo> queryPageList(IeSysRiskBasedataBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的风险表列表
     *
     * @param bo 查询条件
     * @return 风险表列表
     */
    List<IeSysRiskBasedataVo> queryList(IeSysRiskBasedataBo bo);

    /**
     * 新增风险表
     *
     * @param bo 风险表
     * @return 是否新增成功
     */
    Boolean insertByBo(IeSysRiskBasedataBo bo);

    /**
     * 修改风险表
     *
     * @param bo 风险表
     * @return 是否修改成功
     */
    Boolean updateByBo(IeSysRiskBasedataBo bo);

    /**
     * 校验并批量删除风险表信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeSysRiskBasedataBo> IeSysRiskBasedataBos);
}
