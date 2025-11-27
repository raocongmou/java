package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.Console;
import cn.hutool.core.lang.Dict;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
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
import org.dromara.system.domain.IeConsignJzdetail;
import org.dromara.system.domain.VEmp;
import org.dromara.system.domain.bo.IaEmployeexBo;
import org.dromara.system.domain.excelvo.WeiTuoFangExcelVo;
import org.dromara.system.domain.vo.IaEmployeexVo;
import org.dromara.system.service.IIaEmployeexService;
import org.dromara.system.service.IIeJiesuanSService;
import org.dromara.system.service.IIeTable3xService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 委托方相关
 * 前端访问路由地址为:/system/WeiTuoFang
 *
 * @author Xsx
 * @date 2025-01-25
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/WeiTuoFang")
public class WeiTuoFangController extends BaseController {

    private final IIaEmployeexService iaEmployeexService;
    private final IIeTable3xService ieTable3xService;
    private final IIeJiesuanSService ieJiesuanSService;

    /**
     * 查询委托方列表  所有
     * @param bo
     * @param pageQuery
     * @return
     */
    @SaCheckPermission("system:WeiTuoFang:list")
    @GetMapping("/list")
    public TableDataInfo<Dict> list(VEmp bo, PageQuery pageQuery){
        TableDataInfo<Dict> weiTuoFangList = iaEmployeexService.getWeiTuoFangList(bo, pageQuery, 1);
        return weiTuoFangList;
    }

    /**
     * 查询委托方列表  结算员
     */
    @SaCheckPermission("system:WeiTuoFang:listbyjs")
    @GetMapping("/listbyjs")
    public TableDataInfo<Dict> listbyjs(VEmp bo, PageQuery pageQuery) {
        TableDataInfo<Dict> weiTuoFangList = iaEmployeexService.getWeiTuoFangList(bo, pageQuery, 0);
        return weiTuoFangList;
    }

    /**
     * 查询结转记录
     */
    @SaCheckPermission("system:WeiTuoFang:listjiezhuan")
    @GetMapping("/listjiezhuan")
    public TableDataInfo<IeConsignJzdetail> getkehu(VEmp bo, PageQuery pageQuery) {
        Page<IeConsignJzdetail> data = iaEmployeexService.getJiezhuan(bo, pageQuery);

        return TableDataInfo.build(data);
    }







    /**
     * 导出委托方列表
     */
    @SaCheckPermission("system:WeiTuoFang:export")
    @Log(title = "委托方", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(VEmp bo, HttpServletResponse response) {
        List<WeiTuoFangExcelVo> weiTuoFangList = iaEmployeexService.exportWeiTuoFangList(bo, 1);
        Map<String, Object> multiListMap = new HashMap<>();
        multiListMap.put("wtf", weiTuoFangList);
        ExcelUtil.exportTemplateMultiList(multiListMap, "导出合作方列表.xlsx", "template/合作方导出.xlsx", response);
    }

    /**
     * 导出委托方列表  结算员
     */
    @SaCheckPermission("system:WeiTuoFang:exportjs")
    @Log(title = "委托方", businessType = BusinessType.EXPORT)
    @PostMapping("/exportjs")
    public void exportjs(VEmp bo, HttpServletResponse response) {
        List<WeiTuoFangExcelVo> weiTuoFangList = iaEmployeexService.exportWeiTuoFangList(bo, 0);
        //用easyexcel模板导出
        Map<String, Object> multiListMap = new HashMap<>();
        multiListMap.put("wtf", weiTuoFangList);
        ExcelUtil.exportTemplateMultiList(multiListMap, "导出合作方列表.xlsx", "template/合作方导出.xlsx", response);

    }

    /**
     * 获取委托方详细信息
     *
     * @param EmployeeID 主键
     */
    @SaCheckPermission(value = {"system:WeiTuoFang:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{EmployeeID}")
    public R<IaEmployeexVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long EmployeeID) {
        return R.ok(iaEmployeexService.queryById(EmployeeID));
    }

    /**
     * 新增委托方
     */
    @SaCheckPermission("system:WeiTuoFang:add")
    @Log(title = "委托方", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody IaEmployeexBo bo) {
        return toAjax(iaEmployeexService.insertByBo(bo));
    }

    /**
     * 修改委托方
     */
    @SaCheckPermission("system:WeiTuoFang:edit")
    @Log(title = "委托方", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IaEmployeexBo bo) {
//        return toAjax(iaEmployeexService.updateByBo(bo));
        return toAjax(1);
    }

    /**
     * 删除委托方
     *
     * @param EmployeeIDs 主键串
     */
    @SaCheckPermission("system:WeiTuoFang:remove")
    @Log(title = "委托方", businessType = BusinessType.DELETE)
    @DeleteMapping("/{EmployeeIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] EmployeeIDs) {
//        return toAjax(iaEmployeexService.deleteWithValidByIds(List.of(EmployeeIDs), true));
        return toAjax(1);
    }
}
