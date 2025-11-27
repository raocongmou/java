package org.dromara.system.controller;

import java.util.List;
import java.util.Map;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.core.constant.Constants;
import org.dromara.common.core.constant.GlobalConstants;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.exception.user.CaptchaException;
import org.dromara.common.core.exception.user.CaptchaExpireException;
import org.dromara.common.core.utils.MessageUtils;
import org.dromara.common.core.utils.ServletUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.redis.utils.RedisUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.system.domain.vo.ReviewedUserinfoVo;
import org.dromara.system.domain.bo.ReviewedUserinfoBo;
import org.dromara.system.service.IReviewedUserinfoService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 首页注册的待审核用户信息
 * 前端访问路由地址为:/system/reviewedUserinfo
 *
 * @author Xsx
 * @date 2025-07-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/reviewedUserinfo")
public class ReviewedUserinfoController extends BaseController {

    private final IReviewedUserinfoService reviewedUserinfoService;

    /**
     * 查询首页注册的待审核用户信息列表
     */
//    @SaCheckPermission("system:reviewedUserinfo:list")
//    @GetMapping("/list")
//    public TableDataInfo<ReviewedUserinfoVo> list(ReviewedUserinfoBo bo, PageQuery pageQuery) {
//        return reviewedUserinfoService.queryPageList(bo, pageQuery);
//    }

    /**
     * 导出首页注册的待审核用户信息列表
     */
//    @SaCheckPermission("system:reviewedUserinfo:export")
//    @Log(title = "首页注册的待审核用户信息", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(ReviewedUserinfoBo bo, HttpServletResponse response) {
//        List<ReviewedUserinfoVo> list = reviewedUserinfoService.queryList(bo);
//        ExcelUtil.exportExcel(list, "首页注册的待审核用户信息", ReviewedUserinfoVo.class, response);
//    }

    /**
     * 获取首页注册的待审核用户信息详细信息
     *
     * @param pkid 主键
     */
//    @SaCheckPermission(value = {"system:reviewedUserinfo:query","system:basic:query"}, mode = SaMode.OR)
//    @GetMapping("/{pkid}")
//    public R<ReviewedUserinfoVo> getInfo(@NotNull(message = "主键不能为空")
//                                     @PathVariable Long pkid) {
//        return R.ok(reviewedUserinfoService.queryById(pkid));
//    }

    /**
     * 新增首页注册的待审核用户信息
     */
//    @SaCheckPermission("system:reviewedUserinfo:add")
//    @Log(title = "首页注册的待审核用户信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@RequestBody ReviewedUserinfoBo bo) {
        Map<String, Object> params = bo.getParams();
        Object yzm = params.get("yzm");
        if (ObjectUtil.isEmpty(yzm)) {
            return R.fail("请输入验证码");
        }

        this.validateCaptcha(yzm.toString(), params.get("uuid").toString());
        bo.setStatus(null);
        bo.setIsCreate(null);
        bo.setCreatetime(DateUtil.date());
        if (ObjectUtil.equals(bo.getAcceptedTerms(), "1")) {
            //写入时间和IP
            bo.setAcceptedTime(DateUtil.date());
            bo.setAcceptedIp(ServletUtils.getClientIP());
        }
        return toAjax(reviewedUserinfoService.insertByBo(bo));
    }

    /**
     * 修改首页注册的待审核用户信息
     */
//    @SaCheckPermission("system:reviewedUserinfo:edit")
//    @Log(title = "首页注册的待审核用户信息", businessType = BusinessType.UPDATE)
//    @RepeatSubmit()
//    @PutMapping()
//    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ReviewedUserinfoBo bo) {
//        return toAjax(reviewedUserinfoService.updateByBo(bo));
//    }

    /**
     * 删除首页注册的待审核用户信息
     *
     * @param pkids 主键串
     */
//    @SaCheckPermission("system:reviewedUserinfo:remove")
//    @Log(title = "首页注册的待审核用户信息", businessType = BusinessType.DELETE)
//    @DeleteMapping("/{pkids}")
//    public R<Void> remove(@NotEmpty(message = "主键不能为空")
//                          @PathVariable Long[] pkids) {
//        return toAjax(reviewedUserinfoService.deleteWithValidByIds(List.of(pkids), true));
//    }

    private void validateCaptcha(String code, String uuid) {
        String verifyKey = GlobalConstants.CAPTCHA_CODE_KEY + StringUtils.blankToDefault(uuid, "");
        String captcha = RedisUtils.getCacheObject(verifyKey);
        RedisUtils.deleteObject(verifyKey);
        if (captcha == null) {
            throw new ServiceException("请填写验证码");
        }
        if (!code.equalsIgnoreCase(captcha)) {
            throw new ServiceException("验证码有误！");
        }
    }
}
