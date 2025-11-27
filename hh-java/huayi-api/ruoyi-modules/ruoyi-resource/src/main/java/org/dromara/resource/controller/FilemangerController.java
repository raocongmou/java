package org.dromara.resource.controller;


import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.dromara.common.web.core.BaseController;
import org.dromara.x.file.storage.core.FileInfo;
import org.dromara.x.file.storage.core.FileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.io.OutputStream;

/**
 * 短信功能
 *
 * @author Lion Li
 */
@Slf4j
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/filemanger")
public class FilemangerController extends BaseController {

    @Autowired
    private FileStorageService fileStorageService;//注入实列

    @Value("${dromara.x-file-storage.ftp[0].domain}")
    private String fileDomain;
    /**
     * 显示图片
     *
     */
    @GetMapping("/view/{datestr}/{filename}")
    public void view(@PathVariable String datestr,
                        @PathVariable String filename, HttpServletResponse response) throws IOException {

        String fullUrl = fileDomain  + datestr + "/" + filename;;
        //数据库获取信息
        FileInfo fileInfoByUrl = fileStorageService.getFileInfoByUrl(fullUrl);


        byte[] bytes = fileStorageService.download(fileInfoByUrl).bytes();
        String contentType = this.determineContentType(fullUrl);
        response.setContentType(contentType);

        if (!contentType.startsWith("image/")) {
            response.setHeader(HttpHeaders.CONTENT_DISPOSITION,
                "attachment; filename=\"" + fileInfoByUrl.getFilename() + "\"");
        }

        OutputStream out = response.getOutputStream();
        fileStorageService.download(fileInfoByUrl).outputStream(out);
    }

    @CrossOrigin
    @GetMapping("/view/avatar/{filename}")
    public void view(
                     @PathVariable String filename, HttpServletResponse response) throws IOException {

        String fullUrl = fileDomain+"avatar/" + filename;;
        //数据库获取信息
        FileInfo fileInfoByUrl = fileStorageService.getFileInfoByUrl(fullUrl);
        String contentType = this.determineContentType(fullUrl);
        //不是 图片的返回404
        if (!contentType.startsWith("image/")){
            return;
        }

        response.setContentType(contentType);
        OutputStream out = response.getOutputStream();
        fileStorageService.download(fileInfoByUrl).outputStream(out);
    }


    // 根据文件名后缀确定ContentType
    private String determineContentType(String fileName) {
        String extension = fileName.substring(fileName.lastIndexOf('.') + 1).toLowerCase();

        switch (extension) {
            // 图片类型
            case "jpg":
            case "jpeg":
                return MediaType.IMAGE_JPEG_VALUE;
            case "png":
                return MediaType.IMAGE_PNG_VALUE;
            case "gif":
                return MediaType.IMAGE_GIF_VALUE;
            case "bmp":
                return "image/bmp";
            case "webp":
                return "image/webp";

            // 文档类型
            case "pdf":
                return MediaType.APPLICATION_PDF_VALUE;
            case "doc":
                return "application/msword";
            case "docx":
                return "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
            case "xls":
                return "application/vnd.ms-excel";
            case "xlsx":
                return "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
            case "ppt":
                return "application/vnd.ms-powerpoint";
            case "pptx":
                return "application/vnd.openxmlformats-officedocument.presentationml.presentation";

            // 文本类型
            case "txt":
                return MediaType.TEXT_PLAIN_VALUE;
            case "csv":
                return "text/csv";
            case "html":
                return MediaType.TEXT_HTML_VALUE;
            case "xml":
                return MediaType.APPLICATION_XML_VALUE;
            case "json":
                return MediaType.APPLICATION_JSON_VALUE;

            // 压缩文件
            case "zip":
                return "application/zip";
            case "rar":
                return "application/x-rar-compressed";

            // 默认二进制流
            default:
                return MediaType.APPLICATION_OCTET_STREAM_VALUE;
        }
    }

}
