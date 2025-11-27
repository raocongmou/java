package org.dromara.system.controller;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.apache.dubbo.common.utils.Page;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.system.domain.HhywFinancesummary;
import org.dromara.system.mapper.HhywFinancesummaryMapper;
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
import org.dromara.system.domain.vo.HhywFinancesummaryVo;
import org.dromara.system.domain.bo.HhywFinancesummaryBo;
import org.dromara.system.service.IHhywFinancesummaryService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 进口资金台账
 * 前端访问路由地址为:/system/financesummary
 *
 * @author Xsx
 * @date 2025-11-10
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/financesummary")
public class HhywFinancesummaryController extends BaseController {

    private final IHhywFinancesummaryService hhywFinancesummaryService;
    private final HhywFinancesummaryMapper baseMapper;

    /**
     * 查询进口资金台账列表
     */
    @SaCheckPermission("system:financesummary:list")
    @GetMapping("/list")
    public TableDataInfo<HhywFinancesummaryVo> list(HhywFinancesummaryBo bo, PageQuery pageQuery) {
        return hhywFinancesummaryService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出进口资金台账列表
     */
    @SaCheckPermission("system:financesummary:export")
    @Log(title = "进口资金台账", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HhywFinancesummaryBo bo, HttpServletResponse response) {
        hhywFinancesummaryService.exportExcel(bo, response);

    }

    /**
     * 获取进口资金台账详细信息
     *
     * @param employeeId 主键
     */


    @SaCheckPermission("system:financesummary:query")
    @GetMapping("/{employeeId}")
    public  TableDataInfo<HhywFinancesummaryVo> getInfo(@NotNull(message = "主键不能为空")
                                                            @PathVariable Long employeeId, PageQuery pageQuery) {
        return hhywFinancesummaryService.queryById( pageQuery,employeeId);
    }

    /**
     * 新增进口资金台账
     */
    @SaCheckPermission("system:financesummary:add")
    @Log(title = "进口资金台账", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody HhywFinancesummaryBo bo) {
        return toAjax(hhywFinancesummaryService.insertByBo(bo));
    }

    /**
     * 修改进口资金台账
     */
    @SaCheckPermission("system:financesummary:edit")
    @Log(title = "进口资金台账", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody HhywFinancesummaryBo bo) {
        return toAjax(hhywFinancesummaryService.updateByBo(bo));
    }

    /**
     * 删除进口资金台账
     *
     * @param rowNumbers 主键串
     */
    @SaCheckPermission("system:financesummary:remove")
    @Log(title = "进口资金台账", businessType = BusinessType.DELETE)
    @DeleteMapping("/{rowNumbers}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] rowNumbers) {
        return toAjax(hhywFinancesummaryService.deleteWithValidByIds(List.of(rowNumbers), true));
    }

    /**
     * 详情获取合作方名称余额
     * @param employeeId
     * @return
     */
    @GetMapping("/latest/{employeeId}")
    public R<HhywFinancesummaryVo> getLatestFinanceSummary(@PathVariable Long employeeId) {
        return R.ok(hhywFinancesummaryService.queryLatestByEmployeeId(employeeId));
    }

    /**
     * 导出详情
     * @param employeeId
     * @param response
     */
    @GetMapping("/export/{employeeId}")
    public void exportDetail(@PathVariable Long employeeId, HttpServletResponse response) {
        List<HhywFinancesummaryVo> list = hhywFinancesummaryService.queryAllByEmployeeId(employeeId);
        ExcelUtil.exportExcel(list, "进口资金台账详情", HhywFinancesummaryVo.class, response);
    }
}
