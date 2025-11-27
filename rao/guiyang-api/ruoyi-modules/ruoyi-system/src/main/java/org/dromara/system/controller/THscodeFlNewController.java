package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.system.domain.THscodeFlNew;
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
import org.dromara.system.domain.vo.THscodeFlNewVo;
import org.dromara.system.domain.bo.THscodeFlNewBo;
import org.dromara.system.service.ITHscodeFlNewService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 商品大类
 * 前端访问路由地址为:/system/hscodeFlNew
 *
 * @author Xsx
 * @date 2025-01-25
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/hscodeFlNew")
public class THscodeFlNewController extends BaseController {

    private final ITHscodeFlNewService tHscodeFlNewService;

    /**
     * 查询商品大类列表
     */
    @SaCheckPermission(value = {"system:hscodeFlNew:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<THscodeFlNewVo> list(THscodeFlNewBo bo, PageQuery pageQuery) {
        return tHscodeFlNewService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询商品大类列表 ,只返回type和code两列数据，去重
     */
    @SaCheckPermission(value = {"system:hscodeFlNew:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/listonlycode")
    public TableDataInfo<THscodeFlNewVo> listonlycode(THscodeFlNewBo bo, PageQuery pageQuery) {
        return tHscodeFlNewService.queryPageListonlycode(bo, pageQuery);
    }


    /**
     * 导出商品大类列表
     */
    @SaCheckPermission("system:hscodeFlNew:export")
    @Log(title = "商品大类", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(THscodeFlNewBo bo, HttpServletResponse response) {
        List<THscodeFlNewVo> list = tHscodeFlNewService.queryList(bo);
        ExcelUtil.exportExcel(list, "商品大类", THscodeFlNewVo.class, response);
    }

    /**
     * 获取商品大类详细信息
     *
     * @param type 主键
     */
    @SaCheckPermission(value = {"system:hscodeFlNew:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{type}")
    public R<THscodeFlNewVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable String type) {



        return R.ok(tHscodeFlNewService.queryById(type));
    }

    /**
     * 通过海关编码获取大类信息
     * @param hscode
     * @return
     */
    @SaCheckPermission(value = {"system:hscodeFlNew:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/dalei")
    public R<THscodeFlNewVo> dalei(@NotNull(message = "编码不能为空")
                                     @RequestParam("hscode") String hscode) {

        QueryWrapper<THscodeFlNew> wq = new QueryWrapper<>();
        wq.eq("hscode", hscode);
        THscodeFlNewVo one = BeanUtil.toBean(Db.getOne(wq),THscodeFlNewVo.class);
        return R.ok(one);
    }



    /**
     * 新增商品大类
     */
    @SaCheckPermission("system:hscodeFlNew:add")
    @Log(title = "商品大类", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody THscodeFlNewBo bo) {
        return toAjax(tHscodeFlNewService.insertByBo(bo));
    }

    /**
     * 修改商品大类
     */
    @SaCheckPermission("system:hscodeFlNew:edit")
    @Log(title = "商品大类", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody THscodeFlNewBo bo) {
        return toAjax(tHscodeFlNewService.updateByBo(bo));
    }

    /**
     * 删除商品大类
     *
     * @param types 主键串
     */
    @SaCheckPermission("system:hscodeFlNew:remove")
    @Log(title = "商品大类", businessType = BusinessType.DELETE)
    @DeleteMapping("/{types}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] types) {
        return toAjax(tHscodeFlNewService.deleteWithValidByIds(List.of(types), true));
    }
}
