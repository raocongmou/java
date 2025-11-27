package org.dromara.system.pdftp;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.convert.NumberChineseFormatter;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.ZipUtil;
import freemarker.template.TemplateException;
import org.dromara.common.xdocreport.config.PdfPathConfig;
import org.dromara.common.xdocreport.service.CommonPDFService;
import org.dromara.system.domain.vo.*;
import org.dromara.system.enums.PDFTypeEnum;
import org.dromara.system.pdftp.data.PurOrderData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service("fuwuht")
public class FuwuhtPdf extends BasePDF implements CommonPDFService {


    @Autowired
    public FuwuhtPdf(PdfPathConfig pdfPathConfig) {
        this.pdfPathConfig = pdfPathConfig; // 手动注入
        initPaths();
    }

    private void initPaths() {
        String basePath = pdfPathConfig.getBasePath();
        this.PDF_PATH = Paths.get(basePath, "pdf", PDFTypeEnum.FUWUHT.getCode()).toString();
        this.DOCX_PATH = Paths.get(basePath, "docx", PDFTypeEnum.FUWUHT.getCode()).toString();
        this.DOCUMENTPATH = Paths.get(DOCX_PATH, "tpl", "word").toString();
        this.zhangPath = Paths.get(basePath, "zhang").toString();
    }


    @Autowired
    private PurOrderData objectData;

    @Override
    public String createDocx(String inputPath, Map<String, String> map) {
        objectData.checkUser(map);

        try {
            //获取采购合同信息
            IeVPurchaseOrderSVO order = objectData.getOrderData(map);
            //取出采购合同联系信息
            Map<String, IePocontactinfoVo> contactInfo = objectData.getContactInfo(map);

            //获取采购合同商品
            List<IePoproductmVo> goods = objectData.getGoodsInfo(map);
            //商品金额大写中文
            String amountChinese = "";
            if(ObjectUtil.isNotEmpty(order.getTotalPOValue())){
                amountChinese = NumberChineseFormatter.format(Convert.toDouble(order.getTotalPOValue()),true,true);
            }

            //将lglTerm字符串内容转换为数组，用正则方式搜索/r/n作为分隔符
            String lglTerm = order.getLglTerm();
            //用正则替换将 一个或多个\r\n替换成一个 \r\n
//            lglTerm = lglTerm.replaceAll("(\r\n\\s*)+", "\r\n").replaceAll("(\\s*\r\n)+", "\r\n");
            lglTerm = lglTerm.replaceAll("(\r\n|\r|\n)+", "\r\n");
//            String[] lglTerms = lglTerm.split("\r\n");
//            List<String> lglTerms = Convert.toList(String.class, lglTerm.split("\r\n"));

            HashMap<String, Object> context = MapUtil.newHashMap();

            context.put("order", order);
            context.put("coninfoB", contactInfo.get("B"));
            context.put("coninfoV", contactInfo.get("V"));
            context.put("goods", goods);
            context.put("amountChinese", amountChinese);
            context.put("lglTerm", lglTerm);



//            context.put("showzhang", showzhang);

            //读取模板
            //创建freemarker
            String docxmlPath = this.processTpl(inputPath, context);

            //设置生成的docx文件的路径
            this.templatePath = Paths.get(DOCX_PATH, "out", map.get("PONo")+".docx").toString();
            //设置生成的pdf文件的路径
            this.outputPath = Paths.get(PDF_PATH, "out", map.get("PONo") + ".pdf").toString();

            // 这里要重新打包压缩包
            String tpltath = Paths.get(DOCX_PATH,"tpl").toString();
            ZipUtil.zip(tpltath, this.templatePath);

            return docxmlPath;
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (TemplateException e) {
            throw new RuntimeException(e);
        }
    }

    public String createDoxcOnly(Map<String, String> map, HashMap<String, Object> context) throws TemplateException, IOException {

//        HashMap<String, Object> copycontext = ObjectUtil.cloneByStream(context);
//        HashMap<String, Object> invContactInfoByInvoiceNo = invoicesData.getInvcontactinfo(map);
//        String zhang = ((IeInvcontactinfoVo) invContactInfoByInvoiceNo.get("B")).getControlb();
//        boolean showzhang = this.switchZhangTiao(zhang);
//        copycontext.put("showzhang", showzhang);
//        this.processTpl(this.DOCUMENTPATH, copycontext);
//        //输出的docx文件路径
//        this.templatePath = Paths.get(DOCX_PATH, "out", map.get("InvoiceNo") + ".docx").toString();
//        //设置生成的pdf文件的路径
//        this.outputPath = Paths.get(PDF_PATH, "out", map.get("InvoiceNo") + ".pdf").toString();
//        // 这里要重新打包压缩包
//        String tpltath = Paths.get(DOCX_PATH,"tpl").toString();
//        ZipUtil.zip(tpltath, this.templatePath);
//        //需要转换为PDF
//        try {
//            pdfTools.convertDocxToPdf(templatePath, outputPath);
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
        return outputPath;
    }
}
