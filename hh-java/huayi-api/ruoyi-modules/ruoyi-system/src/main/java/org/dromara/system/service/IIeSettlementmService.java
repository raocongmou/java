package org.dromara.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IeSettlementm;
import org.dromara.system.domain.bo.IeSettlementmBo;
import org.dromara.system.domain.vo.IeSettlementdVo;
import org.dromara.system.domain.vo.IeSettlementmVo;
import org.dromara.system.domain.vo.IeSettlementsVo;

import java.util.Collection;
import java.util.List;

/**
 * 【请填写功能名称】Service接口
 *
 * @author Xsx
 * @date 2025-01-21
 */
public interface IIeSettlementmService extends IService<IeSettlementm> {

    /**
     * 查询【请填写功能名称】
     *
     * @param pkid 主键
     * @return 【请填写功能名称】
     */
    IeSettlementmVo queryById(Long pkid);

    /**
     * 分页查询【请填写功能名称】列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 【请填写功能名称】分页列表
     */
    TableDataInfo<IeSettlementmVo> queryPageList(IeSettlementmBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的【请填写功能名称】列表
     *
     * @param bo 查询条件
     * @return 【请填写功能名称】列表
     */
    List<IeSettlementmVo> queryList(IeSettlementmBo bo);

    /**
     * 新增【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否新增成功
     */
    Boolean insertByBo(IeSettlementmBo bo);

    /**
     * 修改【请填写功能名称】
     *
     * @param bo 【请填写功能名称】
     * @return 是否修改成功
     */
    Boolean updateByBo(IeSettlementmBo bo);

    /**
     * 校验并批量删除【请填写功能名称】信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeSettlementmBo> IeSettlementmBos);

    long countByFpkid(Long fpkid);

    void confirm(IeSettlementsVo ieSettlementsVo, IeSettlementdVo ieSettlementdVo);

    void cancel(IeSettlementdVo ieSettlementdVo);
}
