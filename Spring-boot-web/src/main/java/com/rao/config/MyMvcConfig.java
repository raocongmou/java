package com.rao.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class MyMvcConfig implements WebMvcConfigurer {
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/").setViewName("index");
        registry.addViewController("/index.html").setViewName("index");
        registry.addViewController("/main.html").setViewName("dashboard");
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginHandlerInteceptor())
                .addPathPatterns("/**") //拦截所有的请求
                .excludePathPatterns("/index.html", "/", "/user/login",
                        "/css/*", "/brand/*", "/dist/*", "/docs.4.0/*",
                        "/fonts/*",
                        "/img/*", "/js/*", "/SCSS/*", "/dashboard.css", "/signin.css"); // 排除一些请求不拦截
    }
}
