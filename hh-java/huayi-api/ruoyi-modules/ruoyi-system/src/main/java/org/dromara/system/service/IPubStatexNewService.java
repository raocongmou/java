package org.dromara.system.service;

import org.dromara.system.domain.PubStatexNew;
import org.dromara.system.domain.vo.PubStatexNewVo;
import org.dromara.system.domain.bo.PubStatexNewBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 国内省信息Service接口
 *
 * @author Xsx
 * @date 2025-06-26
 */
public interface IPubStatexNewService {

    /**
     * 查询国内省信息
     *
     * @param StateID 主键
     * @return 国内省信息
     */
    PubStatexNewVo queryById(Long StateID);

    /**
     * 分页查询国内省信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国内省信息分页列表
     */
    TableDataInfo<PubStatexNewVo> queryPageList(PubStatexNewBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的国内省信息列表
     *
     * @param bo 查询条件
     * @return 国内省信息列表
     */
    List<PubStatexNewVo> queryList(PubStatexNewBo bo);

    /**
     * 新增国内省信息
     *
     * @param bo 国内省信息
     * @return 是否新增成功
     */
    Boolean insertByBo(PubStatexNewBo bo);

    /**
     * 修改国内省信息
     *
     * @param bo 国内省信息
     * @return 是否修改成功
     */
    Boolean updateByBo(PubStatexNewBo bo);

    /**
     * 校验并批量删除国内省信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<PubStatexNewBo> PubStatexNewBos);
}
