package org.dromara.system.service;

import cn.hutool.json.JSONObject;
import org.dromara.system.domain.WebCompany;
import org.dromara.system.domain.vo.WebCompanyVo;
import org.dromara.system.domain.bo.WebCompanyBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;

/**
 * 企业信息Service接口
 *
 * @author Xsx
 * @date 2025-10-14
 */
public interface IWebCompanyService {

    /**
     * 查询企业信息
     *
     * @param companyId 主键
     * @return 企业信息
     */
    WebCompanyVo queryById(Long companyId);

    /**
     * 分页查询企业信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 企业信息分页列表
     */
    TableDataInfo<WebCompanyVo> queryPageList(WebCompanyBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的企业信息列表
     *
     * @param bo 查询条件
     * @return 企业信息列表
     */
    List<WebCompanyVo> queryList(WebCompanyBo bo);

    /**
     * 新增企业信息
     *
     * @param bo 企业信息
     * @return 是否新增成功
     */
    Boolean insertByBo(WebCompanyBo bo);

    /**
     * 修改企业信息
     *
     * @param bo 企业信息
     * @return 是否修改成功
     */
    Boolean updateByBo(WebCompanyBo bo);

    /**
     * 校验并批量删除企业信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    boolean insertBatch(List<WebCompanyBo> WebCompanyBos);


    int add(JSONObject param);

    int edit(JSONObject param);

    int updateStatus(Long companyId, Integer status);
}
