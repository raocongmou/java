package rao.congmou.controller.entity;

import lombok.Data;

@Data
public class RequestEntity {
    private String requestURI;
    private String paramsString;
    private String requestURL;
    private String protocol;
    private String requestMethid;
}
