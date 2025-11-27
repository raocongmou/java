package org.dromara.system.service;

import org.dromara.system.domain.TMiddlegroundConfig;
import org.dromara.system.domain.vo.TMiddlegroundConfigVo;
import org.dromara.system.domain.bo.TMiddlegroundConfigBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 控制台数据权限设置Service接口
 *
 * @author Xsx
 * @date 2025-08-06
 */
public interface ITMiddlegroundConfigService {

    /**
     * 查询控制台数据权限设置
     *
     * @param pkid 主键
     * @return 控制台数据权限设置
     */
    TMiddlegroundConfigVo queryById(Long pkid);

    /**
     * 分页查询控制台数据权限设置列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 控制台数据权限设置分页列表
     */
    TableDataInfo<TMiddlegroundConfigVo> queryPageList(TMiddlegroundConfigBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的控制台数据权限设置列表
     *
     * @param bo 查询条件
     * @return 控制台数据权限设置列表
     */
    List<TMiddlegroundConfigVo> queryList(TMiddlegroundConfigBo bo);

    /**
     * 新增控制台数据权限设置
     *
     * @param bo 控制台数据权限设置
     * @return 是否新增成功
     */
    Boolean insertByBo(TMiddlegroundConfigBo bo);

    /**
     * 修改控制台数据权限设置
     *
     * @param bo 控制台数据权限设置
     * @return 是否修改成功
     */
    Boolean updateByBo(TMiddlegroundConfigBo bo);

    /**
     * 校验并批量删除控制台数据权限设置信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<TMiddlegroundConfigBo> TMiddlegroundConfigBos);
}
