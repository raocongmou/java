package org.dromara.system.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.io.FileUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.anyline.util.DateUtil;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.file.MimeTypeUtils;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.resource.api.RemoteFileService;
import org.dromara.resource.api.domain.RemoteFile;
import org.dromara.system.domain.IeDocFileHttpDownEntity;
import org.dromara.system.domain.IeDocFileHttpEntity;
import org.dromara.system.domain.IeDocFiles;
import org.dromara.system.domain.bo.IeFilesuploadBo;
import org.dromara.system.service.impl.IeDocFileHttpDownServiceImpl;
import org.dromara.system.service.impl.IeDocFileHttpServiceImpl;
import org.dromara.system.service.impl.IeDocFilesServiceImpl;
import org.dromara.system.service.impl.IeFilesuploadServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/erpFile")
public class ErpFileController {

    private final static Logger logger = LoggerFactory.getLogger(ErpFileController.class);

    private final IeDocFileHttpServiceImpl ieDocFileHttpServiceImpl;
    private final IeDocFileHttpDownServiceImpl ieDocFileHttpDownServiceImpl;
    private final IeDocFilesServiceImpl ieDocFilesServiceImpl;

    public ErpFileController(IeDocFileHttpServiceImpl ieDocFileHttpServiceImpl, IeDocFileHttpDownServiceImpl ieDocFileHttpDownServiceImpl, IeDocFilesServiceImpl ieDocFilesServiceImpl) {
        this.ieDocFileHttpServiceImpl = ieDocFileHttpServiceImpl;
        this.ieDocFileHttpDownServiceImpl = ieDocFileHttpDownServiceImpl;
        this.ieDocFilesServiceImpl = ieDocFilesServiceImpl;
    }

    /**
     * 文件上传
     *
     * @param fileUid       文件
     * @param multipartFile 文件
     * @return
     */
    @RepeatSubmit
    @Log(title = "ERP附件上传", businessType = BusinessType.INSERT)
    @PostMapping("/upload/{fileUid}")
    public @ResponseBody
    String upload(@PathVariable("fileUid") String fileUid, @RequestParam("file") MultipartFile multipartFile) throws IOException {
        IeDocFileHttpEntity fileHttpEntity = ieDocFileHttpServiceImpl.selectByUid(fileUid);
        if (Objects.isNull(fileHttpEntity) || fileHttpEntity.getFlag() != 0) {
            return "ERROR error file uid";
        }
        String fileUrl = doSaveErpFile(fileHttpEntity, multipartFile);
        if (StringUtils.isNotEmpty(fileUrl)) {
            fileHttpEntity.setFilePath(fileUrl);
            fileHttpEntity.setFileUrl(fileUrl);
            fileHttpEntity.setFlag(10);
            fileHttpEntity.setFileDate(DateUtil.now());
            ieDocFileHttpServiceImpl.updateById(fileHttpEntity);
            return "SUCCESS";
        }
        fileHttpEntity.setFlag(5);
        fileHttpEntity.setFileDate(DateUtil.now());
        ieDocFileHttpServiceImpl.updateById(fileHttpEntity);
        return "ERROR save file error";
    }



    /**
     * 下载 fileUuid的附件
     *
     * @param downUuid
     * @return
     */
    @GetMapping("/down/{downUuid}")
    public ResponseEntity<Resource> down(HttpServletRequest request,
                                         @PathVariable("downUuid") String downUuid, HttpServletResponse response) throws IOException {
        IeDocFileHttpDownEntity ieDocFileHttpDownEntity = ieDocFileHttpDownServiceImpl.selectByDownUid(downUuid);
        if (Objects.isNull(ieDocFileHttpDownEntity) || ieDocFileHttpDownEntity.getFlag() != 0) {
            throw new ServiceException("error  down file -> downId");
        }

        File file = getErpFile(ieDocFileHttpDownEntity,response);
        if (!file.exists()) {
            ieDocFileHttpDownEntity.setFlag(5);
            ieDocFileHttpDownServiceImpl.updateById(ieDocFileHttpDownEntity);
            throw new ServiceException("error  down file -> file not exists");
        }
        ieDocFileHttpDownEntity.setFlag(10);
        ieDocFileHttpDownServiceImpl.updateById(ieDocFileHttpDownEntity);
        long contentLength = file.length();
        FileSystemResource resource = new FileSystemResource(file);
        String fileName = file.getName();
///     解析文件的 mime 类型
        String mediaTypeStr = URLConnection.getFileNameMap().getContentTypeFor(fileName);
///     无法判断MIME类型时，作为流类型
        mediaTypeStr = (mediaTypeStr == null) ? MediaType.APPLICATION_OCTET_STREAM_VALUE : mediaTypeStr;
///     实例化 MIME
        MediaType mediaType = MediaType.parseMediaType(mediaTypeStr);
///     构造响应的头
        HttpHeaders headers = new HttpHeaders();
        String userAgent = request.getHeader("User-Agent");
        if (userAgent.contains("MSIE") || userAgent.contains("Trident") || userAgent.contains("Edge")) {
///         如果是IE下载就是就用URLEncoder编码来处理文件名称
            fileName = URLEncoder.encode(fileName, StandardCharsets.UTF_8);
        } else {
////        下载之后需要在请求头中放置文件名，该文件名按照ISO_8859_1编码。
            fileName = new String(fileName.getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1);
        }
        headers.setContentDispositionFormData("attachment", fileName);
        headers.setContentType(mediaType);
        return ResponseEntity.ok().headers(headers).contentLength(contentLength).body(resource);
    }


    /**
     * TODO 完成一个ERP文件的下载。
     *
     * @param ieDocFileHttpDownEntity 对象中有 filePath,或者是fileUrl 或者 是ie_doc_files 里面的 pkid
     *                                如果有fileUrl 则利用 新接口里面的内容返回文件。
     *                                如果没有url，则需要利用ie_doc_files 里面的 二进制流返回一个文件。
     * @return 返回一个文件
     */
    private File getErpFile(IeDocFileHttpDownEntity ieDocFileHttpDownEntity, HttpServletResponse response) throws IOException {
        //TODO
        String fileUrl = ieDocFileHttpDownEntity.getFileUrl();
        if (StringUtils.isNotEmpty(fileUrl)) {
            ///TODO  利用 fileurl 获取到文件 这里的fileUrl其实是ossid
            return remoteFileService.download(Long.valueOf(fileUrl));
        }
        /// 没有fileUrl 则利用原pkid 获取文件
        Long refFilePkId = ieDocFileHttpDownEntity.getRefFilePkId();
        IeDocFiles ieDocFiles = ieDocFilesServiceImpl.getById(refFilePkId);
        if (Objects.isNull(ieDocFiles)) {
            throw new ServiceException("error  down file -> file not exists");
        }
        ///TODO  根据byte[] 构造一个文件返回。

        return null;
    }
    @DubboReference
    private RemoteFileService remoteFileService;
    @Autowired
    private IeFilesuploadServiceImpl ieFilesuploadService;
    /**
     * TODO 保存一个来自ERP的附件，返回一个url。需要实现逻辑
     *
     * @param fileHttpEntity uuid记录行，包含有 objectNo 单据类型等参数
     * @param file  附件
     * @return 返回一个url ,或者文件路径
     */
    private String doSaveErpFile(IeDocFileHttpEntity fileHttpEntity, MultipartFile file) throws IOException {
        if (!file.isEmpty()) {
            String extension = FileUtil.extName(file.getOriginalFilename());
            if (!org.dromara.common.core.utils.StringUtils.equalsAnyIgnoreCase(extension, MimeTypeUtils.DEFAULT_ALLOWED_EXTENSION)) {
                return "文件格式不正确，请上传" + Arrays.toString(MimeTypeUtils.DEFAULT_ALLOWED_EXTENSION) + "格式";
            }
            byte[] bytes = file.getBytes();
            RemoteFile oss = remoteFileService.upload(file.getName(), file.getOriginalFilename(), file.getContentType(), bytes, "");

            IeFilesuploadBo add = new IeFilesuploadBo();
            add.setObjectno(fileHttpEntity.getObjectNo());
            add.setDocentry(fileHttpEntity.getPkId());
            add.setTitle(fileHttpEntity.getFileName());
            add.setOssid(oss.getOssId());
            add.setFileurl(oss.getUrl());
            add.setFileSuffix(oss.getFileSuffix());
            add.setObjno("ERP");

            List<IeFilesuploadBo> ieFilesuploads = CollUtil.newArrayList(add);
            ieFilesuploadService.addall(ieFilesuploads);


            return Convert.toStr(oss.getOssId());
        }
        return null;
    }

}
