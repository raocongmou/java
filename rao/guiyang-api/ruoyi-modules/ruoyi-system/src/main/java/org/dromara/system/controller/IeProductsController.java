package org.dromara.system.controller;

import java.util.List;

import cn.dev33.satoken.annotation.SaMode;
import cn.hutool.json.JSONObject;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import lombok.extern.slf4j.Slf4j;
import org.dromara.system.domain.vo.IeInvoicespendingVo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
import org.dromara.system.domain.vo.IeProductsVo;
import org.dromara.system.domain.bo.IeProductsBo;
import org.dromara.system.service.IIeProductsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 商品库
 * 前端访问路由地址为:/system/ProductS
 *
 * @author Xsx
 * @date 2025-08-13
 */

@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/ProductS")
public class IeProductsController extends BaseController {

    private final IIeProductsService ieProductsService;


    /**
     * 查询商品库列表
     */
    @SaCheckPermission("system:ProductS:list")
    @GetMapping("/list")
    public TableDataInfo<IeProductsVo> list(IeProductsBo bo, PageQuery pageQuery) {
        return ieProductsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出商品库列表
     */
    @SaCheckPermission("system:ProductS:export")
    @Log(title = "商品库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(IeProductsBo bo, HttpServletResponse response) {
        List<IeProductsVo> list = ieProductsService.queryList(bo);
        ExcelUtil.exportExcel(list, "商品库", IeProductsVo.class, response);
    }

    /**
     * 获取商品库详细信息
     *
     * @param PdtID 主键
     */
    @SaCheckPermission(value = {"system:ProductS:query","system:basic:query"}, mode = SaMode.OR)
    @GetMapping("/{PdtID}")
    public R<IeProductsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long PdtID) {
        return R.ok(ieProductsService.queryById(PdtID));
    }

    /**
     * 新增商品库
     */
    @SaCheckPermission("system:ProductS:add")
    @Log(title = "商品库", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<IeProductsVo> add(@RequestBody JSONObject param) {
        //boolean success = ieProductsService.add(param);
        //boolean success = ieProductsService.insertByBo(bo);
        //return success ? R.ok() : R.fail();
        IeProductsBo add = ieProductsService.add( param);
        IeProductsVo ieProductsVo = new IeProductsVo();
        ieProductsVo.setPdtID(add.getPdtID());
        ieProductsVo.setPdtNo1(add.getPdtNo1());
        ieProductsVo.setPdtcodeC(add.getPdtcodeC());
        return R.ok(ieProductsVo);
    }

    /**
     * 修改商品库
     */
//    @SaCheckPermission("system:ProductS:edit")
//    @Log(title = "商品库", businessType = BusinessType.UPDATE)
//    @RepeatSubmit()
//    @PutMapping()
//    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeProductsBo bo) {
//        return toAjax(ieProductsService.updateByBo(bo));
//    }
    @SaCheckPermission("system:ProductS:edit")
    @Log(title = "商品库", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<IeProductsVo> edit(@RequestBody JSONObject param) {
        IeProductsBo bo = ieProductsService.updateByBo(param);  // 新增的包装更新方法
        IeProductsVo vo = new IeProductsVo();
        vo.setPdtID(bo.getPdtID());
        vo.setPdtNo1(bo.getPdtNo1());
        vo.setPdtcodeC(bo.getPdtcodeC());
        return R.ok(vo);
    }

    /**
     * 删除商品库
     *
     * @param PdtIDs 主键串
     */
    @SaCheckPermission("system:ProductS:remove")
    @Log(title = "商品库", businessType = BusinessType.DELETE)
    @DeleteMapping("/{PdtIDs}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] PdtIDs) {
        return toAjax(ieProductsService.deleteWithValidByIds(List.of(PdtIDs), true));
    }


}
