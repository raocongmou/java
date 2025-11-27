package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.bean.BeanUtil;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.system.domain.vo.HhywImpcontractmVo;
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
import org.dromara.system.domain.vo.HhywImpcontactinfoVo;
import org.dromara.system.domain.bo.HhywImpcontactinfoBo;
import org.dromara.system.service.IHhywImpcontactinfoService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 联系信息明细
 * 前端访问路由地址为:/system/impcontactinfo
 *
 * @author Xsx
 * @date 2025-08-22
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/impcontactinfo")
public class HhywImpcontactinfoController extends BaseController {

    private final IHhywImpcontactinfoService hhywImpcontactinfoService;

    /**
     * 查询联系信息明细列表
     */
    @SaCheckPermission("system:impcontracts:list")
    @GetMapping("/list")
    public TableDataInfo<HhywImpcontactinfoVo> list(HhywImpcontactinfoBo bo, PageQuery pageQuery) {
        return hhywImpcontactinfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出联系信息明细列表
     */
    @SaCheckPermission("system:impcontracts:export")
    @Log(title = "联系信息明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywImpcontactinfoBo bo, HttpServletResponse response) {
        List<HhywImpcontactinfoVo> list = hhywImpcontactinfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "联系信息明细", HhywImpcontactinfoVo.class, response);
    }

    /**
     * 获取联系信息明细详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:impcontracts:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<HhywImpcontactinfoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
//        return R.ok(hhywImpcontactinfoService.queryById(pkid));
        HhywImpcontactinfoVo vo = hhywImpcontactinfoService.selectDetail(pkid); // 获取原始数据
        HhywImpcontactinfoVo bean = BeanUtil.toBean(vo, HhywImpcontactinfoVo.class);
        return R.ok(bean);
    }

    /**
     * 获取联系信息明细详细信息
     *
     * @param impordersid 主键
     */
    @SaCheckPermission(value = {"system:impcontracts:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getDetail/{impordersid}")
    public R<List<HhywImpcontactinfoVo>> getDetailByImpordersid(@NotNull(message = "主键不能为空")
                                                              @PathVariable Long impordersid) {
        List<HhywImpcontactinfoVo> vo = hhywImpcontactinfoService.getDetailByImpordersid(impordersid); // 获取原始数据
        return R.ok(vo);
    }

    /**
     * 新增联系信息明细
     */
    @SaCheckPermission("system:impcontracts:add")
    @Log(title = "联系信息明细", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody HhywImpcontactinfoBo bo) {
        return toAjax(hhywImpcontactinfoService.insertByBo(bo));
    }

    /**
     * 修改联系信息明细
     */
    @SaCheckPermission("system:impcontracts:edit")
    @Log(title = "联系信息明细", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody HhywImpcontactinfoBo bo) {
        return toAjax(hhywImpcontactinfoService.updateByBo(bo));
    }

    /**
     * 删除联系信息明细
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:impcontracts:remove")
    @Log(title = "联系信息明细", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(hhywImpcontactinfoService.deleteWithValidByIds(List.of(pkids), true));
    }
}
