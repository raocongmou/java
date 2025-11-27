package org.dromara.system.controller;

import java.util.HashMap;
import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.bo.SysMenuBo;
import org.dromara.system.domain.vo.SysMenuVo;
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
import org.dromara.system.domain.vo.SysMenuCustomVo;
import org.dromara.system.domain.bo.SysMenuCustomBo;
import org.dromara.system.service.ISysMenuCustomService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 常用菜单
 * 前端访问路由地址为:/system/menuCustom
 *
 * @author xsx
 * @date 2024-12-11
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/menuCustom")
public class SysMenuCustomController extends BaseController {

    private final ISysMenuCustomService sysMenuCustomService;

    /**
     * 查询常用菜单列表
     */
    @SaCheckPermission(value = {"system:menuCustom:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<SysMenuCustomVo> list(SysMenuCustomBo bo, PageQuery pageQuery) {
        return sysMenuCustomService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出常用菜单列表
     */
    @SaCheckPermission("system:menuCustom:export")
    @Log(title = "常用菜单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SysMenuCustomBo bo, HttpServletResponse response) {
        List<SysMenuCustomVo> list = sysMenuCustomService.queryList(bo);
        ExcelUtil.exportExcel(list, "常用菜单", SysMenuCustomVo.class, response);
    }

    /**
     * 获取常用菜单详细信息
     *
     * @param mcid 主键
     */
    @SaCheckPermission(value = {"system:menuCustom:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{mcid}")
    public R<SysMenuCustomVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long mcid) {
        return R.ok(sysMenuCustomService.queryById(mcid));
    }

    /**
     * 新增常用菜单
     */
    @SaCheckPermission("system:menuCustom:add")
    @Log(title = "常用菜单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SysMenuCustomBo bo) {
        return toAjax(sysMenuCustomService.insertByBo(bo));
    }

    /**
     * 批量新增常用菜单
     */
    @SaCheckPermission("system:menuCustom:add")
    @Log(title = "批量新增常用菜单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/insertByIds")
    public R<Void> insertByIds(@Validated({AddGroup.class,EditGroup.class}) @RequestBody JSONObject bo) {
        return toAjax(sysMenuCustomService.insertByIds(bo));
    }

    /**
     * 修改常用菜单
     */
    @SaCheckPermission("system:menuCustom:edit")
    @Log(title = "常用菜单", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SysMenuCustomBo bo) {
        return toAjax(sysMenuCustomService.updateByBo(bo));
    }

    /**
     * 删除常用菜单
     *
     * @param mcids 主键串
     */
    @SaCheckPermission("system:menuCustom:remove")
    @Log(title = "常用菜单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{mcids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] mcids) {
        return toAjax(sysMenuCustomService.deleteWithValidByIds(List.of(mcids), true));
    }


    /**
     * 获取菜单下拉树列表
     * liebia
     */
    @SaCheckPermission(value = {"system:menuCustom:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/treeselect")
    public R<JSONObject> treeselect(SysMenuBo menu) {
        //获取当前用户有权限的菜单
        List<SysMenuVo> menus = sysMenuCustomService.selectMenuList(menu, LoginHelper.getUserId());
        //获取当前用户的常用菜单列表
        SysMenuCustomBo sysMenuCustomBo = new SysMenuCustomBo();
        sysMenuCustomBo.setCreateBy(LoginHelper.getUserId());
        List<SysMenuCustomVo> mymenus = sysMenuCustomService.queryList(sysMenuCustomBo);
        List<Object> menuIds = CollUtil.getFieldValues(mymenus, "menuId");
        HashMap<String,Object> listre = new HashMap<>();
        listre.put("menus",menus);
        listre.put("menuIds",menuIds);
        JSONObject parseObj = JSONUtil.parseObj(listre);
        return R.ok(parseObj);
    }


}
