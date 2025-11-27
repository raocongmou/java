package org.dromara.system.service;

import org.dromara.system.domain.SysCompany;
import org.dromara.system.domain.vo.SysCompanyVo;
import org.dromara.system.domain.bo.SysCompanyBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 公司Service接口
 *
 * @author Xsx
 * @date 2024-12-24
 */
public interface ISysCompanyService {

    /**
     * 查询公司
     *
     * @param companyId 主键
     * @return 公司
     */
    SysCompanyVo queryById(Long companyId);

    /**
     * 分页查询公司列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 公司分页列表
     */
    TableDataInfo<SysCompanyVo> queryPageList(SysCompanyBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的公司列表
     *
     * @param bo 查询条件
     * @return 公司列表
     */
    List<SysCompanyVo> queryList(SysCompanyBo bo);

    /**
     * 新增公司
     *
     * @param bo 公司
     * @return 是否新增成功
     */
    Boolean insertByBo(SysCompanyBo bo);

    /**
     * 修改公司
     *
     * @param bo 公司
     * @return 是否修改成功
     */
    Boolean updateByBo(SysCompanyBo bo);

    /**
     * 校验并批量删除公司信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
