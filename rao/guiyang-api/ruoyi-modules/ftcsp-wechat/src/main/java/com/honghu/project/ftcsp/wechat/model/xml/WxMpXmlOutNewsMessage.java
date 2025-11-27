package com.honghu.project.ftcsp.wechat.model.xml;


import com.honghu.project.ftcsp.wechat.model.xml.util.XStreamCDataConverter;
import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamConverter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @Author: wizard
 * @Time: 2019/11/26 13:38
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark:
 */
@XStreamAlias("xml")
public class WxMpXmlOutNewsMessage extends WxMpXmlOutMessage {
    private static final long serialVersionUID = -4604402850905714772L;
    @XStreamAlias("Articles")
    protected final List<Item> articles = new ArrayList();
    @XStreamAlias("ArticleCount")
    protected int articleCount;

    public WxMpXmlOutNewsMessage() {
        this.msgType = "news";
    }

    public void addArticle(Item item) {
        this.articles.add(item);
        this.articleCount = this.articles.size();
    }

    public List<Item> getArticles() {
        return this.articles;
    }

    public int getArticleCount() {
        return this.articleCount;
    }

    public void setArticleCount(int articleCount) {
        this.articleCount = articleCount;
    }

    @Override
    public String toString() {
        return "WxMpXmlOutNewsMessage(articles=" + this.getArticles() + ", articleCount=" + this.getArticleCount() + ")";
    }

    @XStreamAlias("item")
    public static class Item implements Serializable {
        private static final long serialVersionUID = -4971456355028904754L;
        @XStreamAlias("Title")
        @XStreamConverter(XStreamCDataConverter.class)
        private String title;
        @XStreamAlias("Description")
        @XStreamConverter(XStreamCDataConverter.class)
        private String description;
        @XStreamAlias("PicUrl")
        @XStreamConverter(XStreamCDataConverter.class)
        private String picUrl;
        @XStreamAlias("Url")
        @XStreamConverter(XStreamCDataConverter.class)
        private String url;

        public Item() {
        }

        public String getTitle() {
            return this.title;
        }

        public String getDescription() {
            return this.description;
        }

        public String getPicUrl() {
            return this.picUrl;
        }

        public String getUrl() {
            return this.url;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public void setPicUrl(String picUrl) {
            this.picUrl = picUrl;
        }

        public void setUrl(String url) {
            this.url = url;
        }


        @Override
        public String toString() {
            return "WxMpXmlOutNewsMessage.Item(title=" + this.getTitle() + ", description=" + this.getDescription() + ", picUrl=" + this.getPicUrl() + ", url=" + this.getUrl() + ")";
        }
    }
}
