package org.dromara.system.service;

import org.dromara.system.domain.HhywImpnotics1;
import org.dromara.system.domain.vo.HhywImpnotics1Vo;
import org.dromara.system.domain.bo.HhywImpnotics1Bo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 进口到单辅助Service接口
 *
 * @author Xsx
 * @date 2025-09-01
 */
public interface IHhywImpnotics1Service {

    /**
     * 查询进口到单辅助
     *
     * @param controlb 主键
     * @return 进口到单辅助
     */
    HhywImpnotics1Vo queryById(String controlb);

    /**
     * 分页查询进口到单辅助列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 进口到单辅助分页列表
     */
    TableDataInfo<HhywImpnotics1Vo> queryPageList(HhywImpnotics1Bo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的进口到单辅助列表
     *
     * @param bo 查询条件
     * @return 进口到单辅助列表
     */
    List<HhywImpnotics1Vo> queryList(HhywImpnotics1Bo bo);

    /**
     * 新增进口到单辅助
     *
     * @param bo 进口到单辅助
     * @return 是否新增成功
     */
    Boolean insertByBo(HhywImpnotics1Bo bo);

    /**
     * 修改进口到单辅助
     *
     * @param bo 进口到单辅助
     * @return 是否修改成功
     */
    Boolean updateByBo(HhywImpnotics1Bo bo);

    /**
     * 校验并批量删除进口到单辅助信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);
    boolean insertBatch(List<HhywImpnotics1Bo> HhywImpnotics1Bos);
}
