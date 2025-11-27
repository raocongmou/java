package com.honghu.project.ftcsp.wechat.model.query;


import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

@Data
public class VisitPageQuery {

    @JSONField(name = "begin_date")
    private String beginDate;

    @JSONField(name = "end_date")
    private String endDate;

}
