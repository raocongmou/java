package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.dromara.system.domain.HhywEmpcontractm;
import org.dromara.system.domain.HhywEmpcontractsaccept;
import org.dromara.system.domain.bo.HhywEmpcontractsacceptBo;
import org.dromara.system.domain.vo.HhywEmpcontractmVo;
import org.dromara.system.domain.bo.HhywEmpcontractmBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.system.domain.vo.HhywImpcontractmVo;

import java.util.Collection;
import java.util.List;

/**
 * 进口订单受理商品明细Service接口
 *
 * @author Xsx
 * @date 2025-11-11
 */
public interface IHhywEmpcontractmService {

    /**
     * 查询进口订单受理商品明细
     *
     * @param empordermId 主键
     * @return 进口订单受理商品明细
     */
    HhywEmpcontractmVo queryById(Long empordermId);

    /**
     * 分页查询进口订单受理商品明细列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 进口订单受理商品明细分页列表
     */
    TableDataInfo<HhywEmpcontractmVo> queryPageList(HhywEmpcontractmBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的进口订单受理商品明细列表
     *
     * @param bo 查询条件
     * @return 进口订单受理商品明细列表
     */
    List<HhywEmpcontractmVo> queryList(HhywEmpcontractmBo bo);

    /**
     * 新增进口订单受理商品明细
     *
     * @param bo 进口订单受理商品明细
     * @return 是否新增成功
     */
    Boolean insertByBo(HhywEmpcontractmBo bo);

    /**
     * 修改进口订单受理商品明细
     *
     * @param bo 进口订单受理商品明细
     * @return 是否修改成功
     */
    Boolean updateByBo(HhywEmpcontractmBo bo);

    /**
     * 校验并批量删除进口订单受理商品明细信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    boolean insertBatch(List<HhywEmpcontractmBo> HhywEmpcontractmBos);

    void updateItemData(JSONObject param, HhywEmpcontractsacceptBo empcontractsacceptBo, HhywEmpcontractsaccept oldEmpcontracts);

    void delList(List<HhywEmpcontractmBo> ieInvoicembosDel);

    void removeallByEmpordersids(Long[] empOrderSids);

    List<HhywEmpcontractmVo> getDetailByImpordersid(Long empordermids);
}
