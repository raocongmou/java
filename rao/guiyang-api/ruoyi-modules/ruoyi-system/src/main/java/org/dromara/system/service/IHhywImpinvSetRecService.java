package org.dromara.system.service;

import org.dromara.system.domain.HhywImpinvSetRec;
import org.dromara.system.domain.vo.HhywImpinvSetRecVo;
import org.dromara.system.domain.bo.HhywImpinvSetRecBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 结算单收款信息Service接口
 *
 * @author Xsx
 * @date 2025-09-17
 */
public interface IHhywImpinvSetRecService {

    /**
     * 查询结算单收款信息
     *
     * @param pkid 主键
     * @return 结算单收款信息
     */
    HhywImpinvSetRecVo queryById(Long pkid);

    /**
     * 分页查询结算单收款信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 结算单收款信息分页列表
     */
    TableDataInfo<HhywImpinvSetRecVo> queryPageList(HhywImpinvSetRecBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的结算单收款信息列表
     *
     * @param bo 查询条件
     * @return 结算单收款信息列表
     */
    List<HhywImpinvSetRecVo> queryList(HhywImpinvSetRecBo bo);

    /**
     * 新增结算单收款信息
     *
     * @param bo 结算单收款信息
     * @return 是否新增成功
     */
    Boolean insertByBo(HhywImpinvSetRecBo bo);

    /**
     * 修改结算单收款信息
     *
     * @param bo 结算单收款信息
     * @return 是否修改成功
     */
    Boolean updateByBo(HhywImpinvSetRecBo bo);

    /**
     * 校验并批量删除结算单收款信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<HhywImpinvSetRecBo> HhywImpinvSetRecBos);
}
