package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaMode;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.core.DropDownOptions;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.bo.FumianqingdanBo;
import org.dromara.system.domain.vo.FumianqingdanVo;
import org.dromara.system.enums.QiYeTypeEnum;
import org.dromara.system.enums.ZiZhiEnum;
import org.dromara.system.service.IFumianqingdanService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * 负面清单
 * 前端访问路由地址为:/system/Fumianqingdan
 *
 * @author Xsx
 * @date 2025-07-28
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/Fumianqingdan")
public class FumianqingdanController extends BaseController {

    private final IFumianqingdanService fumianqingdanService;

    /**
     * 查询负面清单列表
     */
    @SaCheckPermission(value = {"system:Fumianqingdan:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<FumianqingdanVo> list(FumianqingdanBo bo, PageQuery pageQuery) {
        return fumianqingdanService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出负面清单列表
     */
    @SaCheckPermission("system:Fumianqingdan:export")
    @Log(title = "负面清单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(FumianqingdanBo bo, HttpServletResponse response) {
        List<FumianqingdanVo> list = fumianqingdanService.queryList(bo);
        ExcelUtil.exportExcel(list, "负面清单", FumianqingdanVo.class, response);
    }

    /**
     * 获取负面清单详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission(value = {"system:Fumianqingdan:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{id}")
    public R<FumianqingdanVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(fumianqingdanService.queryById(id));
    }

    /**
     * 新增负面清单
     */
    @SaCheckPermission("system:Fumianqingdan:add")
    @Log(title = "负面清单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody FumianqingdanBo bo) {
        return toAjax(fumianqingdanService.insertByBo(bo));
    }

    /**
     * 修改负面清单
     */
    @SaCheckPermission("system:Fumianqingdan:edit")
    @Log(title = "负面清单", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody FumianqingdanBo bo) {
        return toAjax(fumianqingdanService.updateByBo(bo));
    }

    /**
     * 删除负面清单
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:Fumianqingdan:remove")
    @Log(title = "负面清单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(fumianqingdanService.deleteWithValidByIds(List.of(ids), true));
    }

    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        List<String> qiyetypeList = QiYeTypeEnum.getTextList();
        List<String> zizhiList = ZiZhiEnum.getTextList();
        List<String> chufaList = List.of("有", "无");
        List<String> nslevelList = List.of("A","B","C","D");

        DropDownOptions dropDownOptions = new DropDownOptions(4, qiyetypeList);
        DropDownOptions dropDownOptions1 = new DropDownOptions(5, zizhiList);
        DropDownOptions dropDownOptions2 = new DropDownOptions(6, chufaList);
        DropDownOptions dropDownOptions3 = new DropDownOptions(7, nslevelList);

        ExcelUtil.exportExcel(new ArrayList<>(), "负面清单模板", FumianqingdanVo.class, response,
            List.of(dropDownOptions, dropDownOptions1, dropDownOptions2, dropDownOptions3));
    }

    /**
     * 导入数据
     *
     * @param file          导入文件
     */
    @PostMapping(value = "/importData")
    public R<Void> importData(@RequestPart("file") MultipartFile file) throws IOException {
        fumianqingdanService.importData(file);
        return R.ok();
    }
}
