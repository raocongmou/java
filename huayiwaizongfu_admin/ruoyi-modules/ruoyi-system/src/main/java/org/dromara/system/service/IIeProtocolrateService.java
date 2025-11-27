package org.dromara.system.service;

import org.dromara.system.domain.IeProtocolrate;
import org.dromara.system.domain.vo.IeProtocolrateVo;
import org.dromara.system.domain.bo.IeProtocolrateBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 出口协议明细表Service接口
 *
 * @author Xsx
 * @date 2025-01-25
 */
public interface IIeProtocolrateService {

    /**
     * 查询出口协议明细表
     *
     * @param ProRateid 主键
     * @return 出口协议明细表
     */
    IeProtocolrateVo queryById(Long ProRateid);

    /**
     * 分页查询出口协议明细表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出口协议明细表分页列表
     */
    TableDataInfo<IeProtocolrateVo> queryPageList(IeProtocolrateBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的出口协议明细表列表
     *
     * @param bo 查询条件
     * @return 出口协议明细表列表
     */
    List<IeProtocolrateVo> queryList(IeProtocolrateBo bo);

    /**
     * 新增出口协议明细表
     *
     * @param bo 出口协议明细表
     * @return 是否新增成功
     */
    Boolean insertByBo(IeProtocolrateBo bo);

    /**
     * 修改出口协议明细表
     *
     * @param bo 出口协议明细表
     * @return 是否修改成功
     */
    Boolean updateByBo(IeProtocolrateBo bo);

    /**
     * 校验并批量删除出口协议明细表信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeProtocolrateBo> IeProtocolrateBos);
}
