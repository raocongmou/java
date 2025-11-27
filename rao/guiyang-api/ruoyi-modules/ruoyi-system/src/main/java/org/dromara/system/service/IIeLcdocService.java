package org.dromara.system.service;

import org.dromara.system.domain.IeLcdoc;
import org.dromara.system.domain.vo.IeLcdocVo;
import org.dromara.system.domain.bo.IeLcdocBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 出口信用证Service接口
 *
 * @author Xsx
 * @date 2025-08-08
 */
public interface IIeLcdocService {

    /**
     * 查询出口信用证
     *
     * @param CreditNo 主键
     * @return 出口信用证
     */
    IeLcdocVo queryById(String CreditNo);

    /**
     * 分页查询出口信用证列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出口信用证分页列表
     */
    TableDataInfo<IeLcdocVo> queryPageList(IeLcdocBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的出口信用证列表
     *
     * @param bo 查询条件
     * @return 出口信用证列表
     */
    List<IeLcdocVo> queryList(IeLcdocBo bo);

    /**
     * 新增出口信用证
     *
     * @param bo 出口信用证
     * @return 是否新增成功
     */
    Boolean insertByBo(IeLcdocBo bo);

    /**
     * 修改出口信用证
     *
     * @param bo 出口信用证
     * @return 是否修改成功
     */
    Boolean updateByBo(IeLcdocBo bo);

    /**
     * 校验并批量删除出口信用证信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
//    boolean insertBatch(List<IeLcdocBo> IeLcdocBos);
}
