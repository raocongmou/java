package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import com.alibaba.fastjson.JSONObject;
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
import org.dromara.system.domain.vo.HhywRecpayregistmVo;
import org.dromara.system.domain.bo.HhywRecpayregistmBo;
import org.dromara.system.service.IHhywRecpayregistmService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 收款登记明细
 * 前端访问路由地址为:/system/recpayregistm
 *
 * @author Xsx
 * @date 2025-08-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/recpayregistm")
public class HhywRecpayregistmController extends BaseController {

    private final IHhywRecpayregistmService hhywRecpayregistmService;

    /**
     * 查询收款登记明细列表
     */
    @SaCheckPermission("system:recpayregists:list")
    @GetMapping("/list")
    public TableDataInfo<HhywRecpayregistmVo> list(HhywRecpayregistmBo bo, PageQuery pageQuery) {
        return hhywRecpayregistmService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出收款登记明细列表
     */
    @SaCheckPermission("system:recpayregists:export")
    @Log(title = "收款登记明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywRecpayregistmBo bo, HttpServletResponse response) {
        List<HhywRecpayregistmVo> list = hhywRecpayregistmService.queryList(bo);
        ExcelUtil.exportExcel(list, "收款登记明细", HhywRecpayregistmVo.class, response);
    }

    /**
     * 获取收款登记明细详细信息
     *
     * @param recmid 主键
     */
    @SaCheckPermission(value = {"system:recpayregists:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{recmid}")
    public R<HhywRecpayregistmVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long recmid) {
        return R.ok(hhywRecpayregistmService.queryById(recmid));
    }

    /**
     * 新增收款登记明细
     */
    @SaCheckPermission("system:recpayregists:add")
    @Log(title = "收款登记明细", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<HhywRecpayregistmVo> add(@Validated(AddGroup.class) @RequestBody HhywRecpayregistmBo bo) {
        HhywRecpayregistmVo vo = hhywRecpayregistmService.insertByBo(bo);
        return R.ok(vo);
    }

    /**
     * 修改收款登记明细
     */
    @SaCheckPermission("system:recpayregists:edit")
    @Log(title = "收款登记明细", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit( @Validated(EditGroup.class) @RequestBody HhywRecpayregistmBo bo) {
//        return toAjax(hhywRecpayregistmService.updateByBo(bo));
        boolean result = hhywRecpayregistmService.updateByBo(bo);
        return toAjax(result);
    }

    /**
     * 删除收款登记明细
     *
     * @param recmids 主键串
     */
    @SaCheckPermission("system:recpayregists:remove")
    @Log(title = "收款登记明细", businessType = BusinessType.DELETE)
    @DeleteMapping("/{recmids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] recmids) {
        return toAjax(hhywRecpayregistmService.deleteOnlyChildrenByIds(List.of(recmids)));
    }
}
