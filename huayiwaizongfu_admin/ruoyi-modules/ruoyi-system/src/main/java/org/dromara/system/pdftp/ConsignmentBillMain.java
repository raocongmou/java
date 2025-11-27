package org.dromara.system.pdftp;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.core.util.ZipUtil;
import freemarker.template.TemplateException;
import org.dromara.common.xdocreport.config.PdfPathConfig;
import org.dromara.common.xdocreport.service.CommonPDFService;
import org.dromara.system.domain.vo.*;
import org.dromara.system.enums.PDFTypeEnum;
import org.dromara.system.pdftp.data.InvoicesData;
import org.dromara.system.service.VIeInvoicesService;
import org.dromara.system.tools.NumberToWordsConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service("consignmentBillMain")
public class ConsignmentBillMain extends BasePDF implements CommonPDFService {


    @Autowired
    private VIeInvoicesService vieInvoicesService;



    @Autowired
    public ConsignmentBillMain(PdfPathConfig pdfPathConfig) {
        this.pdfPathConfig = pdfPathConfig; // 手动注入
        initPaths();
    }

    private void initPaths() {
        String basePath = pdfPathConfig.getBasePath();
        this.PDF_PATH = Paths.get(basePath, "pdf", PDFTypeEnum.CONSIGNMENTBILLMAIN.getCode()).toString();
        this.DOCX_PATH = Paths.get(basePath, "docx", PDFTypeEnum.CONSIGNMENTBILLMAIN.getCode()).toString();
        this.DOCUMENTPATH = Paths.get(DOCX_PATH, "tpl", "word").toString();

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


//            FieldsMetadata invom = report.createFieldsMetadata();
            //获取商品明细

            HashMap<String, Object> resinvoiceMData = objectData.getInvoiceMData(map);

            List<IeInvoicemVo> invoms = BeanUtil.copyToList(Convert.toList(resinvoiceMData.get("ieInvoicemVos")), IeInvoicemVo.class);
            List<HashMap<String, Object>> auomlist = (List<HashMap<String, Object>>) resinvoiceMData.get("collectarr");
            List<HashMap<String, Object>> auoms1list = (List<HashMap<String, Object>>) resinvoiceMData.get("collectuoms1arr");

            Double grossWeighSumtotal = Convert.toDouble(resinvoiceMData.get("GrossWeighSumtotal"));
            Double netWeighSumtotal = Convert.toDouble(resinvoiceMData.get("NetWeighSumtotal"));
            Double volumeSumtotal = Convert.toDouble(resinvoiceMData.get("VolumeSumtotal"));
            Double piecestotal = Convert.toDouble(resinvoiceMData.get("Piecestotal"));

            //获取打印信息
            String objtext = objectData.getObjtext(map);

            //获取出口单证信息
            VIeInvoicesVo vIeInvoicesVo = objectData.getInvoiceData(map);
            //获取公司信息
            IeInvcontactinfoVo b = (IeInvcontactinfoVo) invContactInfoByInvoiceNo.get("B");
            IeCmpytinfotVo cmpytinfot = objectData.getCmpytinfot(Convert.toInt(b.getContInfoId()));

            //获取附加报关信息
            IeInvoices1Vo ieInvoices1 = objectData.getIeInvoices1(map);
            //总件数的英文大写
            String piecestotalWords = StrUtil.format("TOTAL PACKEDIN {} ONLY",NumberToWordsConverter.convert(piecestotal));
//            IContext context = report.createContext();

            String volumeUOMS = "立方米";



            HashMap<String, Object> context = MapUtil.newHashMap();
            context.put("cmpytinfot", cmpytinfot);
            context.put("auomlist", auomlist);
            context.put("auoms1list", auoms1list);
            context.put("invoms", invoms);
            context.put("contactinfo", invContactInfoByInvoiceNo);

            context.put("objtext", objtext);
            context.put("invo", vIeInvoicesVo);
            context.put("invo1", ieInvoices1);
            context.put("gwtotal", grossWeighSumtotal);
            context.put("nwtotal", netWeighSumtotal);
            context.put("voltotal", volumeSumtotal);
            context.put("piecestotalWords", piecestotalWords);
            context.put("subpricetotal", Convert.toDouble(resinvoiceMData.get("SubPricetotal")));
            context.put("volumeUOMS", volumeUOMS);


            //读取模板
            //创建freemarker
            //创建freemarker
            String docxmlPath = this.processTpl(inputPath, context);

            //设置生成的docx文件的路径
            this.templatePath = Paths.get(DOCX_PATH, "out", map.get("InvoiceNo")+".docx").toString();
            //设置生成的pdf文件的路径
            this.outputPath = Paths.get(PDF_PATH, "out", map.get("InvoiceNo") + ".pdf").toString();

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
}
