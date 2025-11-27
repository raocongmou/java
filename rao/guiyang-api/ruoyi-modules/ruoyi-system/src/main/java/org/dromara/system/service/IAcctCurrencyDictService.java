package org.dromara.system.service;

import org.dromara.system.domain.vo.AcctCurrencyDictVo;
import org.dromara.system.domain.bo.AcctCurrencyDictBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 币种字典Service接口
 *
 * @author hudongdong
 * @date 2025-07-17
 */
public interface IAcctCurrencyDictService {

    /**
     * 查询币种字典
     *
     * @param currencyCode 主键
     * @return 币种字典
     */
    AcctCurrencyDictVo queryById(String currencyCode);

    /**
     * 分页查询币种字典列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 币种字典分页列表
     */
    TableDataInfo<AcctCurrencyDictVo> queryPageList(AcctCurrencyDictBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的币种字典列表
     *
     * @param bo 查询条件
     * @return 币种字典列表
     */
    List<AcctCurrencyDictVo> queryList(AcctCurrencyDictBo bo);

    /**
     * 新增币种字典
     *
     * @param bo 币种字典
     * @return 是否新增成功
     */
    Boolean insertByBo(AcctCurrencyDictBo bo);

    /**
     * 修改币种字典
     *
     * @param bo 币种字典
     * @return 是否修改成功
     */
    Boolean updateByBo(AcctCurrencyDictBo bo);

    /**
     * 校验并批量删除币种字典信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);

    List<AcctCurrencyDictVo> listDatas(boolean flag);
}
