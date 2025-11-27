package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.vo.InvAmountRateVo;
import org.dromara.system.domain.bo.InvAmountRateBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 货物资金比Service接口
 *
 * @author Xsx
 * @date 2025-07-28
 */
public interface IInvAmountRateService {

    /**
     * 查询货物资金比
     *
     * @param id 主键
     * @return 货物资金比
     */
    InvAmountRateVo queryById(Long id);

    /**
     * 分页查询货物资金比列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 货物资金比分页列表
     */
    TableDataInfo<InvAmountRateVo> queryPageList(InvAmountRateBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的货物资金比列表
     *
     * @param bo 查询条件
     * @return 货物资金比列表
     */
    List<InvAmountRateVo> queryList(InvAmountRateBo bo);

    /**
     * 新增货物资金比
     *
     * @param bo 货物资金比
     * @return 是否新增成功
     */
    Boolean insertByBo(InvAmountRateBo bo);

    /**
     * 修改货物资金比
     *
     * @param bo 货物资金比
     * @return 是否修改成功
     */
    Boolean updateByBo(InvAmountRateBo bo);

    /**
     * 校验并批量删除货物资金比信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<InvAmountRateBo> InvAmountRateBos);

    TableDataInfo<JSONObject> queryYewu(JSONObject bo, PageQuery pageQuery);

    TableDataInfo<JSONObject> queryKehu(JSONObject bo, PageQuery pageQuery);
}
