package org.dromara.system.service;

import jakarta.servlet.http.HttpServletResponse;
import org.dromara.system.domain.HhywFinancesummary;
import org.dromara.system.domain.vo.HhywFinancesummaryVo;
import org.dromara.system.domain.bo.HhywFinancesummaryBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 进口资金台账Service接口
 *
 * @author Xsx
 * @date 2025-11-10
 */
public interface IHhywFinancesummaryService {

    /**
     * 查询进口资金台账
     *
     * @param employeeId 主键
     * @return 进口资金台账
     */
    TableDataInfo<HhywFinancesummaryVo> queryById( PageQuery pageQuery,Long employeeId);

    /**
     * 分页查询进口资金台账列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 进口资金台账分页列表
     */
    TableDataInfo<HhywFinancesummaryVo> queryPageList(HhywFinancesummaryBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的进口资金台账列表
     *
     * @param bo 查询条件
     * @return 进口资金台账列表
     */
    List<HhywFinancesummaryVo> queryList(HhywFinancesummaryBo bo);

    /**
     * 新增进口资金台账
     *
     * @param bo 进口资金台账
     * @return 是否新增成功
     */
    Boolean insertByBo(HhywFinancesummaryBo bo);

    /**
     * 修改进口资金台账
     *
     * @param bo 进口资金台账
     * @return 是否修改成功
     */
    Boolean updateByBo(HhywFinancesummaryBo bo);

    /**
     * 校验并批量删除进口资金台账信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<HhywFinancesummaryBo> HhywFinancesummaryBos);

    HhywFinancesummaryVo queryLatestByEmployeeId(Long employeeId);

    List<HhywFinancesummaryVo> queryAllByEmployeeId(Long employeeId);

    void exportExcel(HhywFinancesummaryBo bo, HttpServletResponse response);
}
