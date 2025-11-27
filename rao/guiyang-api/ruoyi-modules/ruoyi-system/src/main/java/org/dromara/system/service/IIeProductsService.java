package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.IeProducts;
import org.dromara.system.domain.bo.IeInvoicespendingBo;
import org.dromara.system.domain.vo.IeProductsVo;
import org.dromara.system.domain.bo.IeProductsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.system.domain.vo.IeProducttaxrateVo;

import java.util.Collection;
import java.util.List;

/**
 * 商品库Service接口
 *
 * @author Xsx
 * @date 2025-08-13
 */
public interface IIeProductsService {

    /**
     * 查询商品库
     *
     * @param PdtID 主键
     * @return 商品库
     */
    IeProductsVo queryById(Long PdtID);

    /**
     * 分页查询商品库列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品库分页列表
     */
    TableDataInfo<IeProductsVo> queryPageList(IeProductsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的商品库列表
     *
     * @param bo 查询条件
     * @return 商品库列表
     */
    List<IeProductsVo> queryList(IeProductsBo bo);

    /**
     * 新增商品库
     *
     * @param bo 商品库
     * @return 是否新增成功
     */
    Boolean insertByBo(IeProductsBo bo);

    /**
     * 修改商品库
     *
     * @return 是否修改成功
     */
    IeProductsBo updateByBo(JSONObject param);

    /**
     * 校验并批量删除商品库信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 获取商品库税率
     *
     * @param pdtcodeC 商品编码
     * @return 商品库税率
     */
    IeProducttaxrateVo getTaxrateByHsCode(String pdtcodeC);

    boolean insertBatch(List<IeProductsBo> IeProductsBos);

    IeProductsBo add(JSONObject param);


}
