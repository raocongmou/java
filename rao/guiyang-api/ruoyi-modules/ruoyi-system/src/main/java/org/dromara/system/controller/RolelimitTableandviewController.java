package org.dromara.system.controller;

import java.util.HashMap;
import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.lang.Dict;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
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
import org.dromara.system.domain.vo.RolelimitTableandviewVo;
import org.dromara.system.domain.bo.RolelimitTableandviewBo;
import org.dromara.system.service.IRolelimitTableandviewService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 角色数据权限信息
 * 前端访问路由地址为:/system/tableandview
 *
 * @author Xsx
 * @date 2024-12-16
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/tableandview")
public class RolelimitTableandviewController extends BaseController {

    private final IRolelimitTableandviewService rolelimitTableandviewService;

    /**
     * 查询角色数据权限信息列表
     */
    @SaCheckPermission(value = {"system:tableandview:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<RolelimitTableandviewVo> list(RolelimitTableandviewBo bo, PageQuery pageQuery) {
        return rolelimitTableandviewService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出角色数据权限信息列表
     */
    @SaCheckPermission("system:tableandview:export")
    @Log(title = "角色数据权限信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(RolelimitTableandviewBo bo, HttpServletResponse response) {
        List<RolelimitTableandviewVo> list = rolelimitTableandviewService.queryList(bo);
        ExcelUtil.exportExcel(list, "角色数据权限信息", RolelimitTableandviewVo.class, response);
    }

    /**
     * 获取角色数据权限信息详细信息
     *
     * @param roletableId 主键
     */
    @SaCheckPermission(value = {"system:tableandview:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{roletableId}")
    public R<HashMap<String, Object>> getInfo(@NotNull(message = "主键不能为空")
                                              @PathVariable Long roletableId) {


        return R.ok(rolelimitTableandviewService.queryById(roletableId));
    }

    /**
     * 新增角色数据权限信息
     */
    @SaCheckPermission("system:tableandview:add")
    @Log(title = "角色数据权限信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody HashMap<String,Object> param) {

        Boolean re = rolelimitTableandviewService.insertTableandview(param, String.valueOf(param.get("dataName")));

//        return toAjax(rolelimitTableandviewService.insertByBo(bo));
        return toAjax(re);
    }

    /**
     * 修改角色数据权限信息
     */
    @SaCheckPermission("system:tableandview:edit")
    @Log(title = "角色数据权限信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody RolelimitTableandviewBo bo) {
        return toAjax(rolelimitTableandviewService.updateByBo(bo));
    }

    /**
     * 删除角色数据权限信息
     *
     * @param roletableIds 主键串
     */
    @SaCheckPermission("system:tableandview:remove")
    @Log(title = "角色数据权限信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{roletableIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] roletableIds) {
        return toAjax(rolelimitTableandviewService.deleteWithValidByIds(List.of(roletableIds), true));
    }

//
//    /**
//     * 获取表或视图的列表
//     *
//     * @param roletableId 主键
//     */
//    @SaCheckPermission(value = {"system:tableandview:query","system:basic:query"}, mode = SaMode.OR)
//    @GetMapping("/getTorV")
//    public R<HashMap<String, Object>> getTorV(@PathVariable Long roletableId) {
//
//        return R.ok(rolelimitTableandviewService.queryById(roletableId));
//    }



    /**
     * 查询数据库表或着视图（角色权限页面使用）
     * @param genTable  存储表或视图的查询内容
     * @param pageQuery 分页信息
     * @return
     */
    @SaCheckPermission("tool:gen:list")
    @GetMapping("/getroledblist")
    public R<IPage<Dict>> getroledblist(PageQuery pageQuery, String dataName, @RequestParam HashMap<String,Object> genTable) {
        Dict parse = Dict.parse(genTable);
        return R.ok(rolelimitTableandviewService.selectPageDbListForRole(pageQuery,dataName,parse));
    }





    /**
     * 导入表或视图结构（保存）
     *  table  表名
     *  type 表还是视图  view 视图 table 表
     *  dataName 数据源
     * @return
     */
    @SaCheckPermission("system:tableandview:add")
    @Log(title = "添加导入权限信息", businessType = BusinessType.IMPORT)
    @RepeatSubmit()
    @PostMapping("/importFieldsInfo")
    public R<Void> importFieldsInfo(@RequestBody JSONObject jsonObject) {
//        String[] tableNames = Convert.toStrArray(tables);
        // 查询表信息
//        List<Dict> tableList = rolelimitTableandviewService.selectDbTableListByNames(table, type, dataName);
        rolelimitTableandviewService.importcolumn(jsonObject.getStr("table"), jsonObject.getStr("type"),jsonObject.getStr("dataName"));
        return R.ok();
    }
}
