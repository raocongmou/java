package org.dromara.system.service;

import org.dromara.system.domain.HhywCheckinStock;
import org.dromara.system.domain.vo.HhywCheckinStockVo;
import org.dromara.system.domain.bo.HhywCheckinStockBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 入库单辅助Service接口
 *
 * @author Xsx
 * @date 2025-09-03
 */
public interface IHhywCheckinStockService {

    /**
     * 查询入库单辅助
     *
     * @param pkid 主键
     * @return 入库单辅助
     */
    HhywCheckinStockVo queryById(Long pkid);

    /**
     * 分页查询入库单辅助列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 入库单辅助分页列表
     */
    TableDataInfo<HhywCheckinStockVo> queryPageList(HhywCheckinStockBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的入库单辅助列表
     *
     * @param bo 查询条件
     * @return 入库单辅助列表
     */
    List<HhywCheckinStockVo> queryList(HhywCheckinStockBo bo);

    /**
     * 新增入库单辅助
     *
     * @param bo 入库单辅助
     * @return 是否新增成功
     */
    Boolean insertByBo(HhywCheckinStockBo bo);

    /**
     * 修改入库单辅助
     *
     * @param bo 入库单辅助
     * @return 是否修改成功
     */
    Boolean updateByBo(HhywCheckinStockBo bo);

    /**
     * 校验并批量删除入库单辅助信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<HhywCheckinStockBo> HhywCheckinStockBos);

    void removeallByWareHsIds(String[] wareHsIds);

    void updateBatchById(List<HhywCheckinStock> updateCheckinStocks, int i);
}
