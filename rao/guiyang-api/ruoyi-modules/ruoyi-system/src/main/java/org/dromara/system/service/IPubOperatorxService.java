package org.dromara.system.service;

import org.dromara.system.domain.PubOperatorx;
import org.dromara.system.domain.vo.PubOperatorxVo;
import org.dromara.system.domain.bo.PubOperatorxBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 账号登录信息Service接口
 *
 * @author Xsx
 * @date 2025-07-03
 */
public interface IPubOperatorxService {

    /**
     * 查询账号登录信息
     *
     * @param OperatorID 主键
     * @return 账号登录信息
     */
    PubOperatorxVo queryById(Long OperatorID);

    /**
     * 分页查询账号登录信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 账号登录信息分页列表
     */
    TableDataInfo<PubOperatorxVo> queryPageList(PubOperatorxBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的账号登录信息列表
     *
     * @param bo 查询条件
     * @return 账号登录信息列表
     */
    List<PubOperatorxVo> queryList(PubOperatorxBo bo);

    /**
     * 新增账号登录信息
     *
     * @param bo 账号登录信息
     * @return 是否新增成功
     */
    Boolean insertByBo(PubOperatorxBo bo);

    /**
     * 修改账号登录信息
     *
     * @param bo 账号登录信息
     * @return 是否修改成功
     */
    Boolean updateByBo(PubOperatorxBo bo);

    /**
     * 校验并批量删除账号登录信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<PubOperatorxBo> PubOperatorxBos);
}
