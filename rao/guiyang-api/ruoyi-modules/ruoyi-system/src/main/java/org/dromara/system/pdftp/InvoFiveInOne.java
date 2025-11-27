package org.dromara.system.pdftp;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.lang.Console;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import freemarker.template.TemplateException;
import org.dromara.common.xdocreport.config.PdfPathConfig;
import org.dromara.common.xdocreport.service.CommonPDFService;
import org.dromara.system.domain.PubCountryx;
import org.dromara.system.domain.vo.*;
import org.dromara.system.enums.PDFTypeEnum;
import org.dromara.system.pdftp.data.InvoicesData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service("invoFiveInOne")
public class InvoFiveInOne extends BasePDF implements CommonPDFService {
    public InvoFiveInOne(PdfPathConfig pdfPathConfig) {
        this.pdfPathConfig = pdfPathConfig; // 手动注入
        initPaths();
    }

    private void initPaths() {
        String basePath = pdfPathConfig.getBasePath();
        this.PDF_PATH = Paths.get(basePath, "pdf", PDFTypeEnum.INVOFIVEINONE.getCode()).toString();
        this.DOCX_PATH = Paths.get(basePath, "docx", PDFTypeEnum.INVOFIVEINONE.getCode()).toString();
        this.DOCUMENTPATH = Paths.get(DOCX_PATH, "tpl", "word").toString();
        this.zhangPath = Paths.get(basePath, "zhang").toString();
    }

    @Autowired
    private ExportDetail exportDetail;

    @Autowired
    private InvoicePdf invoicePdf;

    @Autowired
    private EncasementPdf encasementPdf;

    @Autowired
    private CustLearancePdf custLearancePdf;

    @Autowired
    private SalesConfirm salesConfirm;


    @Autowired
    private InvoicesData objectData;


    @Override
    public String createPDF(Map<String, String> map) {

        // 组装业务数据
        //调用生成docx方法
        String docxPath = createDocx(DOCUMENTPATH, map);
//        Console.log("asdasdasasd");
        return outputPath;
//        return templatePath;
    }

    @Override
    public String createDocx(String inputPath, Map<String, String> map) {
        //检查当前用户是否有权限查看数据
        objectData.checkUser(map);

        //读取联系人信息
        HashMap<String, Object> invContactInfoByInvoiceNo = objectData.getInvcontactinfo(map);

        //获取商品明细
        HashMap<String, Object> resinvoiceMData = objectData.getInvoiceMData(map);
        List<IeInvoicemVo> invoms = BeanUtil.copyToList(Convert.toList(resinvoiceMData.get("ieInvoicemVos")), IeInvoicemVo.class);
        List<HashMap<String, Object>> auomlist = (List<HashMap<String, Object>>) resinvoiceMData.get("collectarr");
        List<HashMap<String, Object>> auoms1list = (List<HashMap<String, Object>>) resinvoiceMData.get("collectuoms1arr");

        Double grossWeighSumtotal = Convert.toDouble(resinvoiceMData.get("GrossWeighSumtotal"));
        Double netWeighSumtotal = Convert.toDouble(resinvoiceMData.get("NetWeighSumtotal"));
        Double volumeSumtotal = Convert.toDouble(resinvoiceMData.get("VolumeSumtotal"));
        Double Piecestotal = Convert.toDouble(resinvoiceMData.get("Piecestotal"));
        //获取出口单证信息
        VIeInvoicesVo vIeInvoicesVo = objectData.getInvoiceData(map);
        //获取公司信息
        IeInvcontactinfoVo b = (IeInvcontactinfoVo) invContactInfoByInvoiceNo.get("B");
        IeCmpytinfotVo cmpytinfot = objectData.getCmpytinfot(Convert.toInt(b.getContInfoId()));

        //获取附加报关信息
        IeInvoices1Vo ieInvoices1 = objectData.getIeInvoices1(map);


        //体积单位 获取第一个商品的体积单位
        String volumeUOMS = "";
        if (CollUtil.isNotEmpty(invoms)) {
            volumeUOMS = ObjectUtil.isNotEmpty(invoms.get(0).getVolumeUOMS()) ? invoms.get(0).getVolumeUOMS() : invoms.get(0).getVolumeUom();
        }

        //获取打印信息
        String objtext = objectData.getObjtext(map);

        //保费字段
        String baofei;
        if (StrUtil.equals(vIeInvoicesVo.getDLVTerm(), "CIF") || StrUtil.equals(vIeInvoicesVo.getDLVTerm(), "CFR")) {
            baofei = StrUtil.format("{} {}", NumberUtil.round(ieInvoices1.getEstimInsurFee(), 2), vIeInvoicesVo.getCurrencyCode());
        } else {
            baofei = StrUtil.format("{}", NumberUtil.round(ieInvoices1.getEstimInsurFee(), 2));
        }

        //获取贸易国地区中文
        PubCountryx pubCountryx = objectData.getPubCountryx(vIeInvoicesVo.getDiscComm());


        HashMap<String, Object> context = MapUtil.newHashMap();

        context.put("cmpytinfot", cmpytinfot);
        context.put("auomlist", auomlist);
        context.put("auoms1list", auoms1list);
        context.put("invoms", invoms);
        context.put("contactinfo", invContactInfoByInvoiceNo);
        context.put("gwtotal", grossWeighSumtotal);
        context.put("nwtotal", netWeighSumtotal);
        context.put("voltotal", volumeSumtotal);
        context.put("piecestotal", Piecestotal);
        context.put("invo", vIeInvoicesVo);
        context.put("invo1", ieInvoices1);
        context.put("subpricetotal", Convert.toDouble(resinvoiceMData.get("SubPricetotal")));
        context.put("volumeUOMS", volumeUOMS);
        context.put("objtext", objtext);
        context.put("baofei", baofei);
        if (ObjectUtil.isNotEmpty(pubCountryx)) {
            context.put("disccommc", pubCountryx.getCountryName());
         }


        try {
            String exportDetailPath = exportDetail.createDoxcOnly(map, context);
            String invoicePdfPath = invoicePdf.createDoxcOnly(map, context);
            String encasementPdfPath = encasementPdf.createDoxcOnly(map, context);
            String custLearancePdfPath = custLearancePdf.createDoxcOnly(map, context);
            String salesConfirmPath = salesConfirm.createDoxcOnly(map, context);
            //输出的docx文件路径
            this.templatePath = Paths.get(DOCX_PATH,"out" , map.get("InvoiceNo")+"FinOne.docx").toString() ;
            //设置生成的pdf文件的路径
            this.outputPath = Paths.get(PDF_PATH, "out", map.get("InvoiceNo") + "FinOne.pdf").toString();

            ArrayList<String> pathArrayList = CollUtil.newArrayList(exportDetailPath, invoicePdfPath, encasementPdfPath, custLearancePdfPath, salesConfirmPath);
            pdfTools.mergePdfFiles(pathArrayList,this.outputPath);

        } catch (TemplateException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return this.outputPath;
    }


}
