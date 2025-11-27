package org.dromara.system.service;

import org.dromara.system.domain.WebContactus;
import org.dromara.system.domain.vo.WebContactusVo;
import org.dromara.system.domain.bo.WebContactusBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 官网联系我们的提交单Service接口
 *
 * @author Xsx
 * @date 2025-10-23
 */
public interface IWebContactusService {

    /**
     * 查询官网联系我们的提交单
     *
     * @param pkid 主键
     * @return 官网联系我们的提交单
     */
    WebContactusVo queryById(Long pkid);

    /**
     * 分页查询官网联系我们的提交单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 官网联系我们的提交单分页列表
     */
    TableDataInfo<WebContactusVo> queryPageList(WebContactusBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的官网联系我们的提交单列表
     *
     * @param bo 查询条件
     * @return 官网联系我们的提交单列表
     */
    List<WebContactusVo> queryList(WebContactusBo bo);

    /**
     * 新增官网联系我们的提交单
     *
     * @param bo 官网联系我们的提交单
     * @return 是否新增成功
     */
    Boolean insertByBo(WebContactusBo bo);

    /**
     * 修改官网联系我们的提交单
     *
     * @param bo 官网联系我们的提交单
     * @return 是否修改成功
     */
    Boolean updateByBo(WebContactusBo bo);

    /**
     * 校验并批量删除官网联系我们的提交单信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<WebContactusBo> WebContactusBos);
}
