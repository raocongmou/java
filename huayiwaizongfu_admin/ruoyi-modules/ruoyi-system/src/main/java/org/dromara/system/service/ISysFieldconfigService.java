package org.dromara.system.service;

import org.dromara.system.domain.SysFieldconfig;
import org.dromara.system.domain.vo.SysFieldconfigVo;
import org.dromara.system.domain.bo.SysFieldconfigBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 自定义列字段配置Service接口
 *
 * @author Xsx
 * @date 2024-12-14
 */
public interface ISysFieldconfigService {

    /**
     * 查询自定义列字段配置
     *
     * @param id 主键
     * @return 自定义列字段配置
     */
    SysFieldconfigVo queryById(Long id);

    /**
     * 分页查询自定义列字段配置列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 自定义列字段配置分页列表
     */
    TableDataInfo<SysFieldconfigVo> queryPageList(SysFieldconfigBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的自定义列字段配置列表
     *
     * @param bo 查询条件
     * @return 自定义列字段配置列表
     */
    List<SysFieldconfigVo> queryList(SysFieldconfigBo bo);

    /**
     * 新增自定义列字段配置
     *
     * @param bo 自定义列字段配置
     * @return 是否新增成功
     */
    Boolean insertByBo(SysFieldconfigBo bo);

    /**
     * 修改自定义列字段配置
     *
     * @param bo 自定义列字段配置
     * @return 是否修改成功
     */
    Boolean updateByBo(SysFieldconfigBo bo);

    /**
     * 校验并批量删除自定义列字段配置信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    int deletecColumnConfig(Long createbyid, String storekey);
}
