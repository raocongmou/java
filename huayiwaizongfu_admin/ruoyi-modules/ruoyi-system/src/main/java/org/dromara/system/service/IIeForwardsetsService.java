package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.IeForwardsetsBo;
import org.dromara.system.domain.bo.IeInvoicesBo;
import org.dromara.system.domain.spFileaudit;
import org.dromara.system.domain.vo.IeForwardsetsVo;
import org.dromara.system.domain.vo.VIeInvoicesVo;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 远期结汇Service接口
 *
 * @author Xsx
 * @date 2025-01-20
 */
public interface IIeForwardsetsService {

    /**
     * 查询远期结汇
     *
     * @param pkid 主键
     * @return 远期结汇
     */
    IeForwardsetsVo queryById(Long pkid);

    /**
     * 分页查询远期结汇列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 远期结汇分页列表
     */
    TableDataInfo<IeForwardsetsVo> queryPageList(IeForwardsetsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的远期结汇列表
     *
     * @param bo 查询条件
     * @return 远期结汇列表
     */
    List<IeForwardsetsVo> queryList(IeForwardsetsBo bo);

    /**
     * 新增远期结汇
     *
     * @param bo 远期结汇
     * @return 是否新增成功
     */
    Map<String,Object> insertByBo(IeForwardsetsBo bo);

    /**
     * 修改远期结汇
     *
     * @param bo 远期结汇
     * @return 是否修改成功
     */
    Map<String,Object> updateByBo(IeForwardsetsBo bo);

    /**
     * 校验并批量删除远期结汇信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeForwardsetsBo> IeForwardsetsBos);

    /**
     * @description:  远期结汇的付款单，包括保证金付款单和收汇水单的付款单
     * @author: 陈洋(1275)
     * @date: 2025/1/22 15:54
     * @param: [pkid远期结汇编号, type付款单类型（margin保证金，settlement收汇水单, settlementNo收汇水单编号]
     * @return: void
     */
    Boolean payment(Long pkid);


    Boolean termination(Long pkid);

    TableDataInfo<IeForwardsetsVo> getIeForwardsetsList(Integer userid, IeForwardsetsBo bo, PageQuery pageQuery);

    boolean auditapply(spFileaudit spf, Long userId);

    boolean auditcancel(spFileaudit spf, Long userId);
}
