package com.project.etp.hongye.vo.qo;

import com.project.etp.hongye.vo.PageConditionVo;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/4 13:55
 * @Description: TODO
 * @Version 1.0
 ***/
public class BaseListQo {
    protected PageConditionVo page;

    public BaseListQo() {
    }

    @Override
    public String toString() {
        return "BaseListQo{" +
                "page=" + page +
                '}';
    }

    public PageConditionVo getPage() {
        return page;
    }

    public void setPage(PageConditionVo page) {
        this.page = page;
    }
}
