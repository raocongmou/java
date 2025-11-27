////package org.dromara.system.controller;
////
////import cn.dev33.satoken.annotation.SaCheckPermission;
////import cn.hutool.core.bean.BeanUtil;
////import cn.hutool.core.collection.CollUtil;
////import cn.hutool.core.convert.Convert;
////import cn.hutool.core.date.DateUtil;
////import cn.hutool.core.io.FileUtil;
////import cn.hutool.core.thread.ThreadUtil;
////import jakarta.servlet.http.HttpServletResponse;
////import jakarta.validation.constraints.NotEmpty;
////import jakarta.validation.constraints.NotNull;
////import lombok.RequiredArgsConstructor;
////import org.apache.dubbo.config.annotation.DubboReference;
////import org.dromara.common.core.domain.R;
////import org.dromara.common.core.utils.StringUtils;
////import org.dromara.common.core.utils.file.MimeTypeUtils;
////import org.dromara.common.core.validate.AddGroup;
////import org.dromara.common.core.validate.EditGroup;
////import org.dromara.common.excel.utils.ExcelUtil;
////import org.dromara.common.idempotent.annotation.RepeatSubmit;
////import org.dromara.common.log.annotation.Log;
////import org.dromara.common.log.enums.BusinessType;
////import org.dromara.common.mybatis.core.page.PageQuery;
////import org.dromara.common.mybatis.core.page.TableDataInfo;
////import org.dromara.common.satoken.utils.LoginHelper;
////import org.dromara.common.web.core.BaseController;
////import org.dromara.resource.api.RemoteFileService;
////import org.dromara.resource.api.domain.RemoteFile;
////import org.dromara.system.api.model.LoginUser;
////import org.dromara.system.domain.IeDocFiles;
////import org.dromara.system.domain.IeFilesupload;
////import org.dromara.system.domain.bo.IeFilesuploadBo;
////import org.dromara.system.domain.vo.IeFilesuploadVo;
////import org.dromara.system.service.IIeFilesuploadService;
////import org.dromara.system.service.IeDocFilesService;
////import org.slf4j.Logger;
////import org.slf4j.LoggerFactory;
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.http.MediaType;
////import org.springframework.validation.annotation.Validated;
////import org.springframework.web.bind.annotation.*;
////import org.springframework.web.multipart.MultipartFile;
////
////import java.io.IOException;
////import java.util.Arrays;
////import java.util.HashMap;
////import java.util.List;
////import java.util.concurrent.ExecutionException;
////
//
//import org.dromara.system.service.IeDocFilesService;
//
/////**
//// * 通用单据附件
//// * 前端访问路由地址为:/system/filesupload
//// *
//// * @author Xsx
//// * @date 2025-01-02
//// */
////@Validated
////@RequiredArgsConstructor
////@RestController
////@RequestMapping("/filesupload")
////public class IeFilesuploadController extends BaseController {
////
////    private static final Logger log = LoggerFactory.getLogger(IeFilesuploadController.class);
////    private final IIeFilesuploadService ieFilesuploadService;
//    @Autowired
//    private IeDocFilesService ieDocFilesService;
////    @DubboReference
////    private RemoteFileService remoteFileService;
////
////
////
////
////    /**
////     *    前端请求  查询路径  需要改造。
////     *
////     * @param bo
////     * @param pageQuery
////     * @return
////     */
////    @SaCheckPermission("system:filesupload:query")
////    @GetMapping("/getlist")
////    public TableDataInfo<IeFilesuploadVo> getlist(IeFilesuploadBo bo, PageQuery pageQuery) {
////        //先根据主键信息查询 sqlserver中的 ie_doc_files 表内容
////        List<IeDocFiles> ieDocFiles = ieDocFilesService.getlist(bo);
////        if (CollUtil.isEmpty(ieDocFiles)) {
////            return TableDataInfo.build();
////        }
////
////        Long[] attachmentid = Convert.toLongArray(CollUtil.getFieldValues(ieDocFiles, "attachmentid", true));
////
////        return TableDataInfo.build(ieFilesuploadService.getList(attachmentid));
////    }
////
////
////
////
////    /**
////     * 查询通用单据附件列表
////     */
////    @SaCheckPermission("system:filesupload:query")
////    @GetMapping("/list")
////    public TableDataInfo<IeFilesuploadVo> list(IeFilesuploadBo bo, PageQuery pageQuery) {
////
////
////        return ieFilesuploadService.queryPageList(bo, pageQuery);
////    }
////
////        File download = remoteFileService.download(1874777076365008897L);
//
//        return toAjax(0);
//    }
//
//    /**
//     * 修改通用单据附件
//     */
//    @SaCheckPermission("system:filesupload:edit")
//    @Log(title = "通用单据附件", businessType = BusinessType.UPDATE)
//    @RepeatSubmit()
//    @PutMapping()
//    public R<Void> edit(@Validated(EditGroup.class) @RequestBody IeFilesuploadBo bo) {
//        return toAjax(ieFilesuploadService.updateByBo(bo));
//    }
//
//    /**
//     * 删除通用单据附件
//     *
//     * @param ids 主键串
//     */
//    @SaCheckPermission("system:filesupload:remove")
//    @Log(title = "通用单据附件删除", businessType = BusinessType.DELETE)
//    @DeleteMapping("/{ids}")
//    public R<Void> remove(@NotEmpty(message = "主键不能为空")
//                          @PathVariable Long[] ids) {
//        List<IeFilesupload> bolist = ieFilesuploadService.getListByid(List.of(ids));
//        List<IeFilesuploadBo> ieFilesuploadBos = BeanUtil.copyToList(bolist, IeFilesuploadBo.class);
//        return toAjax(ieFilesuploadService.delall(ieFilesuploadBos));
//    }
//
//
//
//
//    @RepeatSubmit
//    @SaCheckPermission("system:filesupload:upload")
//    @Log(title = "附件上传", businessType = BusinessType.INSERT)
//    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//    public R<HashMap<String, Object>> upload(@RequestPart("file") MultipartFile file) throws IOException, ExecutionException, InterruptedException {
//        if (!file.isEmpty()) {
//            String extension = FileUtil.extName(file.getOriginalFilename());
//            if (!StringUtils.equalsAnyIgnoreCase(extension, MimeTypeUtils.DEFAULT_ALLOWED_EXTENSION)) {
//                return R.fail("文件格式不正确，请上传" + Arrays.toString(MimeTypeUtils.DEFAULT_ALLOWED_EXTENSION) + "格式");
//            }
//            byte[] bytes = file.getBytes();
//            RemoteFile oss = remoteFileService.upload(file.getName(), file.getOriginalFilename(), file.getContentType(), bytes,"");
//
//
//            HashMap<String, Object> revo = new HashMap<>();
//            revo.put("fileurl",oss.getUrl());
//            revo.put("ossid",oss.getOssId());
//
//            revo.put("filename",oss.getOriginalName());
//            revo.put("file_suffix",oss.getFileSuffix());
//
//
//            //将文件上传到sqlserver数据库的文件表ie_doc_files中  注意这里获取用户信息不能放在异步线程执行里面
//            LoginUser loginUser = LoginHelper.getLoginUser();
//
//            ThreadUtil.execAsync(()->{
//
//                try {
//                    IeDocFiles iedocfile = new IeDocFiles();
//                    iedocfile.setCono(ieDocFilesService.getCono());
//                    iedocfile.setAttachmentid(oss.getOssId());
//                    iedocfile.setFilename(oss.getOriginalName());
//                    iedocfile.setFileinfo(bytes);
//                    iedocfile.setInputdate(DateUtil.date());
//                    iedocfile.setFiledesc("web端上传");
//
//                    iedocfile.setEmpid(Convert.toInt(loginUser.getUserId()));
//
//                    log.info("异步写入数据库: {}", iedocfile);
//                    ieDocFilesService.save(iedocfile);
//
//                } catch (Exception e) {
//                    log.error("异步写入数据库异常: {},\n {}", e.getMessage(), e);
//                }
//            });
//
//
//
//            return R.ok(revo);
//        }
//        return R.fail("上传图片异常，请联系管理员");
//    }
//
//
//}
