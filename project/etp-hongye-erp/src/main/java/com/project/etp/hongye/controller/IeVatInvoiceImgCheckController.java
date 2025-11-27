package com.project.etp.hongye.controller;

import com.project.etp.hongye.service.IeVatInvoiceImageService;
import com.project.etp.hongye.util.AjaxResult;
import com.project.etp.hongye.vo.qo.VatInvoiceImgListQo;
import org.springframework.web.bind.annotation.*;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/4 11:25
 * @Description: 发票图片查验的接口
 * @Version 1.0
 ***/
@RestController
@RequestMapping("/vatInvImageCheck")
public class IeVatInvoiceImgCheckController extends BaseController {

    private final IeVatInvoiceImageService ieVatInvoiceImageService;

    public IeVatInvoiceImgCheckController(IeVatInvoiceImageService ieVatInvoiceImageService) {
        this.ieVatInvoiceImageService = ieVatInvoiceImageService;
    }

    /**
     * 查询 进项发票图片识别
     *
     * @param vatInvoiceImgListQo
     * @return
     */
    @PostMapping("/list")
    public @ResponseBody
    AjaxResult list(@RequestBody VatInvoiceImgListQo vatInvoiceImgListQo) {
        vatInvoiceImgListQo.setCreator(getUserNo());
        return ieVatInvoiceImageService.list(vatInvoiceImgListQo);
    }


}
