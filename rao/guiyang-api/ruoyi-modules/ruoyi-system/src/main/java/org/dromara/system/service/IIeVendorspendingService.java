package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.vo.IeVendorspendingVo;
import org.dromara.system.domain.bo.IeVendorspendingBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 商品准入主表Service接口
 *
 * @author Xsx
 * @date 2025-08-18
 */
public interface IIeVendorspendingService {

    /**
     * 查询商品准入主表
     *
     * @param vendorno 主键
     * @return 商品准入主表
     */
    IeVendorspendingVo queryById(String vendorno);

    /**
     * 分页查询商品准入主表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品准入主表分页列表
     */
    TableDataInfo<IeVendorspendingVo> queryPageList(IeVendorspendingBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的商品准入主表列表
     *
     * @param bo 查询条件
     * @return 商品准入主表列表
     */
    List<IeVendorspendingVo> queryList(IeVendorspendingBo bo);

    /**
     * 新增商品准入主表
     *
     * @param bo 商品准入主表
     * @return 是否新增成功
     */
    Boolean insertByBo(IeVendorspendingBo bo);

    /**
     * 修改商品准入主表
     *
     * @param bo 商品准入主表
     * @return 是否修改成功
     */
    Boolean updateByBo(IeVendorspendingBo bo);

    /**
     * 校验并批量删除商品准入主表信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
    boolean insertBatch(List<IeVendorspendingBo> IeVendorspendingBos);

    String add(IeVendorspendingBo param);

    String edit(IeVendorspendingBo bo);

    TableDataInfo<IeVendorspendingVo> queryPageListV(IeVendorspendingBo bo, PageQuery pageQuery);

    void tijiaoshenhe(JSONObject param);

    void passshenpi(IeVendorspendingBo param);

    String denyinvo(JSONObject param);
}
