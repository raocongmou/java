package org.dromara.system.service;

import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.SysDictData;
import org.dromara.system.domain.bo.DecHeadBo;
import org.dromara.system.domain.bo.DecHeadPageBo;
import org.dromara.system.domain.vo.DecHeadInExcelVo;
import org.dromara.system.domain.vo.DecHeadOutExcelVo;
import org.dromara.system.domain.vo.DecHeadPageVo;
import org.dromara.system.domain.vo.DecHeadVo;

import java.util.Collection;
import java.util.List;

/**
 * 报关单Service接口
 *
 * @author Xsx
 * @date 2025-01-14
 */
public interface IDecHeadService {

    /**
     * 查询报关单
     *
     * @param entryId 主键
     * @return 报关单
     */
    DecHeadVo queryById(String entryId);

    /**
     * 分页查询报关单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 报关单分页列表
     */
    TableDataInfo<DecHeadPageVo> queryPageList(DecHeadPageBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的报关单列表
     *
     * @param bo 查询条件
     * @return 报关单列表
     */
    List<DecHeadVo> queryList(DecHeadBo bo);

    /**
     * 新增报关单
     *
     * @param bo 报关单
     * @return 是否新增成功
     */
    Boolean insertByBo(DecHeadBo bo);

    /**
     * 修改报关单
     *
     * @param bo 报关单
     * @return 是否修改成功
     */
    Boolean updateByBo(DecHeadBo bo);

    /**
     * 校验并批量删除报关单信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);

    boolean insertBatch(List<DecHeadBo> DecHeadBos);

    void cancel(String entryId, String invNo);

    R<?> match(String entryId, String invNo);

    /**
     * 查询人员列表字典
     *
     * @param keyword
     * @return
     */
    TableDataInfo<SysDictData> employeexPageList(String keyword);

    List<DecHeadOutExcelVo> getExportList(DecHeadPageBo bo);

    List<DecHeadInExcelVo> getExportListIn(DecHeadPageBo bo);
}
