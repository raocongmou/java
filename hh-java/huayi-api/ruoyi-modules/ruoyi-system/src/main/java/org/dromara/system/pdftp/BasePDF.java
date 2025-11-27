package org.dromara.system.pdftp;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.ZipUtil;

import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.xdocreport.config.PdfPathConfig;
import org.dromara.common.xdocreport.tools.PdfTools;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public abstract class BasePDF {
    protected PdfPathConfig pdfPathConfig;




    protected String PDF_PATH;
    protected String DOCX_PATH;
    //word原始模板文件
    protected String DOCUMENTPATH;

    protected String templatePath;
    protected String outputPath;
    protected String zhangPath;
    @Autowired
    protected PdfTools pdfTools;

    public String createPDF(Map<String, String> map) {

        // 组装业务数据
        //调用生成docx方法
        if(!FileUtil.exist(DOCUMENTPATH)){
            FileUtil.mkdir(DOCUMENTPATH);
        }
        String docxPath = createDocx(DOCUMENTPATH, map);


        try {
            pdfTools.convertDocxToPdf(templatePath, outputPath);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return outputPath;
//        return templatePath;
    }

    public String processTpl(String inputPath, HashMap<String, Object> context) throws IOException, TemplateException {
        Configuration cfg = new Configuration();
        cfg.setDirectoryForTemplateLoading(new File(inputPath));
        cfg.setDefaultEncoding("UTF-8");
        Template template = cfg.getTemplate("tpl.xml");

        String docxmlPath = Paths.get(DOCUMENTPATH, "document.xml").toString();

        Writer writer = new FileWriter(docxmlPath);
        template.process(context, writer);
        writer.close();

        return docxmlPath;
    }

    /**
     * 切换章 条纹
     * @param zhang
     * @return
     */
    public boolean switchZhangTiao(String zhang) {
        if (ObjectUtil.isEmpty(zhang) || ObjectUtil.equal(zhang, "WW")){
            return false;
        }
        String imgFromPath = "";
        String imgToPath = Paths.get(this.DOCUMENTPATH, "media", "image1.png").toString();
        switch (zhang){
            case "HYJCK":
                imgFromPath = Paths.get(this.zhangPath, "hyjck_fp.png").toString();
                break;
            case "HYGYL":
                imgFromPath = Paths.get(this.zhangPath, "hygyl_fp.png").toString();
                break;
            case "HYFH":
                imgFromPath = Paths.get(this.zhangPath, "hyfh_fp.png").toString();
                break;
            case "HYYG":
                imgFromPath = Paths.get(this.zhangPath, "hyyg_fp.png").toString();
                break;
            case "HYYLT":
                imgFromPath = Paths.get(this.zhangPath, "hyylt_fp.png").toString();
                break;
            case "HYBH":
                imgFromPath = Paths.get(this.zhangPath, "hybh_fp.png").toString();
                break;
        }
        // 执行文件复制并覆盖
        File srcFile = new File(imgFromPath);
        if (srcFile.exists()) {
            // 自动覆盖同名文件
            File result = FileUtil.copy(imgFromPath, imgToPath, true);
            return true;
        }
        return false;

    }

    /**
     * 切换章 报关章
     * @param zhang
     * @return
     */
    public boolean switchZhangBg(String zhang) {
        if (ObjectUtil.isEmpty(zhang) || ObjectUtil.equal(zhang, "WW")){
            return false;
        }
        String imgFromPath = "";
        String imgToPath = Paths.get(this.DOCUMENTPATH, "media", "image1.png").toString();
        switch (zhang){
            case "HYJCK":
                imgFromPath = Paths.get(this.zhangPath, "hyjck_bg.png").toString();
                break;
            case "HYGYL":
                imgFromPath = Paths.get(this.zhangPath, "hygyl_bg.png").toString();
                break;
            case "HYFH":
                imgFromPath = Paths.get(this.zhangPath, "hyfh_bg.png").toString();
                break;
            case "HYYG":
                imgFromPath = Paths.get(this.zhangPath, "hyyg_bg.png").toString();
                break;
            case "HYYLT":
                imgFromPath = Paths.get(this.zhangPath, "hyylt_bg.png").toString();
                break;
            case "HYBH":
                imgFromPath = Paths.get(this.zhangPath, "hybh_bg.png").toString();
                break;
        }
        // 执行文件复制并覆盖
        File srcFile = new File(imgFromPath);
        if (srcFile.exists()) {
            // 自动覆盖同名文件
            File result = FileUtil.copy(imgFromPath, imgToPath, true);
            return true;
        }
        return false;

    }

    public String escapeAmpersand(String xmlContent) {
        return xmlContent.replace("&", "&amp;");
    }

    protected abstract String createDocx(String inputPath, Map<String, String> map);
}
