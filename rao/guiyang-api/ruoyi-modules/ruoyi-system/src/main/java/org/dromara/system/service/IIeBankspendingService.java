package org.dromara.system.service;

import org.dromara.system.domain.IeBankspending;
import org.dromara.system.domain.vo.IeBankspendingVo;
import org.dromara.system.domain.bo.IeBankspendingBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 商品准入多银行信息Service接口
 *
 * @author Xsx
 * @date 2025-08-18
 */
public interface IIeBankspendingService {

    /**
     * 查询商品准入多银行信息
     *
     * @param BandNo 主键
     * @return 商品准入多银行信息
     */
    IeBankspendingVo queryById(Long BandNo);

    /**
     * 分页查询商品准入多银行信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品准入多银行信息分页列表
     */
    TableDataInfo<IeBankspendingVo> queryPageList(IeBankspendingBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的商品准入多银行信息列表
     *
     * @param bo 查询条件
     * @return 商品准入多银行信息列表
     */
    List<IeBankspendingVo> queryList(IeBankspendingBo bo);

    /**
     * 新增商品准入多银行信息
     *
     * @param bo 商品准入多银行信息
     * @return 是否新增成功
     */
    Boolean insertByBo(IeBankspendingBo bo);

    /**
     * 修改商品准入多银行信息
     *
     * @param bo 商品准入多银行信息
     * @return 是否修改成功
     */
    Boolean updateByBo(IeBankspendingBo bo);

    /**
     * 校验并批量删除商品准入多银行信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeBankspendingBo> IeBankspendingBos);
}
