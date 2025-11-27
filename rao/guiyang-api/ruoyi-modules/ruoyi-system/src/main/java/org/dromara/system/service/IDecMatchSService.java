package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.DecMatchS;
import org.dromara.system.domain.bo.DecMatchSBo;
import org.dromara.system.domain.bo.DecSaveMatchBo;
import org.dromara.system.domain.vo.DecMatchSVo;

import java.util.Collection;
import java.util.List;

/**
 * 报关单匹配Service接口
 *
 * @author Xsx
 * @date 2025-01-14
 */
public interface IDecMatchSService {

    /**
     * 查询报关单匹配
     *
     * @param pkid 主键
     * @return 报关单匹配
     */
    DecMatchSVo queryById(Long pkid);

    /**
     * 分页查询报关单匹配列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 报关单匹配分页列表
     */
    TableDataInfo<DecMatchSVo> queryPageList(DecMatchSBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的报关单匹配列表
     *
     * @param bo 查询条件
     * @return 报关单匹配列表
     */
    List<DecMatchSVo> queryList(DecMatchSBo bo);

    /**
     * 新增报关单匹配
     *
     * @param bo 报关单匹配
     * @return 是否新增成功
     */
    Boolean insertByBo(DecMatchSBo bo);

    /**
     * 修改报关单匹配
     *
     * @param bo 报关单匹配
     * @return 是否修改成功
     */
    Boolean updateByBo(DecMatchSBo bo);

    /**
     * 校验并批量删除报关单匹配信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    boolean insertBatch(List<DecMatchSBo> DecMatchSBos);

    List<DecMatchS> listMatchs(String entryId);

    void saveProcess(DecSaveMatchBo bo);
}
