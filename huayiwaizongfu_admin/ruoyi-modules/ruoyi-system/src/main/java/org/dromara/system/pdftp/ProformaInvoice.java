package org.dromara.system.pdftp;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ZipUtil;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import org.dromara.common.xdocreport.config.PdfPathConfig;
import org.dromara.common.xdocreport.service.CommonPDFService;
import org.dromara.system.domain.vo.*;
import org.dromara.system.enums.PDFTypeEnum;
import org.dromara.system.pdftp.data.InvoicesData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.*;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service("proformaInvoice")
public class ProformaInvoice extends BasePDF implements CommonPDFService {
    public ProformaInvoice(PdfPathConfig pdfPathConfig) {
        this.pdfPathConfig = pdfPathConfig; // 手动注入
        initPaths();
    }
    private void initPaths() {
        String basePath = pdfPathConfig.getBasePath();
        this.PDF_PATH = Paths.get(basePath, "pdf", PDFTypeEnum.PROFORMA_INVOICE.getCode()).toString();
        this.DOCX_PATH = Paths.get(basePath, "docx", PDFTypeEnum.PROFORMA_INVOICE.getCode()).toString();
        this.DOCUMENTPATH = Paths.get(DOCX_PATH, "tpl", "word").toString();
//        //输出的docx文件路径
//        this.templatePath = Paths.get(DOCX_PATH,PDFTypeEnum.PROFORMA_INVOICE.getCode() + ".docx").toString() ;
//        //输出的pdf文件路径
//        this.outputPath = Paths.get(PDF_PATH,PDFTypeEnum.PROFORMA_INVOICE.getCode() + ".pdf").toString();
    }
    @Autowired
    private InvoicesData objectData;
    @Override
    public String createDocx(String inputPath, Map<String, String> map) {
        try {

            //读取联系人信息
            HashMap<String, Object> invContactInfoByInvoiceNo = objectData.getInvcontactinfo(map);

            //获取商品明细

            HashMap<String, Object> resinvoiceMData = objectData.getInvoiceMData(map);

            List<IeInvoicemVo> invoms = BeanUtil.copyToList(Convert.toList(resinvoiceMData.get("ieInvoicemVos")), IeInvoicemVo.class);


            List<HashMap<String, Object>> auomlist = (List<HashMap<String, Object>>) resinvoiceMData.get("collectarr");
            List<HashMap<String, Object>> auoms1list = (List<HashMap<String, Object>>) resinvoiceMData.get("collectuoms1arr");

            Double volumeSumtotal = Convert.toDouble(resinvoiceMData.get("VolumeSumtotal"));
            Double Piecestotal = Convert.toDouble(resinvoiceMData.get("Piecestotal"));


            //获取打印信息
            String baoxian = objectData.getbaoxian(map);

            //获取出口单证信息
            VIeInvoicesVo vIeInvoicesVo = objectData.getInvoiceData(map);

            //获取公司信息
            IeInvcontactinfoVo b = (IeInvcontactinfoVo) invContactInfoByInvoiceNo.get("B");
            IeCmpytinfotVo cmpytinfot = objectData.getCmpytinfot(Convert.toInt(b.getContInfoId()));

            //获取附加报关信息
            IeInvoices1Vo ieInvoices1 = objectData.getIeInvoices1(map);



            HashMap<String, Object> context = MapUtil.newHashMap();
            context.put("cmpytinfot", cmpytinfot);
            context.put("auomlist", auomlist);
            context.put("auoms1list", auoms1list);
            context.put("invoms", invoms);
            context.put("contactinfo", invContactInfoByInvoiceNo);
            context.put("baoxian", baoxian);
            context.put("invo", vIeInvoicesVo);
            context.put("voltotal", volumeSumtotal);
            context.put("piecestotal", Piecestotal);
            context.put("invo1", ieInvoices1);
            context.put("subpricetotal", Convert.toDouble(resinvoiceMData.get("SubPricetotal")));

            //读取模板
            //创建freemarker
            //创建freemarker
            String docxmlPath = this.processTpl(inputPath, context);
            //输出的docx文件路径
            this.templatePath = Paths.get(DOCX_PATH,"out", map.get("InvoiceNo")+".docx").toString() ;
            //输出的pdf文件路径
            this.outputPath = Paths.get(PDF_PATH,"out", map.get("InvoiceNo")+".pdf").toString();
            // 这里要重新打包压缩包
            String tpltath = Paths.get(DOCX_PATH,"tpl").toString();
            ZipUtil.zip(tpltath, this.templatePath);
            System.out.println("生成成功");
            return docxmlPath;
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (TemplateException e) {
            throw new RuntimeException(e);
        }
    }
}
