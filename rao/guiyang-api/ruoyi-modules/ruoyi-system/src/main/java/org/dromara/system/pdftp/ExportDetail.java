package org.dromara.system.pdftp;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.ZipUtil;
import freemarker.core.ParseException;
import freemarker.template.*;
import org.dromara.common.xdocreport.config.PdfPathConfig;
import org.dromara.common.xdocreport.service.CommonPDFService;
import org.dromara.system.domain.vo.*;
import org.dromara.system.enums.PDFTypeEnum;
import org.dromara.system.pdftp.data.InvoicesData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service("exportDetail")
public class ExportDetail extends BasePDF implements CommonPDFService {

    public ExportDetail(PdfPathConfig pdfPathConfig) {
        this.pdfPathConfig = pdfPathConfig; // 手动注入
        initPaths();
    }

    private void initPaths() {
        String basePath = pdfPathConfig.getBasePath();
        this.PDF_PATH = Paths.get(basePath, "pdf", PDFTypeEnum.EXPORT_DETAIL.getCode()).toString();
        this.DOCX_PATH = Paths.get(basePath, "docx", PDFTypeEnum.EXPORT_DETAIL.getCode()).toString();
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


            //报关单需要将商品进行分片
            List<List<IeInvoicemVo>> split = CollUtil.split(invoms, 8);

            //体积单位 获取第一个商品的体积单位
            String volumeUOMS = "";
            if (CollUtil.isNotEmpty(invoms)) {
                volumeUOMS = ObjectUtil.isNotEmpty(invoms.get(0).getVolumeUOMS()) ? invoms.get(0).getVolumeUOMS() : invoms.get(0).getVolumeUom();
            }

            //根据invContactInfoByInvoiceNo B 中的Controlb对印章图进行替换
            String zhang = ((IeInvcontactinfoVo) invContactInfoByInvoiceNo.get("B")).getControlb();
            boolean showzhang = this.switchZhangTiao(zhang);

            HashMap<String, Object> context = MapUtil.newHashMap();

            context.put("split", split);
            context.put("cmpytinfot", cmpytinfot);
            context.put("auomlist", auomlist);
            context.put("auoms1list", auoms1list);
            context.put("invoms", invoms);
            context.put("contactinfo", invContactInfoByInvoiceNo);
            context.put("gwtotal", grossWeighSumtotal);
            context.put("nwtotal", netWeighSumtotal);
            context.put("voltotal", volumeSumtotal);
            context.put("piecestotal", Piecestotal);
//            context.put("objtext", objtext);
            context.put("invo", vIeInvoicesVo);
            context.put("invo1", ieInvoices1);
            context.put("subpricetotal", Convert.toDouble(resinvoiceMData.get("SubPricetotal")));
            context.put("volumeUOMS", volumeUOMS);
            context.put("showzhang", showzhang);


            //读取模板
            //创建freemarker
            //创建freemarker
            String docxmlPath = this.processTpl(inputPath, context);
            //输出的docx文件路径
            this.templatePath = Paths.get(DOCX_PATH, "out", map.get("InvoiceNo") + ".docx").toString();
            //输出的pdf文件路径
            this.outputPath = Paths.get(PDF_PATH, "out", map.get("InvoiceNo") + ".pdf").toString();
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

        HashMap<String, Object> invContactInfoByInvoiceNo = objectData.getInvcontactinfo(map);
        String zhang = ((IeInvcontactinfoVo) invContactInfoByInvoiceNo.get("B")).getControlb();
        boolean showzhang = this.switchZhangTiao(zhang);


        //报关单需要将商品进行分片
        List<List<IeInvoicemVo>> split = CollUtil.split((List<IeInvoicemVo>) copycontext.get("invoms"), 8);
        copycontext.put("split", split);
        copycontext.put("showzhang", showzhang);
        this.processTpl(this.DOCUMENTPATH, copycontext);
        //输出的docx文件路径
        this.templatePath = Paths.get(DOCX_PATH, "out", map.get("InvoiceNo") + ".docx").toString();
        //输出的pdf文件路径
        this.outputPath = Paths.get(PDF_PATH, "out", map.get("InvoiceNo") + ".pdf").toString();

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
