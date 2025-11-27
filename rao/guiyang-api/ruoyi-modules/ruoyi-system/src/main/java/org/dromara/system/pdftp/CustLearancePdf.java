package org.dromara.system.pdftp;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.core.util.ZipUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import org.dromara.common.xdocreport.config.PdfPathConfig;
import org.dromara.common.xdocreport.service.CommonPDFService;
import org.dromara.common.xdocreport.tools.PdfTools;
import org.dromara.system.domain.PubCountryx;
import org.dromara.system.domain.vo.*;
import org.dromara.system.enums.PDFTypeEnum;
import org.dromara.system.pdftp.data.InvoicesData;
import org.dromara.system.service.IIeInvcontactinfoService;
import org.dromara.system.service.IIeInvoicemService;
import org.dromara.system.service.VIeInvoicesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * 出口单证报关单
 */
@Service("custLearance")
public class CustLearancePdf extends BasePDF implements CommonPDFService {



    public CustLearancePdf(PdfPathConfig pdfPathConfig) {
        this.pdfPathConfig = pdfPathConfig; // 手动注入
        initPaths();
    }

    private void initPaths() {
        String basePath = pdfPathConfig.getBasePath();
        this.PDF_PATH = Paths.get(basePath, "pdf", PDFTypeEnum.CUSTOMER_LEARNANCE.getCode()).toString();
        this.DOCX_PATH = Paths.get(basePath, "docx", PDFTypeEnum.CUSTOMER_LEARNANCE.getCode()).toString();
        this.DOCUMENTPATH = Paths.get(DOCX_PATH, "tpl", "word").toString();
        this.zhangPath = Paths.get(basePath, "zhang").toString();
    }



    @Autowired
    private InvoicesData objectData;

    @Override
    public String createDocx(String inputPath, Map<String, String> map) {
        //检查当前用户是否有权限查看数据
        objectData.checkUser(map);
        try {

            //读取联系人信息
            HashMap<String, Object> invContactInfoByInvoiceNo = objectData.getInvcontactinfo(map);

            //获取商品明细

            HashMap<String, Object> resinvoiceMData = objectData.getInvoiceMData(map);

            List<IeInvoicemVo> invoms = BeanUtil.copyToList(Convert.toList(resinvoiceMData.get("ieInvoicemVos")), IeInvoicemVo.class);

            //报关单需要将商品进行分片
            List<List<IeInvoicemVo>> split = CollUtil.split(invoms, 4);

            List<HashMap<String, Object>> auomlist = (List<HashMap<String, Object>>) resinvoiceMData.get("collectarr");
            List<HashMap<String, Object>> auoms1list = (List<HashMap<String, Object>>) resinvoiceMData.get("collectuoms1arr");

            Double grossWeighSumtotal = Convert.toDouble(resinvoiceMData.get("GrossWeighSumtotal"));
            Double netWeighSumtotal = Convert.toDouble(resinvoiceMData.get("NetWeighSumtotal"));
            Double volumeSumtotal = Convert.toDouble(resinvoiceMData.get("VolumeSumtotal"));
            Double Piecestotal = Convert.toDouble(resinvoiceMData.get("Piecestotal"));




            //获取打印信息
            String objtext = objectData.getObjtext(map);

            //获取出口单证信息
            VIeInvoicesVo vIeInvoicesVo = objectData.getInvoiceData(map);

            //获取贸易国地区中文
            PubCountryx pubCountryx = objectData.getPubCountryx(vIeInvoicesVo.getDiscComm());


            //获取公司信息
            IeInvcontactinfoVo b = (IeInvcontactinfoVo) invContactInfoByInvoiceNo.get("B");
            IeCmpytinfotVo cmpytinfot = objectData.getCmpytinfot(Convert.toInt(b.getContInfoId()));

            //获取附加报关信息
            IeInvoices1Vo ieInvoices1 = objectData.getIeInvoices1(map);

            //保费字段
            String baofei;
            if (StrUtil.equals(vIeInvoicesVo.getDLVTerm(), "CIF") || StrUtil.equals(vIeInvoicesVo.getDLVTerm(), "CFR")) {
                baofei = StrUtil.format("{} {}", NumberUtil.round(ieInvoices1.getEstimInsurFee(), 2), vIeInvoicesVo.getCurrencyCode());
            } else {
                baofei = StrUtil.format("{}", NumberUtil.round(ieInvoices1.getEstimInsurFee(), 2));
            }

            //根据invContactInfoByInvoiceNo B 中的Controlb对印章图进行替换
            String zhang = ((IeInvcontactinfoVo) invContactInfoByInvoiceNo.get("B")).getControlb();
            boolean showzhang = this.switchZhangBg(zhang);


//            IContext context = report.createContext();
            HashMap<String, Object> context = MapUtil.newHashMap();
            context.put("cmpytinfot", cmpytinfot);
            context.put("auomlist", auomlist);
            context.put("auoms1list", auoms1list);
            context.put("invoms", invoms);
            context.put("split", split);
            context.put("contactinfo", invContactInfoByInvoiceNo);
            context.put("objtext", objtext);
            context.put("invo", vIeInvoicesVo);
            context.put("gwtotal", grossWeighSumtotal);
            context.put("nwtotal", netWeighSumtotal);
            context.put("voltotal", volumeSumtotal);
            context.put("piecestotal", Piecestotal);
            context.put("invo1", ieInvoices1);
            context.put("baofei", baofei);
            if(ObjectUtil.isNotEmpty(pubCountryx)){
                context.put("disccommc", pubCountryx.getCountryName());
            }

            context.put("showzhang", showzhang);

            //读取模板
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

    public String createDoxcOnly(Map<String, String> map, HashMap<String, Object> context) throws TemplateException, IOException {

        HashMap<String, Object> copycontext = ObjectUtil.cloneByStream(context);
        //报关单需要将商品进行分片
        List<List<IeInvoicemVo>> split = CollUtil.split((List<IeInvoicemVo>) copycontext.get("invoms"), 4);
        copycontext.put("split", split);
        HashMap<String, Object> invContactInfoByInvoiceNo = objectData.getInvcontactinfo(map);
        //根据invContactInfoByInvoiceNo B 中的Controlb对印章图进行替换
        String zhang = ((IeInvcontactinfoVo) invContactInfoByInvoiceNo.get("B")).getControlb();
        boolean showzhang = this.switchZhangBg(zhang);
        copycontext.put("showzhang", showzhang);
        this.processTpl(this.DOCUMENTPATH, copycontext);
        //输出的docx文件路径
        this.templatePath = Paths.get(DOCX_PATH, "out", map.get("InvoiceNo") + ".docx").toString();
        //输出的pdf文件路径
        this.outputPath = Paths.get(PDF_PATH,"out", map.get("InvoiceNo")+".pdf").toString();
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
