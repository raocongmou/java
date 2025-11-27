package org.dromara.system.service;

import org.dromara.system.domain.HhywIsinvoicem;
import org.dromara.system.domain.vo.HhywIsinvoicemVo;
import org.dromara.system.domain.bo.HhywIsinvoicemBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 国内销售开票主表Service接口
 *
 * @author Xsx
 * @date 2025-09-30
 */
public interface IHhywIsinvoicemService {

    /**
     * 查询国内销售开票主表
     *
     * @param ISMId 主键
     * @return 国内销售开票主表
     */
    HhywIsinvoicemVo queryById(Long ISMId);

    /**
     * 分页查询国内销售开票主表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 国内销售开票主表分页列表
     */
    TableDataInfo<HhywIsinvoicemVo> queryPageList(HhywIsinvoicemBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的国内销售开票主表列表
     *
     * @param bo 查询条件
     * @return 国内销售开票主表列表
     */
    List<HhywIsinvoicemVo> queryList(HhywIsinvoicemBo bo);

    /**
     * 新增国内销售开票主表
     *
     * @param bo 国内销售开票主表
     * @return 是否新增成功
     */
    Boolean insertByBo(HhywIsinvoicemBo bo);

    /**
     * 修改国内销售开票主表
     *
     * @param bo 国内销售开票主表
     * @return 是否修改成功
     */
    Boolean updateByBo(HhywIsinvoicemBo bo);

    /**
     * 校验并批量删除国内销售开票主表信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<HhywIsinvoicemBo> HhywIsinvoicemBos);
}
