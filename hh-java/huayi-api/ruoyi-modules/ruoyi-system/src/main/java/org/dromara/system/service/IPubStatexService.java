package org.dromara.system.service;

import org.dromara.system.domain.PubStatex;
import org.dromara.system.domain.vo.PubStatexVo;
import org.dromara.system.domain.bo.PubStatexBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 公共州/省Service接口
 *
 * @author Xsx
 * @date 2025-03-17
 */
public interface IPubStatexService {

    /**
     * 查询公共州/省
     *
     * @param StateID 主键
     * @return 公共州/省
     */
    PubStatexVo queryById(Long StateID);

    /**
     * 分页查询公共州/省列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公共州/省分页列表
     */
    TableDataInfo<PubStatexVo> queryPageList(PubStatexBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的公共州/省列表
     *
     * @param bo 查询条件
     * @return 公共州/省列表
     */
    List<PubStatexVo> queryList(PubStatexBo bo);

    /**
     * 新增公共州/省
     *
     * @param bo 公共州/省
     * @return 是否新增成功
     */
    Boolean insertByBo(PubStatexBo bo);

    /**
     * 修改公共州/省
     *
     * @param bo 公共州/省
     * @return 是否修改成功
     */
    Boolean updateByBo(PubStatexBo bo);

    /**
     * 校验并批量删除公共州/省信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<PubStatexBo> PubStatexBos);
}
