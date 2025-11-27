package rao.congmou.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import rao.congmou.pojo.Result;
import rao.congmou.utils.AliyunOSSOperator;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {

    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    // @PostMapping("/upload")
    // public Result upload(String name, Integer age, MultipartFile file) throws IOException {
    //     log.info("上传文件:{}, {}, {}", name, age, file);
    //     // 获取文件名
    //     String filename = file.getOriginalFilename();
    //     log.info("文件名:{}", filename);
    //     String extension = filename.substring(filename.lastIndexOf("."));
    //     String newFilename = UUID.randomUUID() + extension;
    //     // 保存文件
    //     file.transferTo(new File("D:/file/" + newFilename));
    //     return Result.success();
    // }

    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        log.info("文件上传:{}", file.getOriginalFilename());
        // 将文件交给OSS存储管理
        String url = aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        log.info("文件上传OSS:{}", url);
        return Result.success(url);
    }
}
