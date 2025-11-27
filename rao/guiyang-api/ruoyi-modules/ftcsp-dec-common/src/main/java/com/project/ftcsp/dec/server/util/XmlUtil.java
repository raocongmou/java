package com.project.ftcsp.dec.server.util;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.StringReader;

/**
 * @Author
 * @email
 * @Date 2020/9/27 16:08
 * @remark
 **/
public class XmlUtil {

    private final static Logger logger = LoggerFactory.getLogger(XmlUtil.class);

    public static <T> T xmlToBean(String xmlContent, Class<T> clazz) {
        try {
            JAXBContext context = JAXBContext.newInstance(clazz);
            Unmarshaller unmarshaller = context.createUnmarshaller();
            return (T) unmarshaller.unmarshal(new StringReader(xmlContent));
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("处理xml文件出错!{},{},{}",e.getMessage(),e.getLocalizedMessage(),e.getStackTrace());
        }
        return null;

    }

}
