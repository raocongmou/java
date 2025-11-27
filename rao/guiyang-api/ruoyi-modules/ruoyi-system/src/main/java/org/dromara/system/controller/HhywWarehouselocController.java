package org.dromara.system.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONObject;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.system.domain.bo.HhywWarehouselocBo;
import org.dromara.system.domain.vo.HhywProtocollocVo;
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
import org.dromara.system.domain.vo.HhywWarehouselocVo;
import org.dromara.system.domain.bo.HhywWarehouselocBo;
import org.dromara.system.service.IHhywWarehouselocService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 仓库主表
 * 前端访问路由地址为:/system/warehouseloc
 *
 * @author Xsx
 * @date 2025-09-02
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/warehouseloc")
public class HhywWarehouselocController extends BaseController {

    private final IHhywWarehouselocService hhywWarehouselocService;

    /**
     * 查询仓库主表列表
     */
    @SaCheckPermission("system:warehouseloc:list")
    @GetMapping("/list")
    public TableDataInfo<HhywWarehouselocVo> list(HhywWarehouselocBo bo, PageQuery pageQuery) {
        return hhywWarehouselocService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出仓库主表列表
     */
    @SaCheckPermission("system:warehouseloc:export")
    @Log(title = "仓库主表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywWarehouselocBo bo, HttpServletResponse response) {
        List<HhywWarehouselocVo> list = hhywWarehouselocService.queryList(bo);
        ExcelUtil.exportExcel(list, "仓库主表", HhywWarehouselocVo.class, response);
    }

    /**
     * 获取仓库主表详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:warehouseloc:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<Map> getInfo(@NotNull(message = "主键不能为空")
                          @PathVariable Long pkid) {
        HhywWarehouselocVo vo = hhywWarehouselocService.selectDetail(pkid); // 获取原始数据
        Map<String, Object> result = new HashMap<>();
        result.put("HhywWarehouseloc", vo); // 包装成新的结构
        return R.ok(result);
    }

    /**
     * 新增仓库主表
     */
    @SaCheckPermission("system:warehouseloc:add")
    @Log(title = "仓库主表", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<HhywWarehouselocVo> add(@RequestBody JSONObject param) {
        HhywWarehouselocBo hBo = hhywWarehouselocService.add(param,true);
        HhywWarehouselocVo hVo = BeanUtil.toBean(hBo, HhywWarehouselocVo.class);
        hVo.setPkid(hBo.getPkid());
        hVo.setWarelocno(hBo.getWarelocno());
        return R.ok(hVo);
    }



    /**
     * 修改仓库主表
     */
    @SaCheckPermission("system:warehouseloc:edit")
    @Log(title = "仓库主表", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<HhywWarehouselocVo> edit(@RequestBody JSONObject param) {
        int edit = hhywWarehouselocService.edit(param);
        HhywWarehouselocBo hBo = BeanUtil.toBean(param.get("HhywWarehouseloc"), HhywWarehouselocBo.class);
        HhywWarehouselocVo hVo = new HhywWarehouselocVo();
        hVo.setPkid(hBo.getPkid());
        hVo.setWarelocno(hBo.getWarelocno());
        return R.ok(hVo);
    }

    /**
     * 删除仓库主表
     *
     * @param pkids 主键串
     */
    @SaCheckPermission("system:warehouseloc:remove")
    @Log(title = "仓库主表", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pkids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] pkids) {
        return toAjax(hhywWarehouselocService.deleteWithValidByIds(List.of(pkids), true));
    }
}
