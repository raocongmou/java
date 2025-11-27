package org.dromara.system.service;

import jakarta.validation.constraints.NotNull;
import org.dromara.system.domain.IeVendorsQxbLog;
import org.dromara.system.domain.vo.IeVendorsQxbLogVo;
import org.dromara.system.domain.bo.IeVendorsQxbLogBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 变更记录Service接口
 *
 * @author Xsx
 * @date 2025-02-27
 */
public interface IIeVendorsQxbLogService {

    /**
     * 查询变更记录
     *
     * @param logid 主键
     * @return 变更记录
     */
    IeVendorsQxbLogVo queryById(Long logid);

    /**
     * 分页查询变更记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 变更记录分页列表
     */
    TableDataInfo<IeVendorsQxbLogVo> queryPageList(IeVendorsQxbLogBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的变更记录列表
     *
     * @param bo 查询条件
     * @return 变更记录列表
     */
    List<IeVendorsQxbLogVo> queryList(IeVendorsQxbLogBo bo);

    /**
     * 新增变更记录
     *
     * @param bo 变更记录
     * @return 是否新增成功
     */
    Boolean insertByBo(IeVendorsQxbLogBo bo);

    /**
     * 修改变更记录
     *
     * @param bo 变更记录
     * @return 是否修改成功
     */
    Boolean updateByBo(IeVendorsQxbLogBo bo);

    /**
     * 校验并批量删除变更记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeVendorsQxbLogBo> IeVendorsQxbLogBos);


    int readChange(String eid, Long readMan);

    Boolean hasReadDatas(String eid);
}
