package org.dromara.system.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.core.convert.Convert;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.system.domain.IaEmployeex;
import org.dromara.system.domain.excelvo.IaEmployeexExcelVo;
import org.dromara.system.domain.vo.OrganizationVo;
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
import org.dromara.system.domain.vo.IaEmployeexVo;
import org.dromara.system.domain.bo.IaEmployeexBo;
import org.dromara.system.service.IIaEmployeexService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 员工信息
 * 前端访问路由地址为:/system/EmployeeX
 *
 * @author Xsx
 * @date 2025-01-25
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/EmployeeX")
public class IaEmployeexController extends BaseController {

    private final IIaEmployeexService iaEmployeexService;

    /**
     * 查询人员信息列表
     */
    @SaCheckPermission(value = {"system:EmployeeX:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/list")
    public TableDataInfo<IaEmployeexVo> list(IaEmployeexBo bo, PageQuery pageQuery) {
//        bo.setFlag(0L);
        //添加查询条件
        Map<String, Object> params = bo.getParams();
        params.put("ishezuofa",false);
        return iaEmployeexService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出人员信息列表
     */
    @SaCheckPermission("system:EmployeeX:export")
    @Log(title = "人员信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IaEmployeexBo bo, HttpServletResponse response) {
        //添加查询条件
        Map<String, Object> params = bo.getParams();
        params.put("ishezuofa",false);
        PageQuery pageQuery = new PageQuery();
        pageQuery.setPageNum(1);
        pageQuery.setPageSize(-1);
        TableDataInfo<IaEmployeexVo> iaEmployeexVoTableDataInfo = iaEmployeexService.queryPageList(bo, pageQuery);
        List<IaEmployeexVo> rows = iaEmployeexVoTableDataInfo.getRows();
//        List<IaEmployeexExcelVo> iaEmployeexExcelVos = BeanUtil.copyToList(rows, IaEmployeexExcelVo.class);

        //循环赋值
        List<IaEmployeexExcelVo> iaEmployeexExcelVos = iaEmployeexService.parseEmployeeX(rows);

        Map<String, String> map = new HashMap<>();
        map.put("total", Convert.toStr(iaEmployeexVoTableDataInfo.getTotal()));
        //用easyexcel模板导出
        Map<String, Object> multiListMap = new HashMap<>();
        multiListMap.put("wtf", iaEmployeexExcelVos);
        multiListMap.put("map", map);
        ExcelUtil.exportTemplateMultiList(multiListMap, "员工信息导出.xlsx", "template/员工信息导出.xlsx", response);
    }

    /**
     * 获取人员信息详细信息
     *
     * @param EmployeeID 主键
     */
    @SaCheckPermission(value = {"system:EmployeeX:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{EmployeeID}")
    public R<IaEmployeexVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long EmployeeID) {
        LambdaQueryWrapper<IaEmployeex> law = Wrappers.lambdaQuery(IaEmployeex.class);
        law.ne(IaEmployeex::getEmployeeTypeID, 20);
        law.eq(IaEmployeex::getEmployeeID, EmployeeID);
        IaEmployeexVo vo = iaEmployeexService.queryByWrappers(law);
//        iaEmployeexService.queryById(EmployeeID)
        return R.ok(vo);
    }

    /**
     * 新增人员信息
     */
    @SaCheckPermission("system:EmployeeX:add")
    @Log(title = "人员信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<JSONObject> add(@Validated(AddGroup.class) @RequestBody IaEmployeexBo bo) {
        if(bo.getEmployeeTypeID()!=null && Convert.toInt(bo.getEmployeeTypeID()) == 20){
            throw new ServiceException("用户类型有误");
        }
        bo.setFlag(0L);
        iaEmployeexService.insertByBo(bo);
        JSONObject ret = new JSONObject();
        ret.set("EmployeeNo",bo.getEmployeeNo());
        ret.set("EmployeeID",bo.getEmployeeID());
        return R.ok(ret);
    }

    /**
     * 修改人员信息
     */
    @SaCheckPermission("system:EmployeeX:edit")
    @Log(title = "人员信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<JSONObject> edit(@Validated(EditGroup.class) @RequestBody IaEmployeexBo bo) {
        if(bo.getEmployeeTypeID()!=null && Convert.toInt(bo.getEmployeeTypeID()) == 20){
            throw new ServiceException("用户类型有误");
        }
        iaEmployeexService.updateByBo(bo);
        JSONObject ret = new JSONObject();
        ret.set("EmployeeNo",bo.getEmployeeNo());
        ret.set("EmployeeID",bo.getEmployeeID());
        return R.ok(ret);
    }

    /**
     * 删除人员信息
     *
     * @param EmployeeIDs 主键串
     */
    @SaCheckPermission("system:EmployeeX:remove")
    @Log(title = "人员信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{EmployeeIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] EmployeeIDs) {


        return toAjax(iaEmployeexService.deleteWithValidByIds(List.of(EmployeeIDs), true));
    }
}
