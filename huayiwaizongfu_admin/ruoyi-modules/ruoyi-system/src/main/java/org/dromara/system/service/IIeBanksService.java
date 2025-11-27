package org.dromara.system.service;

import org.dromara.system.domain.IeBanks;
import org.dromara.system.domain.vo.IeBanksVo;
import org.dromara.system.domain.bo.IeBanksBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 多账户Service接口
 *
 * @author Xsx
 * @date 2025-02-28
 */
public interface IIeBanksService {

    /**
     * 查询多账户
     *
     * @param BandNo 主键
     * @return 多账户
     */
    IeBanksVo queryById(Long BandNo);

    /**
     * 分页查询多账户列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 多账户分页列表
     */
    TableDataInfo<IeBanksVo> queryPageList(IeBanksBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的多账户列表
     *
     * @param bo 查询条件
     * @return 多账户列表
     */
    List<IeBanksVo> queryList(IeBanksBo bo);

    /**
     * 新增多账户
     *
     * @param bo 多账户
     * @return 是否新增成功
     */
    Boolean insertByBo(IeBanksBo bo);

    /**
     * 修改多账户
     *
     * @param bo 多账户
     * @return 是否修改成功
     */
    Boolean updateByBo(IeBanksBo bo);

    /**
     * 校验并批量删除多账户信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeBanksBo> IeBanksBos);
}
