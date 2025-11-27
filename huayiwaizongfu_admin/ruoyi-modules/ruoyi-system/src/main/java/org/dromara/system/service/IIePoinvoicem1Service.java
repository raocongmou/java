package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.IePoinvoicem1;
import org.dromara.system.domain.bo.IePoinvoicesBo;
import org.dromara.system.domain.vo.IePoinvoicem1Vo;
import org.dromara.system.domain.bo.IePoinvoicem1Bo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 采购发票商品表Service接口
 *
 * @author Xsx
 * @date 2025-04-15
 */
public interface IIePoinvoicem1Service {

    /**
     * 查询采购发票商品表
     *
     * @param POMId 主键
     * @return 采购发票商品表
     */
    IePoinvoicem1Vo queryById(Long POMId);

    /**
     * 分页查询采购发票商品表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 采购发票商品表分页列表
     */
    TableDataInfo<IePoinvoicem1Vo> queryPageList(IePoinvoicem1Bo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的采购发票商品表列表
     *
     * @param bo 查询条件
     * @return 采购发票商品表列表
     */
    List<IePoinvoicem1Vo> queryList(IePoinvoicem1Bo bo);

    /**
     * 新增采购发票商品表
     *
     * @param bo 采购发票商品表
     * @return 是否新增成功
     */
    Boolean insertByBo(IePoinvoicem1Bo bo);

    /**
     * 修改采购发票商品表
     *
     * @param bo 采购发票商品表
     * @return 是否修改成功
     */
    Boolean updateByBo(IePoinvoicem1Bo bo);

    /**
     * 校验并批量删除采购发票商品表信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IePoinvoicem1Bo> IePoinvoicem1Bos);

    void edit(JSONObject param, IePoinvoicesBo iePoinvoicesBo);

    void delList(List<IePoinvoicem1Bo> iePoinvoicem1_del);
}
