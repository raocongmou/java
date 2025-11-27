package org.dromara.system.service;

import org.dromara.system.domain.SysCusHsCodeItems;
import org.dromara.system.domain.vo.SysCusHsCodeItemsVo;
import org.dromara.system.domain.bo.SysCusHsCodeItemsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 海关编码申报要素Service接口
 *
 * @author Xsx
 * @date 2025-02-12
 */
public interface ISysCusHsCodeItemsService {

    /**
     * 查询海关编码申报要素
     *
     * @param pkid 主键
     * @return 海关编码申报要素
     */
    SysCusHsCodeItemsVo queryById(Long pkid);

    /**
     * 分页查询海关编码申报要素列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 海关编码申报要素分页列表
     */
    TableDataInfo<SysCusHsCodeItemsVo> queryPageList(SysCusHsCodeItemsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的海关编码申报要素列表
     *
     * @param bo 查询条件
     * @return 海关编码申报要素列表
     */
    List<SysCusHsCodeItemsVo> queryList(SysCusHsCodeItemsBo bo);

    /**
     * 新增海关编码申报要素
     *
     * @param bo 海关编码申报要素
     * @return 是否新增成功
     */
    Boolean insertByBo(SysCusHsCodeItemsBo bo);

    /**
     * 修改海关编码申报要素
     *
     * @param bo 海关编码申报要素
     * @return 是否修改成功
     */
    Boolean updateByBo(SysCusHsCodeItemsBo bo);

    /**
     * 校验并批量删除海关编码申报要素信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<SysCusHsCodeItemsBo> SysCusHsCodeItemsBos);
}
