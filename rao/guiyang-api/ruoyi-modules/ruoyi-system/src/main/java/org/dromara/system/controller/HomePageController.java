package org.dromara.system.controller;

import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.redis.utils.RedisUtils;
import org.dromara.common.tenant.helper.TenantHelper;
import org.dromara.common.web.core.BaseController;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 首页数据
 * 前端访问路由地址为:/system/home
 *
 * @author xy
 * @date 2025-01-02
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/home")
public class HomePageController extends BaseController {


    /**
     * 查询币种列表
     */
//    @SaCheckPermission("system:click:user")
    @GetMapping("/query")
    public R<?> query() {
        return TenantHelper.ignore(() -> {
            // 从微信端获取,由ftcsp-wechat项目写入
            Integer weChatPageVisitSum = RedisUtils.getCacheObject("wechat:visit:page:sum");
            // 从redis中读取,写入由python程序写入
            Integer webPageVisitSum = RedisUtils.getCacheObject("nginx:visit:page:sum");
            return R.ok((webPageVisitSum == null ? 0 : webPageVisitSum) + (weChatPageVisitSum == null ? 0 : weChatPageVisitSum));
        });
    }

}
