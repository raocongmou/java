package org.dromara.system.service;

import org.dromara.system.domain.HhywImpinvSetWare;
import org.dromara.system.domain.vo.HhywImpinvSetWareVo;
import org.dromara.system.domain.bo.HhywImpinvSetWareBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 结算单出入库信息Service接口
 *
 * @author Xsx
 * @date 2025-09-17
 */
public interface IHhywImpinvSetWareService {

    /**
     * 查询结算单出入库信息
     *
     * @param pkid 主键
     * @return 结算单出入库信息
     */
    HhywImpinvSetWareVo queryById(Long pkid);

    /**
     * 分页查询结算单出入库信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 结算单出入库信息分页列表
     */
    TableDataInfo<HhywImpinvSetWareVo> queryPageList(HhywImpinvSetWareBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的结算单出入库信息列表
     *
     * @param bo 查询条件
     * @return 结算单出入库信息列表
     */
    List<HhywImpinvSetWareVo> queryList(HhywImpinvSetWareBo bo);

    /**
     * 新增结算单出入库信息
     *
     * @param bo 结算单出入库信息
     * @return 是否新增成功
     */
    Boolean insertByBo(HhywImpinvSetWareBo bo);

    /**
     * 修改结算单出入库信息
     *
     * @param bo 结算单出入库信息
     * @return 是否修改成功
     */
    Boolean updateByBo(HhywImpinvSetWareBo bo);

    /**
     * 校验并批量删除结算单出入库信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<HhywImpinvSetWareBo> HhywImpinvSetWareBos);
}
