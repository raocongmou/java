package org.dromara.system.service;

import org.dromara.system.domain.IeBanknumbers;
import org.dromara.system.domain.vo.IeBanknumbersVo;
import org.dromara.system.domain.bo.IeBanknumbersBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 开户行Service接口
 *
 * @author Xsx
 * @date 2025-02-28
 */
public interface IIeBanknumbersService {

    /**
     * 查询开户行
     *
     * @param pkid 主键
     * @return 开户行
     */
    IeBanknumbersVo queryById(Long pkid);

    /**
     * 分页查询开户行列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 开户行分页列表
     */
    TableDataInfo<IeBanknumbersVo> queryPageList(IeBanknumbersBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的开户行列表
     *
     * @param bo 查询条件
     * @return 开户行列表
     */
    List<IeBanknumbersVo> queryList(IeBanknumbersBo bo);

    /**
     * 新增开户行
     *
     * @param bo 开户行
     * @return 是否新增成功
     */
    Boolean insertByBo(IeBanknumbersBo bo);

    /**
     * 修改开户行
     *
     * @param bo 开户行
     * @return 是否修改成功
     */
    Boolean updateByBo(IeBanknumbersBo bo);

    /**
     * 校验并批量删除开户行信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeBanknumbersBo> IeBanknumbersBos);
}
