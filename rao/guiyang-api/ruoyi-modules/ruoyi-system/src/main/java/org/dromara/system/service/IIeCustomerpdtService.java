package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.IeCustomerpdt;
import org.dromara.system.domain.vo.IeCustomerpdtVo;
import org.dromara.system.domain.bo.IeCustomerpdtBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 商品准入Service接口
 *
 * @author Xsx
 * @date 2025-08-15
 */
public interface IIeCustomerpdtService {

    /**
     * 查询商品准入
     *
     * @param custid 主键
     * @return 商品准入
     */
    IeCustomerpdtVo queryById(Long custid);

    /**
     * 分页查询商品准入列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品准入分页列表
     */
    TableDataInfo<IeCustomerpdtVo> queryPageList(IeCustomerpdtBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的商品准入列表
     *
     * @param bo 查询条件
     * @return 商品准入列表
     */
    List<IeCustomerpdtVo> queryList(IeCustomerpdtBo bo);

    /**
     * 新增商品准入
     *
     * @param bo 商品准入
     * @return 是否新增成功
     */
    Boolean insertByBo(IeCustomerpdtBo bo);

    /**
     * 修改商品准入
     *
     * @param bo 商品准入
     * @return 是否修改成功
     */
    Boolean updateByBo(IeCustomerpdtBo bo);

    /**
     * 校验并批量删除商品准入信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeCustomerpdtBo> IeCustomerpdtBos);

    void tijiaoshenhe(JSONObject param);

    void passshenpi(JSONObject param);

    String denyinvo(JSONObject param);
}
