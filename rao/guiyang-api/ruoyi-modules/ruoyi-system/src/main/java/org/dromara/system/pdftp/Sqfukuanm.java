package org.dromara.system.pdftp;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.convert.NumberChineseFormatter;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.text.StrSplitter;
import cn.hutool.core.util.StrUtil;
import cn.hutool.core.util.ZipUtil;
import freemarker.template.TemplateException;
import org.dromara.common.xdocreport.config.PdfPathConfig;
import org.dromara.common.xdocreport.service.CommonPDFService;
import org.dromara.system.domain.IePaymentm;
import org.dromara.system.domain.form.ErpIePaymentFo;
import org.dromara.system.domain.vo.AcctCurrencycodeVo;
import org.dromara.system.enums.PDFTypeEnum;
import org.dromara.system.pdftp.data.PaymentsData;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service("sqfukuanm")
public class Sqfukuanm extends BasePDF implements CommonPDFService {




    @Autowired
    public Sqfukuanm(PdfPathConfig pdfPathConfig) {
        this.pdfPathConfig = pdfPathConfig; // 手动注入
        initPaths();
    }

    private void initPaths() {
        String basePath = pdfPathConfig.getBasePath();
        this.PDF_PATH = Paths.get(basePath, "pdf", PDFTypeEnum.SQFUKUANM.getCode()).toString();
        this.DOCX_PATH = Paths.get(basePath, "docx", PDFTypeEnum.SQFUKUANM.getCode()).toString();
        this.DOCUMENTPATH = Paths.get(DOCX_PATH, "tpl", "word").toString();
        this.zhangPath = Paths.get(basePath, "zhang").toString();
    }


    @Autowired
    private PaymentsData objectData;

    @Override
    public String createDocx(String inputPath, Map<String, String> map) {
        //检查当前用户是否有权限查看数据 付款单已经自带权限校验
        try {
            //获取主表数据
            ErpIePaymentFo payments = objectData.getOrderData(map);

            List<IePaymentm> items = payments.getItems();
            CommTools.clearStrBlank(items);
            String amountChinese = NumberChineseFormatter.format(Convert.toDouble(payments.getDueAmount()),true,true);

            //申请日期
            String billDate = DateUtil.format(payments.getBillDate(),"yyyy年MM月dd日");

            //获取出口发票号集合
            List<Object> invoiceNoList = CollUtil.getFieldValues(items, "invoicNo");
            String invoiceNoStr = CollUtil.join(invoiceNoList, "，");

            //获取带空格的银行账号
            String accountNo = payments.getAccountNo();
            if (StrUtil.isNotBlank(accountNo)){
                String[] tempstr = StrSplitter.splitByLength(accountNo, 4);
                accountNo = CollUtil.join(Convert.toList(String.class, tempstr), " ");
            }else{
                accountNo = "";
            }

            //获取币种
            AcctCurrencycodeVo acctCurrencycode = objectData.getAcctCurrencycode(payments.getCurrencyCode());


            HashMap<String, Object> context = MapUtil.newHashMap();



            context.put("pay", payments);
            context.put("items", items);
            context.put("amountChinese", amountChinese);
            context.put("billDate", billDate);
            context.put("invoiceNoStr", invoiceNoStr);
            context.put("accountNo", accountNo);
            context.put("currencyname", acctCurrencycode.getCurrencyname());





            //读取模板
            //创建freemarker
            //创建freemarker
            String docxmlPath = this.processTpl(inputPath, context);

            //设置生成的docx文件的路径
            this.templatePath = Paths.get(DOCX_PATH, "out", map.get("PayNo")+".docx").toString();
            //设置生成的pdf文件的路径
            this.outputPath = Paths.get(PDF_PATH, "out", map.get("PayNo") + ".pdf").toString();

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

//    public String createDoxcOnly(Map<String, String> map, HashMap<String, Object> context) throws TemplateException, IOException {
//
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
//        return outputPath;
//    }
}
