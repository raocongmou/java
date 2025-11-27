package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONUtil;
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
import org.dromara.system.domain.bo.FaFacrmCustomerBo;
import org.dromara.system.domain.bo.TransferBo;
import org.dromara.system.domain.vo.FaFacrmCustomerImportVo;
import org.dromara.system.domain.vo.FaFacrmCustomerVo;
import org.dromara.system.enums.IndustryEnum;
import org.dromara.system.enums.SourceEnum;
import org.dromara.system.service.IFaFacrmCustomerService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 客户
 * 前端访问路由地址为:/system/facrmCustomer
 *
 * @author LionLi
 * @date 2025-08-01
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/facrmCustomer")
public class FaFacrmCustomerController extends BaseController {

    private final IFaFacrmCustomerService faFacrmCustomerService;

    /**
     * 查询客户列表
     */
    //@SaCheckPermission("system:facrmCustomer:list")
    @GetMapping("/list")
    public TableDataInfo<FaFacrmCustomerVo> list(FaFacrmCustomerBo bo, PageQuery pageQuery) {
        return faFacrmCustomerService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出客户列表
     */
    //@SaCheckPermission("system:facrmCustomer:export")
    @Log(title = "客户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(FaFacrmCustomerBo bo, HttpServletResponse response) {
        List<FaFacrmCustomerImportVo> list = faFacrmCustomerService.queryList(bo);
        ExcelUtil.exportExcel(list, "客户", FaFacrmCustomerImportVo.class, response);
    }

    /**
     * 获取客户详细信息
     *
     * @param id 主键
     */
    //@SaCheckPermission(value = {"system:facrmCustomer:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{id}")
    public R<FaFacrmCustomerVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(faFacrmCustomerService.queryById(id));
    }

    /**
     * 新增客户
     */
    @SaCheckPermission("system:shkh:add")
    @Log(title = "客户", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody FaFacrmCustomerBo bo) {
        return toAjax(faFacrmCustomerService.insertByBo(bo));
    }

    /**
     * 修改客户
     */
    @SaCheckPermission("system:shkh:edit")
    @Log(title = "客户", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody FaFacrmCustomerBo bo) {
        faFacrmCustomerService.updateByBo(bo);
        return R.ok();
    }

    /**
     * 领取客户
     */
    @PutMapping("/draw")
    public R<Boolean> draw(@NotEmpty(message = "主键不能为空")
                         @RequestBody Long[] ids) {
        return R.ok(faFacrmCustomerService.draw(List.of(ids)));
    }

    /**
     * 删除客户
     *
     * @param
     */
    @SaCheckPermission("system:shkh:remove")
    @Log(title = "客户", businessType = BusinessType.DELETE)
    @DeleteMapping("/delete")
    public R<Void> remove(@RequestBody Map<String, List<Long>> map) {
        return toAjax(faFacrmCustomerService.deleteWithValidByIds(map.get("ids"), false));
    }

    /**
     * 获取导入模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        List<String> options = List.of("重点客户", "优质客户", "普通客户");
        List<String> options1 = IndustryEnum.getInfoList();
        List<String> options2 = List.of("贸易企业", "服务企业");
        List<String> options3 = SourceEnum.getInfoList();

        DropDownOptions dropDownOptions = new DropDownOptions(3, options);
        DropDownOptions dropDownOption1 = new DropDownOptions(4, options1);
        DropDownOptions dropDownOption2 = new DropDownOptions(5, options2);
        DropDownOptions dropDownOption3 = new DropDownOptions(6, options3);

        ExcelUtil.exportExcel(new ArrayList<>(), "用户数据", FaFacrmCustomerImportVo.class, response,
            List.of(dropDownOptions, dropDownOption1, dropDownOption2, dropDownOption3));
    }

    /**
     * 导入数据
     *
     * @param file 导入文件
     */
    @PostMapping(value = "/importData")
    public R<Void> importData(@RequestPart("file") MultipartFile file, @RequestParam String createUserId,
                              @RequestParam(required = false, defaultValue = "1") String flag) throws Exception {
        List<Long> ids = JSONUtil.toList(createUserId, Long.class);
        faFacrmCustomerService.importData(file, ids, flag);

        return R.ok();
    }

    /**
     * 转移客户
     */
    @PostMapping("/transfer")
    public R<Boolean> transfer(@RequestBody TransferBo bo) {
        return R.ok(faFacrmCustomerService.transfer(bo));
    }

    /**
     * 转为公海
     */
    @PostMapping("/high/seas")
    public R<Boolean> highSeas(@RequestBody Map<String, List<Long>> map) {
        return R.ok(faFacrmCustomerService.highSeas(map.get("ids")));
    }

    /**
     * 转化
     */
    @PostMapping("/conversion")
    public R<Boolean> conversion(@RequestBody Map<String, List<Long>> map) {
        return R.ok(faFacrmCustomerService.conversion(map.get("ids")));
    }
}
