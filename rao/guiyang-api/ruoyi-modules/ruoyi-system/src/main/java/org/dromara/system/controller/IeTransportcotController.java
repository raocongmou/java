package org.dromara.system.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.map.MapUtil;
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
import org.dromara.system.domain.vo.IeTransportcotVo;
import org.dromara.system.domain.bo.IeTransportcotBo;
import org.dromara.system.service.IIeTransportcotService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 运输公司
 * 前端访问路由地址为:/system/TransportCoT
 *
 * @author Xsx
 * @date 2025-02-27
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/TransportCoT")
public class IeTransportcotController extends BaseController {

    private final IIeTransportcotService ieTransportcotService;

    /**
     * 查询运输公司列表
     */
    @SaCheckPermission(value = {"system:TransportCoT:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IeTransportcotVo> list(IeTransportcotBo bo, PageQuery pageQuery) {
        return ieTransportcotService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出运输公司列表
     */
    @SaCheckPermission("system:TransportCoT:export")
    @Log(title = "运输公司", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeTransportcotBo bo, HttpServletResponse response) {
        List<IeTransportcotVo> list = ieTransportcotService.queryList(bo);
        ExcelUtil.exportExcel(list, "运输公司", IeTransportcotVo.class, response);
    }

    /**
     * 获取运输公司详细信息
     *
     * @param TransCoNo 主键
     */
    @SaCheckPermission(value = {"system:TransportCoT:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{TransCoNo}")
    public R<IeTransportcotVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable String TransCoNo) {
        return R.ok(ieTransportcotService.queryById(TransCoNo));
    }

    /**
     * 新增运输公司
     */
    @SaCheckPermission("system:TransportCoT:add")
    @Log(title = "运输公司", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Map<String,Object>> add(@Validated(AddGroup.class) @RequestBody IeTransportcotBo bo) {
        HashMap<String, Object> res = MapUtil.newHashMap();
        res.put("transCoNo",ieTransportcotService.insertByBo(bo));
        return R.ok(res);
    }

    /**
     * 修改运输公司
     */
    @SaCheckPermission("system:TransportCoT:edit")
    @Log(title = "运输公司", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Map<String,Object>> edit(@Validated(EditGroup.class) @RequestBody IeTransportcotBo bo) {
        return R.ok(ieTransportcotService.updateByBo(bo));
    }

    /**
     * 删除运输公司
     *
     * @param TransCoNos 主键串
     */
    @SaCheckPermission("system:TransportCoT:remove")
    @Log(title = "运输公司", businessType = BusinessType.DELETE)
    @DeleteMapping("/{TransCoNos}")
    public R<Boolean> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] TransCoNos) {
        return R.ok("",ieTransportcotService.deleteWithValidByIds(List.of(TransCoNos), true));
    }
}
