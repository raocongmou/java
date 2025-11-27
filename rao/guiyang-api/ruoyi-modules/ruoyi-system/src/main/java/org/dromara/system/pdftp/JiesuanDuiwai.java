package org.dromara.system.pdftp;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.ZipUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import freemarker.core.ParseException;
import freemarker.template.MalformedTemplateNameException;
import freemarker.template.TemplateException;
import freemarker.template.TemplateNotFoundException;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.xdocreport.config.PdfPathConfig;
import org.dromara.common.xdocreport.service.CommonPDFService;
import org.dromara.system.domain.vo.IeCmpytinfotVo;
import org.dromara.system.domain.vo.IeInvcontactinfoVo;
import org.dromara.system.domain.vo.IeJiesuanSVo;
import org.dromara.system.enums.PDFTypeEnum;
import org.dromara.system.pdftp.data.InvoicesData;
import org.dromara.system.pdftp.data.JiesuanData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service("jiesuanDuiwai")
public class JiesuanDuiwai extends BasePDF implements CommonPDFService {


    @Autowired
    public JiesuanDuiwai(PdfPathConfig pdfPathConfig) {
        this.pdfPathConfig = pdfPathConfig; // 手动注入
        initPaths();
    }

    private void initPaths() {
        String basePath = pdfPathConfig.getBasePath();
        this.PDF_PATH = Paths.get(basePath, "pdf", PDFTypeEnum.JIESUANDUIWAI.getCode()).toString();
        this.DOCX_PATH = Paths.get(basePath, "docx", PDFTypeEnum.JIESUANDUIWAI.getCode()).toString();
        this.DOCUMENTPATH = Paths.get(DOCX_PATH, "tpl", "word").toString();
        this.zhangPath = Paths.get(basePath, "zhang").toString();
    }

    @Autowired
    private JiesuanData objectData;

    @Autowired
    private InvoicesData invoicesData;

    @Override
    public String createDocx(String inputPath, Map<String, String> map) {
        objectData.checkUser(map);
        try {
            JSONObject jiesuanJson = JSONUtil.parseObj(map);
            if (ObjectUtil.isEmpty(jiesuanJson.getLong("SID"))){
                throw new ServiceException("结算单ID为空");
            }
            //获取结算单信息
            IeJiesuanSVo ieJiesuanSVo = objectData.getJiesuanData(jiesuanJson.getLong("SID"));
            if (ObjectUtil.isEmpty(ieJiesuanSVo)){
                throw new ServiceException("结算单空");
            }

            map.put("InvoiceNo", ieJiesuanSVo.getInvoiceno());
            //读取联系人信息
            HashMap<String, Object> invContactInfoByInvoiceNo = invoicesData.getInvcontactinfo(map);
            //获取公司信息
            IeInvcontactinfoVo b = (IeInvcontactinfoVo) invContactInfoByInvoiceNo.get("B");
            IeCmpytinfotVo cmpytinfot = invoicesData.getCmpytinfot(Convert.toInt(b.getContInfoId()));

            //获取收汇水单
            List<LinkedHashMap<String, Object>> setlist = objectData.getJesuanSetData(jiesuanJson.getLong("SID"));

            //setlist 合计setrmbamount字段
            BigDecimal setrmbamounttotal = setlist.stream()
                .map(item -> Convert.toBigDecimal(item.get("setrmbamount")))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal setybamounttotal = setlist.stream()
                .map(item -> Convert.toBigDecimal(item.get("setybamount")))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

            //获取开票信息
            List<LinkedHashMap<String, Object>> kaipiaolist = objectData.getkaipiaoList(ieJiesuanSVo.getInvoiceno());

            BigDecimal noteamountTotal = kaipiaolist.stream()
                .map(item -> Convert.toBigDecimal(item.get("noteamount")))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal tuishuiTotal = kaipiaolist.stream()
                .map(item -> Convert.toBigDecimal(item.get("tuishuije")))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
            //获取付款信息
            List<LinkedHashMap<String, Object>> paylist = objectData.getJesuanPayData(jiesuanJson.getLong("SID"));

            BigDecimal payrmbamountTotal = paylist.stream()
                .map(item -> Convert.toBigDecimal(item.get("payrmbamount")))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

            //收入 if(isnull( ie_jiesuan_s_totalamountts ),0, ie_jiesuan_s_totalamountts ) - if(isnull( ie_jiesuan_s_totalamountlr ),0, ie_jiesuan_s_totalamountlr )
            BigDecimal shouru = NumberUtil.round(Convert.toDouble(ieJiesuanSVo.getTotalamountts(),0.0)- Convert.toDouble(ieJiesuanSVo.getTotalamountlr(),0.0),2);

            //收入合计 if(isnull(  ie_jiesuan_s_totalamountsr ),0,  ie_jiesuan_s_totalamountsr ) - if(isnull( ie_jiesuan_s_totalamountlr ),0, ie_jiesuan_s_totalamountlr )
            BigDecimal shouruheji = NumberUtil.round(Convert.toDouble(ieJiesuanSVo.getTotalamountsr(),0.0)- Convert.toDouble(ieJiesuanSVo.getTotalamountlr(),0.0),2);

            HashMap<String, Object> context = MapUtil.newHashMap();
            context.put("cmpytinfot", cmpytinfot);
            context.put("contactinfo", invContactInfoByInvoiceNo);
            context.put("jsuan", ieJiesuanSVo);
            context.put("setlist", setlist);
            context.put("paylist", paylist);
            context.put("kaipiaolist", kaipiaolist);
            context.put("setrmbamounttotal", setrmbamounttotal);
            context.put("setybamounttotal", setybamounttotal);
            context.put("noteamountTotal", noteamountTotal);
            context.put("tuishuiTotal", tuishuiTotal);
            context.put("payrmbamountTotal", payrmbamountTotal);
            context.put("shouru", shouru);
            context.put("shouruheji", shouruheji);

            //读取模板
            //创建freemarker
            String docxmlPath = this.processTpl(inputPath, context);
            //输出的docx文件路径
            this.templatePath = Paths.get(DOCX_PATH, "out", ieJiesuanSVo.getInvoiceno()+".docx").toString();
            //输出的pdf文件路径
            this.outputPath = Paths.get(PDF_PATH, "out", ieJiesuanSVo.getInvoiceno()+".pdf").toString();

            // 这里要重新打包压缩包
            String tpltath = Paths.get(DOCX_PATH,"tpl").toString();
            ZipUtil.zip(tpltath, this.templatePath);

            return docxmlPath;


        } catch (TemplateException e) {
            throw new RuntimeException(e);
        } catch (TemplateNotFoundException e) {
            throw new RuntimeException(e);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        } catch (MalformedTemplateNameException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    /**
     * 只生成docx文件
     * @param map
     * @return
     */
    public String createDoxcOnly(Map<String, String> map, HashMap<String, Object> context) throws TemplateException, IOException {

        HashMap<String, Object> copycontext = ObjectUtil.cloneByStream(context);

        HashMap<String, Object> invContactInfoByInvoiceNo = invoicesData.getInvcontactinfo(map);
        String zhang = ((IeInvcontactinfoVo) invContactInfoByInvoiceNo.get("B")).getControlb();
        boolean showzhang = this.switchZhangTiao(zhang);
        copycontext.put("showzhang", showzhang);
        this.processTpl(this.DOCUMENTPATH, copycontext);
        //输出的docx文件路径
        this.templatePath = Paths.get(DOCX_PATH, "out", map.get("InvoiceNo") + ".docx").toString();
        //输出的pdf文件路径
        this.outputPath = Paths.get(PDF_PATH, "out", map.get("InvoiceNo")+".pdf").toString();
        // 这里要重新打包压缩包
        String tpltath = Paths.get(DOCX_PATH,"tpl").toString();
        ZipUtil.zip(tpltath, this.templatePath);
        //需要转换为PDF
        try {
            pdfTools.convertDocxToPdf(templatePath, outputPath);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return outputPath;
    }
}
