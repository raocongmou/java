package org.dromara.system.service;

import org.dromara.system.domain.IeReftablex;
import org.dromara.system.domain.vo.IeReftablexVo;
import org.dromara.system.domain.bo.IeReftablexBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 业务基础数据主Service接口
 *
 * @author Xsx
 * @date 2025-01-08
 */
public interface IIeReftablexService {

    /**
     * 查询业务基础数据主
     *
     * @param RefID 主键
     * @return 业务基础数据主
     */
    IeReftablexVo queryById(Long RefID);

    /**
     * 分页查询业务基础数据主列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 业务基础数据主分页列表
     */
    TableDataInfo<IeReftablexVo> queryPageList(IeReftablexBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的业务基础数据主列表
     *
     * @param bo 查询条件
     * @return 业务基础数据主列表
     */
    List<IeReftablexVo> queryList(IeReftablexBo bo);

    /**
     * 新增业务基础数据主
     *
     * @param bo 业务基础数据主
     * @return 是否新增成功
     */
    Boolean insertByBo(IeReftablexBo bo);

    /**
     * 修改业务基础数据主
     *
     * @param bo 业务基础数据主
     * @return 是否修改成功
     */
    Boolean updateByBo(IeReftablexBo bo);

    /**
     * 校验并批量删除业务基础数据主信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
