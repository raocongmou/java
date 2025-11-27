package rao.congmou.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import rao.congmou.interceptor.DemoInterceptor;
import rao.congmou.interceptor.TokenInterceptor;

// @Configuration
@Slf4j
public class WebConfig implements WebMvcConfigurer {

    // @Autowired
    // private DemoInterceptor demoInterceptor;
    //
    // @Autowired
    // private TokenInterceptor tokenInterceptor;
    //
    // @Override
    // public void addInterceptors(InterceptorRegistry registry) {
    //     // registry.addInterceptor(demoInterceptor).addPathPatterns("/**");
    //     registry.addInterceptor(tokenInterceptor).addPathPatterns("/**").excludePathPatterns("/login");
    // }
}
