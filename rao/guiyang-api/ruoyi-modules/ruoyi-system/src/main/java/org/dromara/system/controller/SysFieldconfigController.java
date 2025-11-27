package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.bo.SysFieldconfigBo;
import org.dromara.system.domain.vo.SysFieldconfigVo;
import org.dromara.system.service.ISysFieldconfigService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;

/**
 * 自定义列字段配置
 * 前端访问路由地址为:/system/fieldconfig
 *
 * @author Xsx
 * @date 2024-12-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/fieldconfig")
public class SysFieldconfigController extends BaseController {

    private final ISysFieldconfigService sysFieldconfigService;

    /**
     * 查询自定义列字段配置列表
     */
    @SaCheckPermission(value = {"system:fieldconfig:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<SysFieldconfigVo> list(SysFieldconfigBo bo, PageQuery pageQuery) {
        return sysFieldconfigService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出自定义列字段配置列表
     */
    @SaCheckPermission("system:fieldconfig:export")
    @Log(title = "自定义列字段配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SysFieldconfigBo bo, HttpServletResponse response) {
        List<SysFieldconfigVo> list = sysFieldconfigService.queryList(bo);
        ExcelUtil.exportExcel(list, "自定义列字段配置", SysFieldconfigVo.class, response);
    }

    /**
     * 获取自定义列字段配置详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission(value = {"system:fieldconfig:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{id}")
    public R<SysFieldconfigVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(sysFieldconfigService.queryById(id));
    }

    /**
     * 新增自定义列字段配置
     */
    @SaCheckPermission("system:fieldconfig:add")
    @Log(title = "自定义列字段配置", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@RequestBody JSONObject params) {
        //删除数据库
        sysFieldconfigService.deletecColumnConfig(LoginHelper.getLoginUser().getUserId(),params.getStr("storekey"));
        //保存到数据库
        SysFieldconfigBo sysFieldconfigBo = new SysFieldconfigBo();
        sysFieldconfigBo.setStorekey(params.getStr("storekey"));
        sysFieldconfigBo.setStoredata(params.getStr("storedata"));
        return toAjax(sysFieldconfigService.insertByBo(sysFieldconfigBo));
    }

    /**
     * 获取自定义列配置
     * @param params
     * @return
     */
    @SaCheckPermission(value = {"system:fieldconfig:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/getFieldconfig")
    public R<JSONObject> getFieldconfig(@RequestParam LinkedHashMap<String,String> params) {
        SysFieldconfigBo sysFieldconfigBo = new SysFieldconfigBo();
        sysFieldconfigBo.setStorekey(params.get("storekey"));
        sysFieldconfigBo.setCreateBy(LoginHelper.getLoginUser().getUserId());
        List<SysFieldconfigVo> sysFieldconfigVos = sysFieldconfigService.queryList(sysFieldconfigBo);
        JSONObject parseObj = null;
        if (CollectionUtil.isNotEmpty(sysFieldconfigVos)) {
            parseObj = JSONUtil.parseObj(sysFieldconfigVos.get(0));
        }
        return R.ok(parseObj);
    }


    /**
     * 修改自定义列字段配置
     */
    @SaCheckPermission("system:fieldconfig:edit")
    @Log(title = "自定义列字段配置", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SysFieldconfigBo bo) {
        return toAjax(sysFieldconfigService.updateByBo(bo));
    }

    /**
     * 删除自定义列字段配置
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:fieldconfig:remove")
    @Log(title = "自定义列字段配置", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(sysFieldconfigService.deleteWithValidByIds(List.of(ids), true));
    }






}
