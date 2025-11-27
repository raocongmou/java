package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.system.domain.vo.HhywImpcontactinfoVo;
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
import org.dromara.system.domain.vo.HhywEmpcontactinfoVo;
import org.dromara.system.domain.bo.HhywEmpcontactinfoBo;
import org.dromara.system.service.IHhywEmpcontactinfoService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 联系信息
 * 前端访问路由地址为:/system/empcontactinfo
 *
 * @author Xsx
 * @date 2025-11-11
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/empcontactinfo")
public class HhywEmpcontactinfoController extends BaseController {

    private final IHhywEmpcontactinfoService hhywEmpcontactinfoService;

    /**
     * 查询联系信息列表
     */
    @SaCheckPermission("system:empcontractsaccept:list")
    @GetMapping("/list")
    public TableDataInfo<HhywEmpcontactinfoVo> list(HhywEmpcontactinfoBo bo, PageQuery pageQuery) {
        return hhywEmpcontactinfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出联系信息列表
     */
    @SaCheckPermission("system:empcontractsaccept:export")
    @Log(title = "联系信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywEmpcontactinfoBo bo, HttpServletResponse response) {
        List<HhywEmpcontactinfoVo> list = hhywEmpcontactinfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "联系信息", HhywEmpcontactinfoVo.class, response);
    }


    /**
     * 获取联系信息明细详细信息
     *
     * @param empordersid 主键
     */
    @SaCheckPermission(value = {"system:empcontractsaccept:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getDetail/{empordersid}")
    public R<List<HhywEmpcontactinfoVo>> getDetailByImpordersid(@NotNull(message = "主键不能为空")
                                                                @PathVariable Long empordersid) {
        List<HhywEmpcontactinfoVo> vo = hhywEmpcontactinfoService.getDetailByImpordersid(empordersid); // 获取原始数据
        return R.ok(vo);
    }
    /**
     * 获取联系信息详细信息
     *
     * @param pkId 主键
     */
    @SaCheckPermission(value = {"system:empcontractsaccept:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkId}")
    public R<HhywEmpcontactinfoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkId) {
        return R.ok(hhywEmpcontactinfoService.queryById(pkId));
    }

    /**
     * 新增联系信息
     */
    @SaCheckPermission("system:empcontractsaccept:add")
    @Log(title = "联系信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody HhywEmpcontactinfoBo bo) {
        return toAjax(hhywEmpcontactinfoService.insertByBo(bo));
    }

    /**
     * 修改联系信息
     */
    @SaCheckPermission("system:empcontractsaccept:edit")
    @Log(title = "联系信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody HhywEmpcontactinfoBo bo) {
        return toAjax(hhywEmpcontactinfoService.updateByBo(bo));
    }

    /**
     * 删除联系信息
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:empcontractsaccept:remove")
    @Log(title = "联系信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(hhywEmpcontactinfoService.deleteWithValidByIds(List.of(pkids), true));
    }
}
