package org.dromara.common.xdocreport.config;

import lombok.Data;
import org.jodconverter.core.office.OfficeException;
import org.jodconverter.core.office.OfficeManager;
import org.jodconverter.local.office.LocalOfficeManager;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

/**
 * <b>请输入名称</b>
 * <pre>
 * 描述<br/>
 * 作用：；<br/>
 * 限制：；<br/>
 * </pre>
 *
 * @author 陈洋（1275）
 * @date 2025/1/14 15:55
 */
@Configuration
@ConfigurationProperties(prefix = "pdf-path")
@Data
public class PdfPathConfig {


    public String getBasePath() {
        if (System.getProperty("os.name").toLowerCase().contains("linux")) {
            basePath = "/www/pdftp";
        } else {
            basePath = "D:\\pdftpgy";
        }
        return basePath;
    }

    private String basePath;




    private Map<String, String> common;

    private Map<String, String> purchaseContract;


    private Map<String, String> settlementExport;


//    @Value("${libreoffice-home}")
//    private String libreofficeHome;


}
