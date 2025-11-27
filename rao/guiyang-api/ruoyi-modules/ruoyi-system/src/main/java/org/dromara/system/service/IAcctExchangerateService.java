package org.dromara.system.service;

import org.dromara.system.domain.vo.AcctExchangerateVo;
import org.dromara.system.domain.bo.AcctExchangerateBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/**
 * 汇率Service接口
 *
 * @author Xsx
 * @date 2025-01-02
 */
public interface IAcctExchangerateService {

    /**
     * 查询汇率
     *
     * @param pkid 主键
     * @return 汇率
     */
    AcctExchangerateVo queryById(Long pkid);

    /**
     * 分页查询汇率列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 汇率分页列表
     */
    TableDataInfo<AcctExchangerateVo> queryPageList(AcctExchangerateBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的汇率列表
     *
     * @param bo 查询条件
     * @return 汇率列表
     */
    List<AcctExchangerateVo> queryList(AcctExchangerateBo bo);

    /**
     * 新增汇率
     *
     * @param bo 汇率
     * @return 是否新增成功
     */
    Boolean insertByBo(AcctExchangerateBo bo);

    /**
     * 修改汇率
     *
     * @param bo 汇率
     * @return 是否修改成功
     */
    Boolean updateByBo(AcctExchangerateBo bo);

    /**
     * 校验并批量删除汇率信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);

    HashMap<String, Object> queryBycode(String code);

    /**
     * 查询今日更新汇率数量
     */
    boolean queryTodayCount();

    Boolean refeash();
}
