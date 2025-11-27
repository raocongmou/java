//package org.dromara.resource.controller;
//
//import java.util.List;
//
//import lombok.RequiredArgsConstructor;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.validation.constraints.*;
//import cn.dev33.satoken.annotation.SaCheckPermission;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.validation.annotation.Validated;
//import org.dromara.common.idempotent.annotation.RepeatSubmit;
//import org.dromara.common.log.annotation.Log;
//import org.dromara.common.web.core.BaseController;
//import org.dromara.common.mybatis.core.page.PageQuery;
//import org.dromara.common.core.domain.R;
//import org.dromara.common.core.validate.AddGroup;
//import org.dromara.common.core.validate.EditGroup;
//import org.dromara.common.log.enums.BusinessType;
//import org.dromara.common.excel.utils.ExcelUtil;
//import org.dromara.system.domain.vo.FileDetailVo;
//import org.dromara.system.domain.bo.FileDetailBo;
//import org.dromara.system.service.IFileDetailService;
//import org.dromara.common.mybatis.core.page.TableDataInfo;
//
///**
// * 文件记录
// * 前端访问路由地址为:/system/detail
// *
// * @author Xsx
// * @date 2025-07-07
// */
//@Validated
//@RequiredArgsConstructor
//@RestController
//@RequestMapping("/detail")
//public class FileDetailController extends BaseController {
//
//    private final IFileDetailService fileDetailService;
//
//    /**
//     * 查询文件记录列表
//     */
//    @SaCheckPermission("system:detail:list")
//    @GetMapping("/list")
//    public TableDataInfo<FileDetailVo> list(FileDetailBo bo, PageQuery pageQuery) {
//        return fileDetailService.queryPageList(bo, pageQuery);
//    }
//
//    /**
//     * 导出文件记录列表
//     */
//    @SaCheckPermission("system:detail:export")
//    @Log(title = "文件记录", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(FileDetailBo bo, HttpServletResponse response) {
//        List<FileDetailVo> list = fileDetailService.queryList(bo);
//        ExcelUtil.exportExcel(list, "文件记录", FileDetailVo.class, response);
//    }
//
//    /**
//     * 获取文件记录详细信息
//     *
//     * @param id 主键
//     */
//    @SaCheckPermission("system:detail:query")
//    @GetMapping("/{id}")
//    public R<FileDetailVo> getInfo(@NotNull(message = "主键不能为空")
//                                     @PathVariable String id) {
//        return R.ok(fileDetailService.queryById(id));
//    }
//
//    /**
//     * 新增文件记录
//     */
//    @SaCheckPermission("system:detail:add")
//    @Log(title = "文件记录", businessType = BusinessType.INSERT)
//    @RepeatSubmit()
//    @PostMapping()
//    public R<Void> add(@Validated(AddGroup.class) @RequestBody FileDetailBo bo) {
//        return toAjax(fileDetailService.insertByBo(bo));
//    }
//
//    /**
//     * 修改文件记录
//     */
//    @SaCheckPermission("system:detail:edit")
//    @Log(title = "文件记录", businessType = BusinessType.UPDATE)
//    @RepeatSubmit()
//    @PutMapping()
//    public R<Void> edit(@Validated(EditGroup.class) @RequestBody FileDetailBo bo) {
//        return toAjax(fileDetailService.updateByBo(bo));
//    }
//
//    /**
//     * 删除文件记录
//     *
//     * @param ids 主键串
//     */
//    @SaCheckPermission("system:detail:remove")
//    @Log(title = "文件记录", businessType = BusinessType.DELETE)
//    @DeleteMapping("/{ids}")
//    public R<Void> remove(@NotEmpty(message = "主键不能为空")
//                          @PathVariable String[] ids) {
//        return toAjax(fileDetailService.deleteWithValidByIds(List.of(ids), true));
//    }
//}
