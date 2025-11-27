package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.bo.PubDatasharegrpmBo;
import org.dromara.system.domain.vo.PubDatasharegrpmVo;
import org.dromara.system.service.IPubDatasharegrpmService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 共享组明细
 * 前端访问路由地址为:/system/datasharegrpm
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/datasharegrpm")
public class PubDatasharegrpmController extends BaseController {

    private final IPubDatasharegrpmService pubDatasharegrpmService;

    /**
     * 查询共享组明细列表
     */
    @SaCheckPermission("system:datasharegrpm:list")
    @GetMapping("/list")
    public TableDataInfo<PubDatasharegrpmVo> list(PubDatasharegrpmBo bo, PageQuery pageQuery) {
        return pubDatasharegrpmService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出共享组明细列表
     */
    @SaCheckPermission("system:datasharegrpm:export")
    @Log(title = "共享组明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PubDatasharegrpmBo bo, HttpServletResponse response) {
        List<PubDatasharegrpmVo> list = pubDatasharegrpmService.queryList(bo);
        ExcelUtil.exportExcel(list, "共享组明细", PubDatasharegrpmVo.class, response);
    }

    /**
     * 获取共享组明细详细信息
     *
     * @param sharegrpid 主键
     */
    @SaCheckPermission("system:datasharegrpm:query")
    @GetMapping("/{sharegrpid}")
    public R<PubDatasharegrpmVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long sharegrpid) {
        return R.ok(pubDatasharegrpmService.queryById(sharegrpid));
    }

    /**
     * 新增共享组明细
     */
    @SaCheckPermission("system:datasharegrpm:add")
    @Log(title = "共享组明细", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PubDatasharegrpmBo bo) {
        return toAjax(pubDatasharegrpmService.insertByBo(bo));
    }

    /**
     * 修改共享组明细
     */
    @SaCheckPermission("system:datasharegrpm:edit")
    @Log(title = "共享组明细", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PubDatasharegrpmBo bo) {
        return toAjax(pubDatasharegrpmService.updateByBo(bo));
    }

    /**
     * 删除共享组明细
     *
     * @param sharegrpids 主键串
     */
    @SaCheckPermission("system:datasharegrpm:remove")
    @Log(title = "共享组明细", businessType = BusinessType.DELETE)
    @DeleteMapping("/{sharegrpids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] sharegrpids) {
        return toAjax(pubDatasharegrpmService.deleteWithValidByIds(List.of(sharegrpids), true));
    }
}
