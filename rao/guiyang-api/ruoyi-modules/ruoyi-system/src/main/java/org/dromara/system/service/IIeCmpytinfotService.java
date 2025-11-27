package org.dromara.system.service;

import org.dromara.system.domain.bo.SysTenantBo;
import org.dromara.system.domain.vo.IeCmpytinfotVo;
import org.dromara.system.domain.bo.IeCmpytinfotBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 公司联系信息Service接口
 *
 * @author Xsx
 * @date 2025-01-09
 */
public interface IIeCmpytinfotService {

    Long getContinfoid();

    /**
     * 查询公司联系信息
     *
     * @param continfoid 主键
     * @return 公司联系信息
     */
    IeCmpytinfotVo queryById(Long continfoid);

    /**
     * 分页查询公司联系信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公司联系信息分页列表
     */
    TableDataInfo<IeCmpytinfotVo> queryPageList(IeCmpytinfotBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的公司联系信息列表
     *
     * @param bo 查询条件
     * @return 公司联系信息列表
     */
    List<IeCmpytinfotVo> queryList(IeCmpytinfotBo bo);

    /**
     * 新增公司联系信息
     *
     * @param bo 公司联系信息
     * @return 是否新增成功
     */
    Boolean insertByBo(IeCmpytinfotBo bo);

    /**
     * 修改公司联系信息
     *
     * @param bo 公司联系信息
     * @return 是否修改成功
     */
    Boolean updateByBo(IeCmpytinfotBo bo);

    /**
     * 校验并批量删除公司联系信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    IeCmpytinfotVo queryBybo(IeCmpytinfotBo bo);

    Map<String, String> queryNameByCoNameJc(Collection<String> coNameJcS);

    IeCmpytinfotVo queryCoNameByCoNameJc(String CoNameJc);

    boolean checkCmpytinfotBind(SysTenantBo bo);

    IeCmpytinfotVo getInfoByTenantId(String tenantId);

    void unbindTenantId(String tenantId);

    IeCmpytinfotVo queryByTenantId(String tenantId);
}
