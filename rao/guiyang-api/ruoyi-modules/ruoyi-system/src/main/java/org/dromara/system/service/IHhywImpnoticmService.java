package org.dromara.system.service;

import org.dromara.system.domain.HhywImpnoticm;
import org.dromara.system.domain.vo.HhywImpnoticmVo;
import org.dromara.system.domain.bo.HhywImpnoticmBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 商品明细表Service接口
 *
 * @author Xsx
 * @date 2025-08-26
 */
public interface IHhywImpnoticmService {

    /**
     * 查询商品明细表
     *
     * @param impnoticmid 主键
     * @return 商品明细表
     */
    HhywImpnoticmVo queryById(Long impnoticmid);

    /**
     * 分页查询商品明细表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品明细表分页列表
     */
    TableDataInfo<HhywImpnoticmVo> queryPageList(HhywImpnoticmBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的商品明细表列表
     *
     * @param bo 查询条件
     * @return 商品明细表列表
     */
    List<HhywImpnoticmVo> queryList(HhywImpnoticmBo bo);

    /**
     * 新增商品明细表
     *
     * @param bo 商品明细表
     * @return 是否新增成功
     */
    Boolean insertByBo(HhywImpnoticmBo bo);

    /**
     * 修改商品明细表
     *
     * @param bo 商品明细表
     * @return 是否修改成功
     */
    Boolean updateByBo(HhywImpnoticmBo bo);

    /**
     * 校验并批量删除商品明细表信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<HhywImpnoticmBo> HhywImpnoticmBos);
}
