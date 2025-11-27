package rao.congmou.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.log4j.Logger;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import rao.congmou.controller.entity.RequestEntity;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/http")
public class RequestController {

    private final Logger logger = Logger.getLogger(RequestController.class);

    @RequestMapping("/request")
    public List<RequestEntity> request(HttpServletRequest httpServletRequest) {
        logger.info(httpServletRequest);
        RequestEntity requestEntity = new RequestEntity();
        String requestURI = httpServletRequest.getRequestURI();
        String paramsString = httpServletRequest.getQueryString();
        StringBuffer requestURL = httpServletRequest.getRequestURL();
        String requestMethod = httpServletRequest.getMethod();
        String protocol = httpServletRequest.getProtocol();
        requestEntity.setRequestURI(requestURI);
        requestEntity.setRequestURL(requestURL.toString());
        requestEntity.setParamsString(paramsString);
        requestEntity.setRequestMethid(requestMethod);
        requestEntity.setProtocol(protocol);
        List<RequestEntity> list = new ArrayList<RequestEntity>();
        list.add(requestEntity);
        return list;
    }

    @RequestMapping("/response")
    public void response(HttpServletResponse httpServletResponse) throws IOException {
        logger.info(httpServletResponse);
        httpServletResponse.setHeader("rao", "123");
        httpServletResponse.setStatus(400);
        // 设置响应体
        httpServletResponse.getWriter().write("<h1>404 Not Found</h1>");
    }

    @RequestMapping("response2")
    public ResponseEntity<String> response2() {
        return ResponseEntity.status(200).header("name", "rao").body("<h1>200 OK</h1>");
    }
}
