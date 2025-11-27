package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.json.JSONObject;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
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
import org.dromara.system.domain.vo.PubDatasharesExtendVo;
import org.dromara.system.domain.bo.PubDatasharesExtendBo;
import org.dromara.system.service.IPubDatasharesExtendService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 数据共享权限
 * 前端访问路由地址为:/system/datasharesExtend
 *
 * @author Xsx
 * @date 2025-06-25
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/datasharesExtend")
public class PubDatasharesExtendController extends BaseController {

    private final IPubDatasharesExtendService pubDatasharesExtendService;

    /**
     * 查询数据共享权限列表
     */
    @SaCheckPermission("system:datasharesExtend:list")
    @GetMapping("/list")
    public TableDataInfo<PubDatasharesExtendVo> list(PubDatasharesExtendBo bo, PageQuery pageQuery) {
        return pubDatasharesExtendService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出数据共享权限列表
     */
    @SaCheckPermission("system:datasharesExtend:export")
    @Log(title = "数据共享权限", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PubDatasharesExtendBo bo, HttpServletResponse response) {
        List<PubDatasharesExtendVo> list = pubDatasharesExtendService.queryList(bo);
        ExcelUtil.exportExcel(list, "数据共享权限", PubDatasharesExtendVo.class, response);
    }

    /**
     * 获取数据共享权限详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:datasharesExtend:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<PubDatasharesExtendVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(pubDatasharesExtendService.queryById(pkid));
    }

    /**
     * 新增数据共享权限
     */
    @SaCheckPermission("system:datasharesExtend:add")
    @Log(title = "数据共享权限", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PubDatasharesExtendBo bo) {
        return toAjax(pubDatasharesExtendService.insertByBo(bo));
    }

    /**
     * 修改数据共享权限
     */
    @SaCheckPermission("system:datasharesExtend:edit")
    @Log(title = "数据共享权限", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PubDatasharesExtendBo bo) {
        return toAjax(pubDatasharesExtendService.updateByBo(bo));
    }

    /**
     * 删除数据共享权限
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:datasharesExtend:remove")
    @Log(title = "数据共享权限", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(pubDatasharesExtendService.deleteWithValidByIds(List.of(pkids), true));
    }

    /**
     * 查询单据是否可以编辑
     * @param param  请求参数
     * @return
     */
    @GetMapping("/checkedit")
    public R<Void> checkedit(JSONObject param) {

        return R.ok();
    }


}
