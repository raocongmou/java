package org.dromara.workflow.service;

import org.dromara.workflow.domain.vo.AdCompanyVo;
import org.dromara.workflow.domain.bo.AdCompanyBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 服务商审批Service接口
 *
 * @author xsx
 * @date 2024-11-12
 */
public interface IAdCompanyService {

    /**
     * 查询服务商审批
     *
     * @param id 主键
     * @return 服务商审批
     */
    AdCompanyVo queryById(Long id);

    /**
     * 分页查询服务商审批列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 服务商审批分页列表
     */
    TableDataInfo<AdCompanyVo> queryPageList(AdCompanyBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的服务商审批列表
     *
     * @param bo 查询条件
     * @return 服务商审批列表
     */
    List<AdCompanyVo> queryList(AdCompanyBo bo);

    /**
     * 新增服务商审批
     *
     * @param bo 服务商审批
     * @return 是否新增成功
     */
    AdCompanyVo insertByBo(AdCompanyBo bo);

    /**
     * 修改服务商审批
     *
     * @param bo 服务商审批
     * @return 是否修改成功
     */
    AdCompanyVo updateByBo(AdCompanyBo bo);

    /**
     * 校验并批量删除服务商审批信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
