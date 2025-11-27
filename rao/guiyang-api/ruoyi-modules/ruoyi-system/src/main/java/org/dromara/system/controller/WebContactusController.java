package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.core.utils.ServletUtils;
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
import org.dromara.system.domain.vo.WebContactusVo;
import org.dromara.system.domain.bo.WebContactusBo;
import org.dromara.system.service.IWebContactusService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 官网联系咨询表单
 * 前端访问路由地址为:/system/contactus
 *
 * @author Xsx
 * @date 2025-10-23
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/contactus")
public class WebContactusController extends BaseController {

    private final IWebContactusService webContactusService;

    /**
     * 查询官网联系我们的提交单列表
     */
    @SaCheckPermission("system:contactus:list")
    @GetMapping("/list")
    public TableDataInfo<WebContactusVo> list(WebContactusBo bo, PageQuery pageQuery) {
        return webContactusService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出官网联系我们的提交单列表
     */
    @SaCheckPermission("system:contactus:export")
    @Log(title = "官网联系我们的提交单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(WebContactusBo bo, HttpServletResponse response) {
        List<WebContactusVo> list = webContactusService.queryList(bo);
        ExcelUtil.exportExcel(list, "官网联系我们的提交单", WebContactusVo.class, response);
    }

    /**
     * 获取官网联系我们的提交单详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:contactus:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<WebContactusVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(webContactusService.queryById(pkid));
    }

    /**
     * 新增官网联系我们的提交单
     */
    @SaCheckPermission("system:contactus:add")
    @Log(title = "官网联系我们的提交单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody WebContactusBo bo) {
        //添加IP地址
        String ip = ServletUtils.getClientIP();
        bo.setConIp(ip);
        return toAjax(webContactusService.insertByBo(bo));
    }

    /**
     * 修改官网联系我们的提交单
     */
    @SaCheckPermission("system:contactus:edit")
    @Log(title = "官网联系我们的提交单", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody WebContactusBo bo) {
        return toAjax(webContactusService.updateByBo(bo));
    }

    /**
     * 删除官网联系我们的提交单
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:contactus:remove")
    @Log(title = "官网联系我们的提交单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(webContactusService.deleteWithValidByIds(List.of(pkids), true));
    }
}
