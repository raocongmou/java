package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.DateUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.core.utils.file.FileUtils;
import org.dromara.common.core.utils.file.MimeTypeUtils;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.api.model.LoginUser;
import org.dromara.system.domain.IeDocFileHttpEntity;
import org.dromara.system.domain.IeDocFiles;
import org.dromara.system.domain.bo.IeFilesuploadBo;
import org.dromara.system.domain.vo.IeFilesuploadVo;
import org.dromara.system.service.ErpIeDocFilesService;
import org.dromara.system.service.IeDocFilesService;
import org.dromara.system.service.impl.IeDocFileHttpServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.concurrent.ExecutionException;

/**
 * 通用单据附件
 * 前端访问路由地址为:/system/filesupload
 *
 * @author Xsx
 * @date 2025-01-02
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/filesupload")
public class IeFilesuploadController1 extends BaseController {

    private static final Logger log = LoggerFactory.getLogger(IeFilesuploadController1.class);

    private final ErpIeDocFilesService erpIeDocFilesService;
    private final IeDocFileHttpServiceImpl ieDocFileHttpServiceImpl;

    private final IeDocFilesService ieDocFilesService;

    private final static String FILE_ROOT_DIR = "/www/wwwroot/huayifileuploads";
//    private final static String FILE_ROOT_DIR = "/home/project-jar/erpFile";

    /**
     *    前端请求  查询路径  需要改造。
     *
     * @param bo
     * @param pageQuery
     * @return
     */
    @SaCheckPermission("system:filesupload:query")
    @GetMapping("/getlist")
    public TableDataInfo<IeFilesuploadVo> getlist(IeFilesuploadBo bo, PageQuery pageQuery) {
        List<IeDocFiles> ieDocFiles = erpIeDocFilesService.getFileItems(bo.getObjectno(), bo.getObjno(), bo.getDocentry());
        if (CollUtil.isEmpty(ieDocFiles)) {
            return TableDataInfo.build();
        }
        List<IeFilesuploadVo> vos = new ArrayList<>();
        for (IeDocFiles ieDocFile : ieDocFiles) {
            IeFilesuploadVo vo = new IeFilesuploadVo();
            vo.setOssid(Long.valueOf(ieDocFile.getPkid()));
            vo.setObjno(ieDocFile.getObjno());
            vo.setFileurl(ieDocFile.getFtpPath());
            vo.setObjno(ieDocFile.getObjno());
            vo.setDocentry(Long.valueOf(ieDocFile.getObjid()));
            vo.setTitle(ieDocFile.getFiledesc());
            vo.setFileSuffix(ieDocFile.getType());
            vos.add(vo);
        }

        return TableDataInfo.build(vos);
    }

    /**
     * 下载OSS对象存储
     *
     * @param ossId OSS对象ID
     */
    @SaCheckPermission("system:oss:download")
    @GetMapping("/download/{ossId}")
    public void download(@PathVariable Long ossId, HttpServletResponse response) throws IOException {
        IeDocFiles ieDocFiles = erpIeDocFilesService.getFileById(ossId);
        if (Objects.isNull(ieDocFiles)) {
            throw new ServiceException("文件数据不存在! 历史库中也是空!");
        }
        String fileName = null;
        if (StringUtils.isEmpty(ieDocFiles.getType())) {
            fileName = ieDocFiles.getFiledesc();
        } else {
            fileName = ieDocFiles.getFilename() + "." + ieDocFiles.getType();
        }
        FileUtils.setAttachmentResponseHeader(response, fileName);
        response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE + "; charset=UTF-8");
        byte[] fileinfo = ieDocFiles.getFileinfo();
        long contentLength = 0;
        if (Objects.nonNull(fileinfo) && fileinfo.length > 0) {
            try (OutputStream os = response.getOutputStream()) {
                os.write(fileinfo);
                os.flush();
            }
            contentLength = fileinfo.length;
        } else if (StringUtils.isNotEmpty(ieDocFiles.getFtpPath())) {
            IeDocFileHttpEntity ieDocFileHttpEntity = ieDocFileHttpServiceImpl.selectByUid(ieDocFiles.getFtpPath());
            if (Objects.isNull(ieDocFileHttpEntity)) {
                throw new ServiceException("文件对应表是空！fileUid=" + ieDocFiles.getFtpPath());
            }
            String filePath = ieDocFileHttpEntity.getFilePath();
            if (StringUtils.isEmpty(filePath)) {
                throw new ServiceException("文件路径是空！fileUid=" + ieDocFiles.getFtpPath());
            }
            File file = new File(FILE_ROOT_DIR + filePath);
            try (FileInputStream fis = new FileInputStream(file); OutputStream os = response.getOutputStream()) {
                // 将文件内容写入响应流
                byte[] buffer = new byte[1024];
                int bytesRead;
                while ((bytesRead = fis.read(buffer)) != -1) {
                    os.write(buffer, 0, bytesRead);
                }
                os.flush();
            }
            contentLength = file.length();
        } else {
            throw new ServiceException("错误的情况，无法下载附件");
        }
        response.setContentLengthLong(contentLength);
    }


    @RepeatSubmit
    @SaCheckPermission("system:filesupload:upload")
//    @Log(title = "附件上传", businessType = BusinessType.INSERT)
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public R<HashMap<String, Object>> upload(@RequestPart("file") MultipartFile file) throws IOException, ExecutionException, InterruptedException {
        log.info("接受請求");
        if (file.isEmpty()) {
            return R.fail("上传图片异常，请联系管理员");
        }

        String extension = FileUtil.extName(file.getOriginalFilename());
        if (!StringUtils.equalsAnyIgnoreCase(extension, MimeTypeUtils.DEFAULT_ALLOWED_EXTENSION)) {
            return R.fail("文件格式不正确，请上传" + Arrays.toString(MimeTypeUtils.DEFAULT_ALLOWED_EXTENSION) + "格式");
        }
        LoginUser loginUser = LoginHelper.getLoginUser();
        String username = loginUser.getUsername();
        String uuid = StrUtil.uuid().substring(0, 19);
        IeDocFileHttpEntity ieDocFileHttpEntity = new IeDocFileHttpEntity();

        ieDocFileHttpEntity.setFileName(file.getOriginalFilename());
        ieDocFileHttpEntity.setFileDate(DateUtils.getNowDate());
        ieDocFileHttpEntity.setFlag(10);
        ieDocFileHttpEntity.setFilePath("");
        ieDocFileHttpEntity.setUuid(uuid);
        ieDocFileHttpEntity.setUserNo(username);
        String objectNo = "TEMP";
        ieDocFileHttpEntity.setObjectNo(objectNo);

        String baseFileDir = getBaseFileDir(objectNo);
        String fullPath = FILE_ROOT_DIR + baseFileDir;
        log.info("存入的数据-基本路径={}", fullPath);
        FileUtils.mkdir(fullPath);
        String fileFullPath = fullPath + uuid + "-" + file.getOriginalFilename();
        log.info("存入的数据-完全路径={}", fileFullPath);
        byte[] bytes = file.getBytes();
        Files.write(Paths.get(fileFullPath), bytes);
        ieDocFileHttpEntity.setFilePath(baseFileDir + uuid + "-" + file.getOriginalFilename());
        // 文件直接存储到本地。
        // 在 ie_doc_files_http 里面加一行记录 处理
        ieDocFileHttpServiceImpl.save(ieDocFileHttpEntity);
        //将文件上传到sqlserver数据库的文件表ie_doc_files中  注意这里获取用户信息不能放在异步线程执行里面
        HashMap<String, Object> revo = new HashMap<>();
        revo.put("fileurl", uuid);
        revo.put("ossid", "0");
        revo.put("filename", file.getOriginalFilename());
        revo.put("file_suffix", extension);
        /// 先处理好
        IeDocFiles iedocfile = new IeDocFiles();
        iedocfile.setCono(ieDocFilesService.getCono());
        iedocfile.setFtpPath(uuid);
        iedocfile.setFilename(file.getOriginalFilename());
        iedocfile.setFileinfo(null);
        iedocfile.setInputdate(DateUtil.date());
        iedocfile.setFiledesc(file.getOriginalFilename());
        iedocfile.setEmpid(Convert.toInt(loginUser.getUserId()));
        ieDocFilesService.save(iedocfile);
        return R.ok(revo);

    }

    private String getBaseFileDir(String objectNo) {

        String dateDir = FileUtils.FILE_SEPARATOR + DateUtils.dateTimeNow("yyyyMM-dd").
            replace("-", FileUtils.FILE_SEPARATOR) + FileUtils.FILE_SEPARATOR;
        return dateDir + objectNo + FileUtils.FILE_SEPARATOR;
    }


//    /**
//     * 查询通用单据附件列表
//     */
//    @SaCheckPermission("system:filesupload:query")
//    @GetMapping("/list")
//    public TableDataInfo<IeFilesuploadVo> list(IeFilesuploadBo bo, PageQuery pageQuery) {
//
//
//        return ieFilesuploadService.queryPageList(bo, pageQuery);
//    }
//
//
//    /**
//     * 导出通用单据附件列表
//     */
//    @SaCheckPermission("system:filesupload:export")
//    @Log(title = "通用单据附件", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(IeFilesuploadBo bo, HttpServletResponse response) {
//        List<IeFilesuploadVo> list = ieFilesuploadService.queryList(bo);
//        ExcelUtil.exportExcel(list, "通用单据附件", IeFilesuploadVo.class, response);
//    }
//
//    /**
//     * 获取通用单据附件详细信息
//     *
//     * @param id 主键
//     */
//    @SaCheckPermission("system:filesupload:query")
//    @GetMapping("/{id}")
//    public R<IeFilesuploadVo> getInfo(@NotNull(message = "主键不能为空")
//                                      @PathVariable Long id) {
//        return R.ok(ieFilesuploadService.queryById(id));
//    }
//
//    /**
//     * 新增通用单据附件
//     */
//    @SaCheckPermission("system:filesupload:add")
//    @Log(title = "通用单据附件添加", businessType = BusinessType.INSERT)
//    @RepeatSubmit()
//    @PostMapping("/add")
//    public R<Void> add(@Validated(AddGroup.class) @RequestBody IeFilesuploadBo bo) throws IOException {
////        ieFilesuploadService.insertByBo(bo);
////        bo.setOssid(1874777076365008897L);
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

}
