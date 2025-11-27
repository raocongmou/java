package org.dromara.system.service;

import org.dromara.system.domain.TMiddlegroundDataobjs;
import org.dromara.system.domain.vo.TMiddlegroundDataobjsVo;
import org.dromara.system.domain.bo.TMiddlegroundDataobjsBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 控制台基础数据分类Service接口
 *
 * @author Xsx
 * @date 2025-08-06
 */
public interface ITMiddlegroundDataobjsService {

    /**
     * 查询控制台基础数据分类
     *
     * @param pkid 主键
     * @return 控制台基础数据分类
     */
    TMiddlegroundDataobjsVo queryById(Long pkid);

    /**
     * 分页查询控制台基础数据分类列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 控制台基础数据分类分页列表
     */
    TableDataInfo<TMiddlegroundDataobjsVo> queryPageList(TMiddlegroundDataobjsBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的控制台基础数据分类列表
     *
     * @param bo 查询条件
     * @return 控制台基础数据分类列表
     */
    List<TMiddlegroundDataobjsVo> queryList(TMiddlegroundDataobjsBo bo);

    /**
     * 新增控制台基础数据分类
     *
     * @param bo 控制台基础数据分类
     * @return 是否新增成功
     */
    Boolean insertByBo(TMiddlegroundDataobjsBo bo);

    /**
     * 修改控制台基础数据分类
     *
     * @param bo 控制台基础数据分类
     * @return 是否修改成功
     */
    Boolean updateByBo(TMiddlegroundDataobjsBo bo);

    /**
     * 校验并批量删除控制台基础数据分类信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<TMiddlegroundDataobjsBo> TMiddlegroundDataobjsBos);
}
