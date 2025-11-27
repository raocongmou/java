package org.dromara.system.service;

import org.dromara.system.domain.HhywImpinvSetPayfee;
import org.dromara.system.domain.vo.HhywImpinvSetPayfeeVo;
import org.dromara.system.domain.bo.HhywImpinvSetPayfeeBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 结算单付款费用信息Service接口
 *
 * @author Xsx
 * @date 2025-09-17
 */
public interface IHhywImpinvSetPayfeeService {

    /**
     * 查询结算单付款费用信息
     *
     * @param pkid 主键
     * @return 结算单付款费用信息
     */
    HhywImpinvSetPayfeeVo queryById(Long pkid);

    /**
     * 分页查询结算单付款费用信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 结算单付款费用信息分页列表
     */
    TableDataInfo<HhywImpinvSetPayfeeVo> queryPageList(HhywImpinvSetPayfeeBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的结算单付款费用信息列表
     *
     * @param bo 查询条件
     * @return 结算单付款费用信息列表
     */
    List<HhywImpinvSetPayfeeVo> queryList(HhywImpinvSetPayfeeBo bo);

    /**
     * 新增结算单付款费用信息
     *
     * @param bo 结算单付款费用信息
     * @return 是否新增成功
     */
    Boolean insertByBo(HhywImpinvSetPayfeeBo bo);

    /**
     * 修改结算单付款费用信息
     *
     * @param bo 结算单付款费用信息
     * @return 是否修改成功
     */
    Boolean updateByBo(HhywImpinvSetPayfeeBo bo);

    /**
     * 校验并批量删除结算单付款费用信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<HhywImpinvSetPayfeeBo> HhywImpinvSetPayfeeBos);
}
