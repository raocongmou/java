package org.dromara.system.service;

import org.dromara.system.domain.HhywCheckoutDetail;
import org.dromara.system.domain.vo.HhywCheckoutDetailVo;
import org.dromara.system.domain.bo.HhywCheckoutDetailBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 出库单辅助Service接口
 *
 * @author Xsx
 * @date 2025-09-03
 */
public interface IHhywCheckoutDetailService {

    /**
     * 查询出库单辅助
     *
     * @param pkid 主键
     * @return 出库单辅助
     */
    HhywCheckoutDetailVo queryById(Long pkid);

    /**
     * 分页查询出库单辅助列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 出库单辅助分页列表
     */
    TableDataInfo<HhywCheckoutDetailVo> queryPageList(HhywCheckoutDetailBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的出库单辅助列表
     *
     * @param bo 查询条件
     * @return 出库单辅助列表
     */
    List<HhywCheckoutDetailVo> queryList(HhywCheckoutDetailBo bo);

    /**
     * 新增出库单辅助
     *
     * @param bo 出库单辅助
     * @return 是否新增成功
     */
    Boolean insertByBo(HhywCheckoutDetailBo bo);

    /**
     * 修改出库单辅助
     *
     * @param bo 出库单辅助
     * @return 是否修改成功
     */
    Boolean updateByBo(HhywCheckoutDetailBo bo);

    /**
     * 校验并批量删除出库单辅助信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<HhywCheckoutDetailBo> HhywCheckoutDetailBos);

    void removeallByWareHsIds(String[] wareHsIds);

    void updateBatchById(List<HhywCheckoutDetail> updateCheckoutDetails, int i);

    boolean updateBatchByBo(List<HhywCheckoutDetailBo> list);

}
