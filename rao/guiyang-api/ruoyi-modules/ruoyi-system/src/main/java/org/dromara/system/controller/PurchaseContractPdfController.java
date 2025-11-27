package org.dromara.system.controller;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.xdocreport.context.CommonPDFContext;
import org.dromara.common.xdocreport.tools.PdfTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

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
@RequestMapping("/purchaseContract")
public class PurchaseContractPdfController extends BaseController {


    @Autowired
    private CommonPDFContext commonPDFContext;

    //    @SaCheckPermission("system:purchaseContract:export")
    @GetMapping(value = "/preview")
    @ResponseBody
    public void showPdf(HttpServletResponse response, @RequestParam Map<String,String> map, @RequestParam("type") String type) throws IOException {
        String outputPath = commonPDFContext.getPdfService(type).createPDF(map);
        PdfTools.getPdfResponse(outputPath, response);
    }

}
