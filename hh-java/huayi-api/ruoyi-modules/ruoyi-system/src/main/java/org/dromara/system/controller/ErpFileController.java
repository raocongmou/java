package org.dromara.system.controller;

import cn.hutool.core.io.FileUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.file.FileUtils;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.IeDocFileHttpEntity;
import org.dromara.system.domain.IeDocFiles;
import org.dromara.system.domain.dto.FileDownDto;
import org.dromara.system.service.ErpIeDocFilesService;
import org.dromara.system.service.ErpIePaymentService;
import org.dromara.system.service.impl.IeDocFileHttpDownServiceImpl;
import org.dromara.system.service.impl.IeDocFileHttpServiceImpl;
import org.dromara.system.service.impl.IeDocFilesServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 *  新的接口文档
 *
 */
@RestController
@RequestMapping("/erpFile")
public class ErpFileController {

    private final static Logger logger = LoggerFactory.getLogger(ErpFileController.class);

    private final ErpIeDocFilesService erpIeDocFilesService;
    private final ErpIePaymentService erpIePaymentService;

    private final IeDocFileHttpServiceImpl ieDocFileHttpServiceImpl;
    private final IeDocFileHttpDownServiceImpl ieDocFileHttpDownServiceImpl;
    private final IeDocFilesServiceImpl ieDocFilesServiceImpl;

    public ErpFileController(ErpIeDocFilesService erpIeDocFilesService, ErpIePaymentService erpIePaymentService, IeDocFileHttpServiceImpl ieDocFileHttpServiceImpl, IeDocFileHttpDownServiceImpl ieDocFileHttpDownServiceImpl, IeDocFilesServiceImpl ieDocFilesServiceImpl) {
        this.erpIeDocFilesService = erpIeDocFilesService;
        this.erpIePaymentService = erpIePaymentService;
        this.ieDocFileHttpServiceImpl = ieDocFileHttpServiceImpl;
        this.ieDocFileHttpDownServiceImpl = ieDocFileHttpDownServiceImpl;
        this.ieDocFilesServiceImpl = ieDocFilesServiceImpl;
    }


    /**
     * CS端 文件上传  不用校验accessToken
     *
     * @param fileUid       文件
     * @param multipartFile 文件
     * @return
     */
    @RepeatSubmit
    @Log(title = "ERP附件上传-CS", businessType = BusinessType.INSERT)
    @PostMapping("/cs/upload/{fileUid}")
    public @ResponseBody
    String uploadCsFile(@PathVariable("fileUid") String fileUid, @RequestParam("file") MultipartFile multipartFile) throws IOException {
        return erpIeDocFilesService.uploadCsClientFile(fileUid, multipartFile);
    }

    /**
     * cs端下载 下载 fileUuid的附件
     *
     * @param downUuid
     * @return
     */
    @GetMapping("/cs/down/{downUuid}")
    public ResponseEntity<Resource> down(HttpServletRequest request,
                                         @PathVariable("downUuid") String downUuid,
                                         HttpServletResponse response) throws IOException {
//        IeDocFileHttpDownEntity ieDocFileHttpDownEntity = ieDocFileHttpDownServiceImpl.selectByDownUid(downUuid);
//        if (Objects.isNull(ieDocFileHttpDownEntity) || ieDocFileHttpDownEntity.getFlag() != 0) {
//            throw new RuntimeException("error  down file -> downId");
//        }
//
//        File file = getErpFile(ieDocFileHttpDownEntity, response);
//        if (!file.exists()) {
//            ieDocFileHttpDownEntity.setFlag(5);
//            ieDocFileHttpDownServiceImpl.updateById(ieDocFileHttpDownEntity);
//            throw new RuntimeException("error  down file -> file not exists");
//        }
//        ieDocFileHttpDownEntity.setFlag(10);
//        ieDocFileHttpDownServiceImpl.updateById(ieDocFileHttpDownEntity);
//        long contentLength = file.length();
//        FileSystemResource resource = new FileSystemResource(file);
//        String fileName = file.getName();
/////     解析文件的 mime 类型
//        String mediaTypeStr = URLConnection.getFileNameMap().getContentTypeFor(fileName);
/////     无法判断MIME类型时，作为流类型
//        mediaTypeStr = (mediaTypeStr == null) ? MediaType.APPLICATION_OCTET_STREAM_VALUE : mediaTypeStr;
/////     实例化 MIME
//        MediaType mediaType = MediaType.parseMediaType(mediaTypeStr);
/////     构造响应的头
//        HttpHeaders headers = new HttpHeaders();
//        String userAgent = request.getHeader("User-Agent");
//        if (userAgent.contains("MSIE") || userAgent.contains("Trident") || userAgent.contains("Edge")) {
/////         如果是IE下载就是就用URLEncoder编码来处理文件名称
//            fileName = URLEncoder.encode(fileName, StandardCharsets.UTF_8);
//        } else {
//////        下载之后需要在请求头中放置文件名，该文件名按照ISO_8859_1编码。
//            fileName = new String(fileName.getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1);
//        }
//        headers.setContentDispositionFormData("attachment", fileName);
//        headers.setContentType(mediaType);
//        return ResponseEntity.ok().headers(headers).contentLength(contentLength).body(resource);
        return null;
    }


    /**
     * BS 文件上传
     *
     * @param request
     * @param multipartFile 文件
     * @return
     */
    @RepeatSubmit
    @Log(title = "ERP附件上传", businessType = BusinessType.INSERT)
    @PostMapping("/upload")
    public @ResponseBody
    R<Map> upload(HttpServletRequest request, @RequestParam("file") MultipartFile multipartFile) {
        String objectNo = request.getHeader("objectNo");
        if (StringUtils.isEmpty(objectNo)) {
            throw new ServiceException("B端上传附件的时候，请求头中需要制定单据类型objectNo!");
        }
        String fileUid = erpIeDocFilesService.uploadFile(objectNo, multipartFile);
        String originalFilename = multipartFile.getOriginalFilename();
        Map<String, String> map = new HashMap<>();
        map.put("fileUid", fileUid);
        String fileType = FileUtil.extName(originalFilename);
        map.put("fileName", originalFilename);
        map.put("fileType", fileType);
        map.put("fileDesc", originalFilename);
        return R.ok("文件上传成功!", map);
    }

    /**
     *
     * @param fileDownDto
     * @return
     */
    @PostMapping("/getList")
    public @ResponseBody
    R<List<IeDocFiles>> getList(@RequestBody FileDownDto fileDownDto) {
        fileDownDto.setUserId(LoginHelper.getUserId());
        List<IeDocFiles> list = erpIeDocFilesService.getFileList(fileDownDto);
        return R.ok(list);
    }

    /**
     * 下载OSS对象存储
     *
     * @param fileDownDto OSS对象ID
     */
    @PostMapping("/download")
    public void download(@RequestBody FileDownDto fileDownDto, HttpServletResponse response) throws IOException {
        fileDownDto.setUserId(LoginHelper.getUserId());
        IeDocFileHttpEntity ieDocFile = erpIeDocFilesService.getFileHttpById(fileDownDto);
        if (Objects.isNull(ieDocFile)) {
            throw new ServiceException("当前用户无法下载对应的附件，请检查!");
        }

        String fileName = ieDocFile.getFileName();
        FileUtils.setAttachmentResponseHeader(response, fileName);
//        response.setContentType("application/pdf");
        response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE + "; charset=UTF-8");
//        response.addHeader("filename", fileName);


        String filePath = ieDocFile.getFilePath();
        if (org.dromara.common.core.utils.StringUtils.isEmpty(filePath)) {
            throw new ServiceException("文件路径是空！fileUid=" + filePath);
        }
        File file = new File(filePath);
        try (FileInputStream fis = new FileInputStream(file); OutputStream os = response.getOutputStream()) {
            // 将文件内容写入响应流
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                os.write(buffer, 0, bytesRead);
            }
            os.flush();
        }
        response.setContentLengthLong(file.length());
    }


    /**
     *  下载银行的回单
     *
     * @param fileDownDto OSS对象ID
     */
    @PostMapping("/downloadPayRec")
    public void downloadPayRec(@RequestBody FileDownDto fileDownDto, HttpServletResponse response) throws IOException {
        fileDownDto.setUserId(LoginHelper.getUserId());
        IeDocFileHttpEntity ieDocFile =  erpIePaymentService.getBankRecFile(fileDownDto);
        if (Objects.isNull(ieDocFile)) {
            throw new ServiceException("当前用户无法下载对应的附件，请检查!");
        }

        String fileName = ieDocFile.getFileName();
        FileUtils.setAttachmentResponseHeader(response, fileName);
//        response.setContentType("application/pdf");
        response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE + "; charset=UTF-8");
//        response.addHeader("filename", fileName);


        String filePath = ieDocFile.getFilePath();
        if (org.dromara.common.core.utils.StringUtils.isEmpty(filePath)) {
            throw new ServiceException("文件路径是空！fileUid=" + filePath);
        }
        File file = new File(filePath);
        try (FileInputStream fis = new FileInputStream(file); OutputStream os = response.getOutputStream()) {
            // 将文件内容写入响应流
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                os.write(buffer, 0, bytesRead);
            }
            os.flush();
        }
        response.setContentLengthLong(file.length());
    }


    /**
     *
     * B端 的文件下载：
     * @param fileDownDto 下载附件的参数
     */
//    @PostMapping(value = "/download", produces = "application/octet-stream;charset=UTF-8")
//    public ResponseEntity<Resource> download(@RequestBody FileDownDto fileDownDto, HttpServletRequest request)
//        throws IOException {
//        fileDownDto.setUserId(LoginHelper.getUserId());
//        IeDocFileHttpEntity ieDocFile = erpIeDocFilesService.getFileHttpById(fileDownDto);
//        if (Objects.isNull(ieDocFile)) {
//            throw new ServiceException("当前用户无法下载对应的附件，请检查!");
//        }
////        if (Objects.isNull(ieDocFile.getFileInfo()) || ieDocFile.getFileInfo().length <= 0) {
////            throw new BusinessException("文件的内容是空，无法下载!");
////        }
//        String fileName = ieDocFile.getFileName();
/////     解析文件的 mime 类型
//        String mediaTypeStr = URLConnection.getFileNameMap().getContentTypeFor(fileName);
/////     无法判断MIME类型时，作为流类型
//        mediaTypeStr = (mediaTypeStr == null) ? MediaType.APPLICATION_OCTET_STREAM_VALUE : mediaTypeStr;
//        logger.info("下载的文件名称:{}。mediaTypeStr={}", fileName, mediaTypeStr);
/////     实例化 MIME
//        MediaType mediaType = MediaType.parseMediaType(mediaTypeStr);
/////     构造响应的头
//        HttpHeaders headers = new HttpHeaders();
//        String userAgent = request.getHeader("User-Agent");
//        if (userAgent.contains("MSIE") || userAgent.contains("Trident") || userAgent.contains("Edge")
//            || userAgent.contains("Chrome") || userAgent.contains("Safari")) {
/////         如果不是IE下载就是就用URLEncoder编码来处理文件名称
//            fileName = URLEncoder.encode(fileName, StandardCharsets.UTF_8);
//        } else {
//////        下载之后需要在请求头中放置文件名，该文件名按照ISO_8859_1编码。
//            fileName = new String(fileName.getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1);
//        }
//        headers.setContentDispositionFormData("attachment", fileName);
//        headers.setContentType(mediaType);
//        headers.set("fileName", fileName);
//        headers.add("fileType", ieDocFile.getFileType());
//        logger.info("下载的文件路径是={}", ieDocFile.getFilePath());
//        byte[] bytes = Files.readAllBytes(Paths.get(ieDocFile.getFilePath()));
//        ByteArrayResource byteArrayResource = new ByteArrayResource(bytes);
//        long contentLength = byteArrayResource.contentLength();
//        return ResponseEntity.ok().headers(headers).contentLength(contentLength).body(byteArrayResource);
//    }


}
