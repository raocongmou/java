package org.dromara.system.service;

import org.dromara.system.domain.IeVendorsQxbItemLog;
import org.dromara.system.domain.vo.IeVendorsQxbItemLogVo;
import org.dromara.system.domain.bo.IeVendorsQxbItemLogBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 变更记录子Service接口
 *
 * @author Xsx
 * @date 2025-02-27
 */
public interface IIeVendorsQxbItemLogService {

    /**
     * 查询变更记录子
     *
     * @param logid 主键
     * @return 变更记录子
     */
    IeVendorsQxbItemLogVo queryById(Long logid);

    /**
     * 分页查询变更记录子列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 变更记录子分页列表
     */
    TableDataInfo<IeVendorsQxbItemLogVo> queryPageList(IeVendorsQxbItemLogBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的变更记录子列表
     *
     * @param bo 查询条件
     * @return 变更记录子列表
     */
    List<IeVendorsQxbItemLogVo> queryList(IeVendorsQxbItemLogBo bo);

    /**
     * 新增变更记录子
     *
     * @param bo 变更记录子
     * @return 是否新增成功
     */
    Boolean insertByBo(IeVendorsQxbItemLogBo bo);

    /**
     * 修改变更记录子
     *
     * @param bo 变更记录子
     * @return 是否修改成功
     */
    Boolean updateByBo(IeVendorsQxbItemLogBo bo);

    /**
     * 校验并批量删除变更记录子信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<IeVendorsQxbItemLogBo> IeVendorsQxbItemLogBos);
}
