package org.dromara.system.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.util.StrUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.xdocreport.context.CommonPDFContext;
import org.dromara.common.xdocreport.tools.PdfTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.Map;


/**
 * PDF下载
 * 前端访问路由地址为:/system/CommonPDF
 *
 * @author Xsx
 * @date 2025-01-02
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/CommonPDF")
public class CommonPDFController extends BaseController {


    @Autowired
    CommonPDFContext commonPDFContext;

    @SaCheckPermission("system:CommonPDF:export")
    @RequestMapping(value = "/preview")
//    @GetMapping(value = "/preview")
    @ResponseBody
    public void showPdf(HttpServletResponse response, @RequestParam Map<String,String> map,@RequestParam("type") String type) throws IOException {
        String outputPath = commonPDFContext.getPdfService(type).createPDF(map);
        if(StrUtil.isNotBlank(outputPath)){
            PdfTools.getPdfResponse(outputPath, response);
        }

    }


}
