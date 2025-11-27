package org.dromara.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboReference;
import org.dromara.common.core.utils.ServletUtils;
import org.dromara.common.core.utils.SpringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.resource.api.RemoteFileService;
import org.dromara.resource.api.domain.RemoteFile;
import org.dromara.system.domain.WebCategory;
import org.dromara.system.domain.WebContactus;
import org.dromara.system.domain.WebProducts;
import org.dromara.system.domain.bo.WebContactusBo;
import org.dromara.system.domain.vo.WebCategoryVo;
import org.dromara.system.domain.vo.WebCompanyVo;
import org.dromara.system.domain.vo.WebProductsVo;
import org.dromara.system.mapper.WebCategoryMapper;
import org.dromara.system.mapper.WebCompanyMapper;
import org.dromara.system.mapper.WebProductsMapper;
import org.dromara.system.service.IWebContactusService;
import org.dromara.system.service.IWebDataService;
import org.dromara.system.tools.CommTools;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@DS("kingbase")
public class WebDataServiceImpl implements IWebDataService {

    private final WebCategoryMapper webCategoryMapper;
    private final WebProductsMapper webProductsMapper;
    private final WebCompanyMapper webCompanyMapper;
    @DubboReference
    private RemoteFileService remoteFileService;

    /**
     * 获取分类列表
     */
    @Override
    public TableDataInfo<WebCategory> getCategoryList(PageQuery pageQuery) {
        LambdaQueryWrapper<WebCategory> lqw = new LambdaQueryWrapper<>();

        // 分页查询
        lqw.eq(WebCategory::getStatus, 1);
        Page<WebCategory> page = webCategoryMapper.selectPage(pageQuery.build(), lqw);

        // 若依封装的分页结果
        return TableDataInfo.build(page);
    }

    /**
     * 根据分类ID获取产品列表
     */
    @Override
    public TableDataInfo<WebProductsVo> getProductsByCategory(Long categoryId, PageQuery pageQuery) {
        LambdaQueryWrapper<WebProducts> lqw = new LambdaQueryWrapper<>();
//        lqw.eq(WebProducts::getStatus, 1);
        lqw.apply("p.status = 1");
        Page<WebProductsVo> page = pageQuery.build();
        // ============ 支持 categoryName 模糊查询 ============
        // 获取当前请求上下文中的参数
        String categoryIdParam = Optional.ofNullable(RequestContextHolder.getRequestAttributes())
            .filter(attr -> attr instanceof ServletRequestAttributes)
            .map(attr -> ((ServletRequestAttributes) attr).getRequest())
            .map(req -> req.getParameter("categoryId"))
            .orElse(null);

        if (StrUtil.isNotBlank(categoryIdParam)) {
            try {
                // 避免变量冲突，改名为 parsedCategoryId 或直接 inline
                lqw.eq(WebProducts::getCategoryId, Long.valueOf(categoryIdParam));
            } catch (NumberFormatException e) {
                return TableDataInfo.build(); // 非法参数返回空
            }
        }

        page.addOrder(OrderItem.asc("p.order_num"));  // 这里的排序才会生效

        Page<WebProductsVo> result = webProductsMapper.selectVoPageEx(page, lqw);

        List<WebProductsVo> listre = result.getRecords();
        CommTools.clearStrBlank(listre);
        //去除字符串属性的前后空格
        CollUtil.map(listre, obj -> {
            //查询oss 文件
            List<RemoteFile> remoteFiles = remoteFileService.selectByIds(obj.getImageUrl());
            if (CollUtil.isNotEmpty(remoteFiles)) {
                obj.setImageUrl(remoteFiles.get(0).getUrl());
            }else{
                obj.setImageUrl(null);
            }
            if (CollUtil.isNotEmpty(remoteFiles)) {
                obj.setLogoUrl(remoteFiles.get(0).getUrl());
            }else{
                obj.setLogoUrl(null);
            }


            return obj;
        },false);

        return TableDataInfo.build(result);

    }

    /**
     * 根据企业ID获取企业信息
     */
    @Override
    public WebCompanyVo getCompanyById(Long companyId) {
//        WebCompanyVo webCompanyVo =  webCompanyMapper.selectVoByIdEx(companyId);
//        List<RemoteFile> remoteFiles = remoteFileService.selectByIds(webCompanyVo.getLogoUrl());
//        if (CollUtil.isNotEmpty(remoteFiles)) {
//            webCompanyVo.setLogoUrl(remoteFiles.get(0).getUrl());
//        }else{
//            webCompanyVo.setLogoUrl(null);
//        }
//        return webCompanyVo;
        // 1. 查询公司信息
        WebCompanyVo webCompanyVo = webCompanyMapper.selectVoById(companyId);
        if (webCompanyVo == null) return null;
        if (!ObjectUtil.equals(webCompanyVo.getStatus(), "1")) return null;

        // 3. 获取 categoryId 参数（用于精确匹配）
        String categoryIdStr = Optional.ofNullable(RequestContextHolder.getRequestAttributes())
            .filter(attr -> attr instanceof ServletRequestAttributes)
            .map(attr -> ((ServletRequestAttributes) attr).getRequest())
            .map(req -> req.getParameter("categoryId"))
            .orElse(null);

        // 2. 公司 Logo URL 转换
        List<RemoteFile> remoteFiles = remoteFileService.selectByIds(webCompanyVo.getLogoUrl());
        webCompanyVo.setLogoUrl(CollUtil.isNotEmpty(remoteFiles) ? remoteFiles.get(0).getUrl() : null);

        LambdaQueryWrapper<WebProducts> productWrapper = Wrappers.lambdaQuery(WebProducts.class)
            .eq(WebProducts::getCompanyId, companyId);

        if (StrUtil.isNotBlank(categoryIdStr)) {
            try {
                Long categoryId = Long.valueOf(categoryIdStr);
                productWrapper.eq(WebProducts::getCategoryId, categoryId);
                productWrapper.orderByAsc(WebProducts::getOrderNum);
            } catch (NumberFormatException e) {
                // 不是合法ID，返回空列表
                webCompanyVo.setCategoryList(Collections.emptyList());
                return webCompanyVo;
            }
        }

        List<WebProductsVo> productList = webProductsMapper.selectVoList(productWrapper);
        // 4. 分类挂载（仅挂真实有产品的分类）
        List<WebCategoryVo> categoryList = new ArrayList<>();
        if (CollUtil.isNotEmpty(productList)) {
            // 4.1 批量查分类
            Set<Long> categoryIds = productList.stream()
                .map(WebProductsVo::getCategoryId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

            List<WebCategoryVo> categories = webCategoryMapper.selectVoList(
                Wrappers.lambdaQuery(WebCategory.class).in(WebCategory::getCategoryId, categoryIds)
            );

            Map<Long, WebCategoryVo> categoryMap = categories.stream()
                .collect(Collectors.toMap(WebCategoryVo::getCategoryId, c -> c));

            // 4.2 批量处理图片地址
            for (WebProductsVo product : productList) {
                if (StrUtil.isNotBlank(product.getImageUrl())) {
                    List<RemoteFile> imageFiles = remoteFileService.selectByIds(product.getImageUrl());
                    product.setImageUrl(CollUtil.isNotEmpty(imageFiles) ? imageFiles.get(0).getUrl() : null);
                }
            }

            // 4.3 分类分组挂产品
            Map<Long, List<WebProductsVo>> groupedMap = productList.stream()
                .collect(Collectors.groupingBy(WebProductsVo::getCategoryId));

            for (Map.Entry<Long, List<WebProductsVo>> entry : groupedMap.entrySet()) {
                Long categoryId = entry.getKey();
                WebCategoryVo categoryVo = categoryMap.get(categoryId);
                if (categoryVo != null) {
                    categoryVo.setProductList(entry.getValue());
                    categoryList.add(categoryVo);
                }
            }
        }

        // 5. 设置分类列表
        webCompanyVo.setCategoryList(categoryList);
        return webCompanyVo;
    }

    /**
     * 添加联系表单
     * @param bo
     */
    @Override
    @DS("master")
    public void addContactUsForm(WebContactusBo bo) {
        IWebContactusService bean = SpringUtils.getBean(IWebContactusService.class);
        bo.setConIp(ServletUtils.getClientIP());
        bean.insertByBo(bo);

    }
}
