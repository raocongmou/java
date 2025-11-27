package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.AcctCurrencyDictUserSortBatchBo;
import org.dromara.system.domain.bo.AcctCurrencyDictUserSortBo;
import org.dromara.system.domain.vo.AcctCurrencyDictUserSortVo;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 用户货币字典设置Service接口
 *
 * @author hudongdong
 * @date 2025-07-17
 */
public interface IAcctCurrencyDictUserSortService {

    /**
     * 查询用户货币字典设置
     *
     * @param id 主键
     * @return 用户货币字典设置
     */
    AcctCurrencyDictUserSortVo queryById(Long id);

    /**
     * 分页查询用户货币字典设置列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 用户货币字典设置分页列表
     */
    TableDataInfo<AcctCurrencyDictUserSortVo> queryPageList(AcctCurrencyDictUserSortBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的用户货币字典设置列表
     *
     * @param bo 查询条件
     * @return 用户货币字典设置列表
     */
    List<AcctCurrencyDictUserSortVo> queryList(AcctCurrencyDictUserSortBo bo);

    /**
     * 新增用户货币字典设置
     *
     * @param bo 用户货币字典设置
     * @return 是否新增成功
     */
    Boolean insertByBo(AcctCurrencyDictUserSortBo bo);

    /**
     * 修改用户货币字典设置
     *
     * @param bo 用户货币字典设置
     * @return 是否修改成功
     */
    Boolean updateByBo(AcctCurrencyDictUserSortBo bo);

    /**
     * 校验并批量删除用户货币字典设置信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    boolean batchInsertByBos(AcctCurrencyDictUserSortBatchBo bos);

    /**
     * 根据用户id查询币种排序条件
     */
    Map<String, Long> querySortByUserId();
}
