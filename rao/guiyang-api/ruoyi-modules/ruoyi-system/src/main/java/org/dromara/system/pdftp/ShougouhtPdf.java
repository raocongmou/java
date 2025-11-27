package org.dromara.system.pdftp;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.convert.NumberChineseFormatter;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.ZipUtil;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import org.dromara.common.xdocreport.config.PdfPathConfig;
import org.dromara.common.xdocreport.service.CommonPDFService;
import org.dromara.system.domain.vo.IePocontactinfoVo;
import org.dromara.system.domain.vo.IePoproductmVo;
import org.dromara.system.domain.vo.IeVPurchaseOrderSVO;
import org.dromara.system.enums.PDFTypeEnum;
import org.dromara.system.pdftp.data.PurOrderData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.*;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service("shougouht")
public class ShougouhtPdf extends BasePDF implements CommonPDFService {


    @Autowired
    public ShougouhtPdf(PdfPathConfig pdfPathConfig) {
        this.pdfPathConfig = pdfPathConfig; // 手动注入
        initPaths();
    }

    private void initPaths() {
        String basePath = pdfPathConfig.getBasePath();
        this.PDF_PATH = Paths.get(basePath, "pdf", PDFTypeEnum.SHOUGOUHT.getCode()).toString();
        this.DOCX_PATH = Paths.get(basePath, "docx", PDFTypeEnum.SHOUGOUHT.getCode()).toString();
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

            for (IePoproductmVo iePoproductmVo : goods) {
                //商品交货日期为order的MConfirmDate时间往前推2天
                iePoproductmVo.setJiaohuoriqi(DateUtil.format(DateUtil.offsetDay(order.getMConfirmDate(), -2),"yyyy-MM-dd"));

            }


            //商品金额大写中文
//            String amountChinese = NumberChineseFormatter.format(Convert.toDouble(order.getTotalPOValue()),true,true);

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
            HashMap<String, Object> context = MapUtil.newHashMap();

            context.put("order", order);
            context.put("coninfoB", contactInfo.get("B"));
            context.put("coninfoV", contactInfo.get("V"));
            context.put("goods", goods);
            context.put("amountChinese", amountChinese);
            context.put("lglTerm", lglTerm);



            HashMap<String, Object> contheader = MapUtil.newHashMap();
            contheader.put("order", order);
            contheader.put("coninfoB", contactInfo.get("B"));
            contheader.put("coninfoV", contactInfo.get("V"));

//            context.put("showzhang", showzhang);

            //读取模板
            //创建freemarker
            String docxmlPath = this.processTpl(inputPath, context,contheader);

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

    /**
     * 添加处理页眉页脚
     * @param inputPath
     * @param context
     * @return
     * @throws IOException
     * @throws TemplateException
     */

    public String processTpl(String inputPath, HashMap<String, Object> context,HashMap<String, Object> contheader) throws IOException, TemplateException {
        Configuration cfg = new Configuration();
        cfg.setDirectoryForTemplateLoading(new File(inputPath));
        cfg.setDefaultEncoding("UTF-8");
        Template template = cfg.getTemplate("tpl.xml");

        String docxmlPath = Paths.get(this.DOCUMENTPATH, "document.xml").toString();

        Writer writer = new FileWriter(docxmlPath);
        template.process(context, writer);
        writer.close();

//        Configuration cfg1 = new Configuration();
//        cfg.setDirectoryForTemplateLoading(new File(inputPath));
//        cfg.setDefaultEncoding("UTF-8");
        Template templateh = cfg.getTemplate("tplh.xml");

        String docxmlPathh = Paths.get(this.DOCUMENTPATH, "header1.xml").toString();

        Writer writerh = new FileWriter(docxmlPathh);
        templateh.process(contheader, writerh);
        writerh.close();

        return docxmlPath;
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
