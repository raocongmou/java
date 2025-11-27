package rao.congmou.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

// 默认拦截所有接口路径
// @WebFilter(urlPatterns = "/*")
@Slf4j
public class DemoFilter implements Filter {

    // 初始化方法 web服务器起的的时候执行 只执行一次
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Filter.super.init(filterConfig);
        log.info("init 初始化方法......");
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        log.info("拦截到了请求......");
        // 放行
        filterChain.doFilter(servletRequest, servletResponse);
    }

    @Override
    public void destroy() {
        // Filter.super.destroy();
        log.info("destroy 销毁的方法......");
    }
}
