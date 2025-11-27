package org.dromara.system.service;

import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.WebCategory;
import org.dromara.system.domain.WebCompany;
import org.dromara.system.domain.WebProducts;
import org.dromara.system.domain.bo.WebContactusBo;
import org.dromara.system.domain.vo.WebCompanyVo;
import org.dromara.system.domain.vo.WebProductsVo;

import java.util.List;

public interface IWebDataService {
    /**
     * 获取所有分类列表
     */
    TableDataInfo<WebCategory> getCategoryList(PageQuery pageQuery);

    /**
     * 根据分类ID获取产品列表
     * @param categoryId 分类ID
     */
    TableDataInfo<WebProductsVo> getProductsByCategory(Long categoryId, PageQuery pageQuery);

    /**
     * 根据企业ID获取企业信息
     * @param companyId 企业ID
     */
    WebCompanyVo getCompanyById(Long companyId);

    void addContactUsForm(WebContactusBo bo);
}
