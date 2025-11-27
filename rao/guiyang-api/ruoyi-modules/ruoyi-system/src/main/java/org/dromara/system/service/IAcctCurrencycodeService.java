package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.AcctCurrencycodeBo;
import org.dromara.system.domain.vo.AcctCurrencycodeVo;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 币种Service接口
 *
 * @author Xsx
 * @date 2025-01-02
 */
public interface IAcctCurrencycodeService {

    /**
     * 查询币种
     *
     * @param currencycode 主键
     * @return 币种
     */
    AcctCurrencycodeVo queryById(String currencycode);

    /**
     * 分页查询币种列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 币种分页列表
     */
    TableDataInfo<AcctCurrencycodeVo> queryPageList(AcctCurrencycodeBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的币种列表
     *
     * @param bo 查询条件
     * @return 币种列表
     */
    List<AcctCurrencycodeVo> queryList(AcctCurrencycodeBo bo);

    /**
     * 新增币种
     *
     * @param bo 币种
     * @return 是否新增成功
     */
    Boolean insertByBo(AcctCurrencycodeBo bo);

    /**
     * 修改币种
     *
     * @param bo 币种
     * @return 是否修改成功
     */
    Boolean updateByBo(AcctCurrencycodeBo bo);

    /**
     * 校验并批量删除币种信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    Map<String, String> queryNameByCode(Collection<String> codeList);
}
