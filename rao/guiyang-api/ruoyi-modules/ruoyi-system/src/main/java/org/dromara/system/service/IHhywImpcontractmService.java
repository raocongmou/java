package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.HhywImpcontractm;
import org.dromara.system.domain.HhywImpcontracts;
import org.dromara.system.domain.bo.HhywImpcontractsBo;
import org.dromara.system.domain.vo.HhywImpcontractmVo;
import org.dromara.system.domain.bo.HhywImpcontractmBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 商品明细Service接口
 *
 * @author Xsx
 * @date 2025-08-22
 */
public interface IHhywImpcontractmService {

    /**
     * 查询商品明细
     *
     * @param ordermid 主键
     * @return 商品明细
     */
    HhywImpcontractmVo queryById(Long ordermid);

    /**
     * 分页查询商品明细列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品明细分页列表
     */
    TableDataInfo<HhywImpcontractmVo> queryPageList(HhywImpcontractmBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的商品明细列表
     *
     * @param bo 查询条件
     * @return 商品明细列表
     */
    List<HhywImpcontractmVo> queryList(HhywImpcontractmBo bo);

    /**
     * 新增商品明细
     *
     * @param bo 商品明细
     * @return 是否新增成功
     */
    Boolean insertByBo(HhywImpcontractmBo bo);

    /**
     * 修改商品明细
     *
     * @param bo 商品明细
     * @return 是否修改成功
     */
    Boolean updateByBo(HhywImpcontractmBo bo);

    /**
     * 校验并批量删除商品明细信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<HhywImpcontractmBo> HhywImpcontractmBos);

    HhywImpcontractmVo selectDetail(Long ordermid);

    Page<HhywImpcontractmVo> getDetailByImpordersid(Page<?> page, @Param("impordersid") Long impordersid);


    void updateItemData(JSONObject param, HhywImpcontractsBo impcontractsBo, HhywImpcontracts oldImpcontracts);

    void delList(List<HhywImpcontractmBo> impcontractmbosDel);

    void removeallByImpordersids(String[] impordersids);
}
