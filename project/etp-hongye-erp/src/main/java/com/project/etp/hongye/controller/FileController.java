package com.project.etp.hongye.controller;

import com.project.etp.hongye.service.IeVatInvoiceImageService;
import com.project.etp.hongye.util.AjaxResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/7/20 14:39
 * @Description: TODO
 * @Version 1.0
 ***/
@RestController
@RequestMapping("/file")
public class FileController extends BaseController {

    private final IeVatInvoiceImageService ieVatInvoiceImageService;

    public FileController(IeVatInvoiceImageService ieVatInvoiceImageService) {
        this.ieVatInvoiceImageService = ieVatInvoiceImageService;
    }


    /**
     * 上传一个发票图片，然后进行查验
     *
     * @param request
     * @param multipartFile
     * @return
     * @throws IOException
     */
    @PostMapping(value = "/uploadInvoice", produces = {"application/json;charset=utf-8"})
    public AjaxResult uploadInvoice(HttpServletRequest request,
                                    @RequestParam("file") MultipartFile multipartFile) throws IOException {
        return ieVatInvoiceImageService.uploadInvoice(getUserNo(), multipartFile);
    }
    

}
