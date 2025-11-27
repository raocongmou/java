package org.dromara.common.xdocreport.service;

import java.util.Map;


/**
*
 * @description:  常用单据pdf公共接口
 * @author: 陈洋(1275)
 * @date: 2025/1/16 13:36
 * @param:
 * @return:
 */
public interface CommonPDFService {


    /**
    *
     * @description:  是将word.docx文档转换生成对应的pdf文件
     * @author: 陈洋(1275)
     * @date: 2025/1/14 17:54
     * @param: [map]
     * @return: java.lang.String  返回pdf文件的地址
     */
    String createPDF( Map<String,String> map);


    /**
    *
     * @description:  生成具体的word.docx文件的业务方法，使用的是XDOCReport组件生成
     * @author: 陈洋(1275)
     * @date: 2025/1/14 17:53
     * @param: [inputPath, map]
     * @return: java.lang.String 返回docx文档的地址
     */
    String createDocx(String inputPath, Map<String,String> map);
}
