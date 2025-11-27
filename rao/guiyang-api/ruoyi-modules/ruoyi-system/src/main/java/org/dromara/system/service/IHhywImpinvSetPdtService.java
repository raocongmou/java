package org.dromara.system.service;

import org.dromara.system.domain.HhywImpinvSetPdt;
import org.dromara.system.domain.vo.HhywImpinvSetPdtVo;
import org.dromara.system.domain.bo.HhywImpinvSetPdtBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 结算单进口商品表Service接口
 *
 * @author Xsx
 * @date 2025-09-17
 */
public interface IHhywImpinvSetPdtService {

    /**
     * 查询结算单进口商品表
     *
     * @param pkid 主键
     * @return 结算单进口商品表
     */
    HhywImpinvSetPdtVo queryById(Long pkid);

    /**
     * 分页查询结算单进口商品表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 结算单进口商品表分页列表
     */
    TableDataInfo<HhywImpinvSetPdtVo> queryPageList(HhywImpinvSetPdtBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的结算单进口商品表列表
     *
     * @param bo 查询条件
     * @return 结算单进口商品表列表
     */
    List<HhywImpinvSetPdtVo> queryList(HhywImpinvSetPdtBo bo);

    /**
     * 新增结算单进口商品表
     *
     * @param bo 结算单进口商品表
     * @return 是否新增成功
     */
    Boolean insertByBo(HhywImpinvSetPdtBo bo);

    /**
     * 修改结算单进口商品表
     *
     * @param bo 结算单进口商品表
     * @return 是否修改成功
     */
    Boolean updateByBo(HhywImpinvSetPdtBo bo);

    /**
     * 校验并批量删除结算单进口商品表信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<HhywImpinvSetPdtBo> HhywImpinvSetPdtBos);
}
