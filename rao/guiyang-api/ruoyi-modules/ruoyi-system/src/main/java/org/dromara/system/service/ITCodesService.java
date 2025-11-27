package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.TCodesBo;
import org.dromara.system.domain.vo.TCodesVo;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 海关基础数据详情Service接口
 *
 * @author Xsx
 * @date 2025-01-09
 */
public interface ITCodesService {

    /**
     * 查询海关基础数据详情
     *
     * @param pkid 主键
     * @return 海关基础数据详情
     */
    TCodesVo queryById(Long pkid);

    /**
     * 分页查询海关基础数据详情列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 海关基础数据详情分页列表
     */
    TableDataInfo<TCodesVo> queryPageList(TCodesBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的海关基础数据详情列表
     *
     * @param bo 查询条件
     * @return 海关基础数据详情列表
     */
    List<TCodesVo> queryList(TCodesBo bo);

    /**
     * 新增海关基础数据详情
     *
     * @param bo 海关基础数据详情
     * @return 是否新增成功
     */
    Boolean insertByBo(TCodesBo bo);

    /**
     * 修改海关基础数据详情
     *
     * @param bo 海关基础数据详情
     * @return 是否修改成功
     */
    Boolean updateByBo(TCodesBo bo);

    /**
     * 校验并批量删除海关基础数据详情信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);


    TableDataInfo<Map<String,String>> getTCodesMap(String codeobj, String searchv, PageQuery pageQuery);
}
