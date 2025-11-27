package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.date.DateUtil;
import cn.hutool.json.JSONObject;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.satoken.utils.LoginHelper;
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
import org.dromara.system.domain.vo.IeCustomerpdtVo;
import org.dromara.system.domain.bo.IeCustomerpdtBo;
import org.dromara.system.service.IIeCustomerpdtService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 商品准入
 * 前端访问路由地址为:/system/customerpdt
 *
 * @author Xsx
 * @date 2025-08-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/customerpdt")
public class IeCustomerpdtController extends BaseController {

    private final IIeCustomerpdtService ieCustomerpdtService;

    /**
     * 查询商品准入列表
     */
    @SaCheckPermission(value = {"system:customerpdt:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeCustomerpdtVo> list(IeCustomerpdtBo bo, PageQuery pageQuery) {
        return ieCustomerpdtService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出商品准入列表
     */
    @SaCheckPermission("system:customerpdt:export")
    @Log(title = "商品准入", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeCustomerpdtBo bo, HttpServletResponse response) {
        List<IeCustomerpdtVo> list = ieCustomerpdtService.queryList(bo);
        ExcelUtil.exportExcel(list, "商品准入", IeCustomerpdtVo.class, response);
    }

    /**
     * 获取商品准入详细信息
     *
     * @param pkid 主键
     */
    @SaCheckPermission(value = {"system:customerpdt:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{pkid}")
    public R<IeCustomerpdtVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long pkid) {
        return R.ok(ieCustomerpdtService.queryById(pkid));
    }

    /**
     * 新增商品准入
     */
    @SaCheckPermission("system:customerpdt:add")
    @Log(title = "商品准入", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<IeCustomerpdtBo> add(@Validated(AddGroup.class) @RequestBody IeCustomerpdtBo bo) {
        Long employeeid = LoginHelper.getLoginUser().getEmployeeid();
        bo.setCustid(employeeid);
        bo.setCreatetime(DateUtil.date());
        bo.setShouliStatus("N");
        bo.setTijiaoStatus("N");
        ieCustomerpdtService.insertByBo(bo);
        return R.ok(bo);
    }

    /**
     * 修改商品准入
     */
    @SaCheckPermission("system:customerpdt:edit")
    @Log(title = "商品准入", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<IeCustomerpdtBo> edit(@Validated(EditGroup.class) @RequestBody IeCustomerpdtBo bo) {
        ieCustomerpdtService.updateByBo(bo);
        return R.ok(bo);
    }

    /**
     * 删除商品准入
     *
     * @param custids 主键串
     */
    @SaCheckPermission("system:customerpdt:remove")
    @Log(title = "商品准入", businessType = BusinessType.DELETE)
    @DeleteMapping("/{custids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] custids) {
        return toAjax(ieCustomerpdtService.deleteWithValidByIds(List.of(custids), true));
    }


    /**
     * 提交审核
     */
    @SaCheckPermission("system:customerpdt:tijiao")
    @PostMapping("/tijiaoshenhe")
    public R<Void> tijiaoshenhe(@RequestBody JSONObject param) {
        ieCustomerpdtService.tijiaoshenhe(param);
        return toAjax(1);
    }

    /**
     * 通过审批
     */
    @SaCheckPermission("system:customerpdt:audit")
    @PostMapping("/passshenpi")
    public R<Void> passshenpi(@RequestBody JSONObject param) {
        ieCustomerpdtService.passshenpi(param);
        return toAjax(1);
    }

    /**
     * 退回和不予受理按钮
     */
    @SaCheckPermission("system:invpending:audit")
    @PostMapping("/denyinvo")
    public R<String> denyinvo(@RequestBody JSONObject param) {
        String denymsg = ieCustomerpdtService.denyinvo(param);
        return R.ok(denymsg);
    }


}
