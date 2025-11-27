package com.honghu.project.ftcsp.wechat.model.xml.util;

import com.honghu.project.ftcsp.wechat.model.xml.WxMpXmlMessage;
import com.honghu.project.ftcsp.wechat.model.xml.WxMpXmlOutMessage;
import com.honghu.project.ftcsp.wechat.model.xml.WxMpXmlOutNewsMessage;
import com.honghu.project.ftcsp.wechat.model.xml.WxMpXmlOutTextMessage;
import com.thoughtworks.xstream.XStream;

import java.io.InputStream;
import java.util.*;

/**
 * @Author: wizard
 * @Time: 2019/11/26 13:37
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark:
 */
public class XStreamTransformer {

    private static final Map<Class<?>, XStream> CLASS_2_XSTREAM_INSTANCE = new HashMap();

    public XStreamTransformer() {
    }

    public static <T> T fromXml(Class<T> clazz, String xml) {
        T object = (T) ((XStream) CLASS_2_XSTREAM_INSTANCE.get(clazz)).fromXML(xml);
        return object;
    }

    public static <T> T fromXml(Class<T> clazz, InputStream is) {
        T object = (T) ((XStream) CLASS_2_XSTREAM_INSTANCE.get(clazz)).fromXML(is);
        return object;
    }

    public static <T> String toXml(Class<? extends WxMpXmlOutMessage> clazz, WxMpXmlOutMessage object) {
        return ((XStream) CLASS_2_XSTREAM_INSTANCE.get(clazz)).toXML(object);
    }

    public static void register(Class<?> clz, XStream xStream) {
        CLASS_2_XSTREAM_INSTANCE.put(clz, xStream);
    }

    private static void registerClass(Class<?> clz) {
        XStream xstream = XStreamInitializer.getInstance();
        xstream.processAnnotations(clz);
        xstream.processAnnotations(getInnerClasses(clz));
        if (clz.equals(WxMpXmlMessage.class)) {
            xstream.aliasField("MsgID", WxMpXmlMessage.class, "msgId");
        }

        register(clz, xstream);
    }

    private static Class<?>[] getInnerClasses(Class<?> clz) {
        Class<?>[] innerClasses = clz.getClasses();
        if (innerClasses == null) {
            return null;
        } else {
            List<Class<?>> result = new ArrayList();
            result.addAll(Arrays.asList(innerClasses));
            Class[] var3 = innerClasses;
            int var4 = innerClasses.length;

            for (int var5 = 0; var5 < var4; ++var5) {
                Class<?> inner = var3[var5];
                Class<?>[] innerClz = getInnerClasses(inner);
                if (innerClz != null) {
                    result.addAll(Arrays.asList(innerClz));
                }
            }

            return (Class[]) result.toArray(new Class[0]);
        }
    }

    static {
        registerClass(WxMpXmlMessage.class);
        registerClass(WxMpXmlOutTextMessage.class);
        registerClass(WxMpXmlOutNewsMessage.class);
    }
}
