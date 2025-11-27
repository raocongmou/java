package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.bo.IeStandarddocBo;
import org.dromara.system.domain.vo.IeStandarddocVo;

import java.util.Collection;
import java.util.List;

/**
 * 单据编号表Service接口
 *
 * @author Xsx
 * @date 2025-01-12
 */
public interface IIeStandarddocService {

    /**
     * 查询单据编号表
     *
     * @param ObjectNo 主键
     * @return 单据编号表
     */
    IeStandarddocVo queryById(String ObjectNo);

    /**
     * 分页查询单据编号表列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 单据编号表分页列表
     */
    TableDataInfo<IeStandarddocVo> queryPageList(IeStandarddocBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的单据编号表列表
     *
     * @param bo 查询条件
     * @return 单据编号表列表
     */
    List<IeStandarddocVo> queryList(IeStandarddocBo bo);

    /**
     * 新增单据编号表
     *
     * @param bo 单据编号表
     * @return 是否新增成功
     */
    Boolean insertByBo(IeStandarddocBo bo);

    /**
     * 修改单据编号表
     *
     * @param bo 单据编号表
     * @return 是否修改成功
     */
    Boolean updateByBo(IeStandarddocBo bo);

    /**
     * 校验并批量删除单据编号表信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);

    List<IeStandarddocVo> listForgongxiang(IeStandarddocBo bo, PageQuery pageQuery);
//    boolean insertBatch(List<IeStandarddocBo> IeStandarddocBos);
}
