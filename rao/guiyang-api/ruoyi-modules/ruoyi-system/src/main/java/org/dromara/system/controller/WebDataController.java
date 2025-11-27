package org.dromara.system.controller;

import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.WebCategory;
import org.dromara.system.domain.WebContactus;
import org.dromara.system.domain.WebProducts;
import org.dromara.system.domain.WebCompany;
import org.dromara.system.domain.bo.WebContactusBo;
import org.dromara.system.domain.vo.WebCompanyVo;
import org.dromara.system.domain.vo.WebProductsVo;
import org.dromara.system.service.IWebDataService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 产品网页
 * @author xsx
 *
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/web")
public class WebDataController {


    private final IWebDataService webDataService;

    /**
     * 获取分类列表
     */
    @GetMapping("/categorylist")
    public TableDataInfo<WebCategory> getCategoryList(PageQuery pageQuery)  {
        return webDataService.getCategoryList(pageQuery);
    }

    /**
     * 根据分类ID获取产品列表
     */
    @GetMapping("/productlist")
    public TableDataInfo<WebProductsVo>  getProductsByCategory(@RequestParam(value = "categoryId", required = false) Long categoryId,
                                                               PageQuery pageQuery) {
        return webDataService.getProductsByCategory(categoryId, pageQuery);
    }

    /**
     * 根据企业ID获取企业信息
     */
    @GetMapping("/companyinfo")
    public R<WebCompanyVo> getCompanyInfo(@RequestParam("companyId") Long companyId) {
        WebCompanyVo vo = webDataService.getCompanyById(companyId);
        return R.ok(vo);
    }


    /**
     * 提交联系我们表单
     */
    @RepeatSubmit()
    @PostMapping("/contactus")
    public R<Void> contactUs(@Validated(AddGroup.class) @RequestBody WebContactusBo bo) {
        webDataService.addContactUsForm(bo);
        return R.ok();
    }
}
