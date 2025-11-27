package com.powerbridge.tscp.filesystem.controller;

// package com.powerbridge.tscp.filesystem.datasource.DataSourceType;
import com.powerbridge.tscp.filesystem.dto.FileModel;
import com.powerbridge.tscp.filesystem.dto.AjaxResult;
import com.powerbridge.tscp.filesystem.service.IFileService;
import com.powerbridge.tscp.filesystem.exception.BussinessException;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.Resource;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.UnsupportedEncodingException;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @Author wizard
 * @email it.wizard@foxmail.com
 * @Date 2020/9/1 16:00
 * @remark
 **/
@RestController
@RequestMapping("/file")
public class FileController {
    @Autowired
    private IFileService fileService;
    private static Logger log = LoggerFactory.getLogger(FileController.class);

    /**
     * 文件上传
     *
     * @param multipartFiles
     * @return
     */
    @PostMapping("/upload")
    public @ResponseBody
    AjaxResult upload(HttpServletRequest request,
                      @RequestParam("file") MultipartFile[] multipartFiles) throws BussinessException {
        List<FileModel> modelList = new ArrayList<>();
        //String c = request.getHeader("userId");
        // DataSourceType.setDataBaseType(DataSourceType.DataBaseType.valueOf("NDNF"));

        for (MultipartFile multipartFile : multipartFiles) {
            FileModel fileBean = new FileModel();
            fileBean.setMultipartFile(multipartFile);
            fileBean.setCreateBy("111");
            fileBean = fileService.storeFile(fileBean);
            modelList.add(fileBean);
        }
        AjaxResult ajaxResult = new AjaxResult();
        ajaxResult.setData(modelList);
        ajaxResult.setCode(1);
        return ajaxResult;
    }

    /**
     * 下载 fileUuid的附件
     *
     * @param fileUuid
     * @return
     */
    @GetMapping("/down/{fileUuid}")
    public ResponseEntity<Resource> down(HttpServletRequest request,
                                         @PathVariable("fileUuid") String fileUuid) throws UnsupportedEncodingException, BussinessException {
        FileModel fileModel = new FileModel();
        String userId = request.getHeader("userId");
        fileModel.setFileId(fileUuid);
        fileModel.setCreateBy(userId);
        // DataSourceType.setDataBaseType(DataSourceType.DataBaseType.valueOf("NDNF"));
        fileModel = fileService.loadFileAsResource(fileModel);
        FileSystemResource resource = new FileSystemResource(fileModel.getFile());
        String fileName = fileModel.getFileName();
        // 解析文件的 mime 类型
        String mediaTypeStr = URLConnection.getFileNameMap().getContentTypeFor(fileName);
        // 无法判断MIME类型时，作为流类型
        mediaTypeStr = (mediaTypeStr == null) ? MediaType.APPLICATION_OCTET_STREAM_VALUE : mediaTypeStr;

        // 实例化 MIME
        MediaType mediaType = MediaType.parseMediaType(mediaTypeStr);
        // 构造响应的头
        HttpHeaders headers = new HttpHeaders();
        String userAgent = request.getHeader("User-Agent");
        if (userAgent.contains("MSIE") || userAgent.contains("Trident") || userAgent.contains("Edge")) {
            //如果是IE下载就是就用URLEncoder编码来处理文件名称
            fileName = URLEncoder.encode(fileName, "UTF-8");
        } else {
            // 下载之后需要在请求头中放置文件名，该文件名按照ISO_8859_1编码。
            fileName = new String(fileName.getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1);
        }
        // log.info(fileName);
        headers.setContentDispositionFormData("attachment", fileName);
        headers.setContentType(mediaType);
        int contentLength = fileModel.getContentLength();
        return ResponseEntity.ok().headers(headers).contentLength(contentLength).body(resource);
    }

    @ApiOperation(value = "查阅PDF")
    @GetMapping(value = "/list/{fileUuid}/previewPDF")
    public void previewPDF(@PathVariable("fileUuid") String fileUuid, HttpServletResponse response)  throws UnsupportedEncodingException, BussinessException {
        fileService.downloadFile(fileUuid, response);

    }
}
