package rao.congmou.filter;

import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import rao.congmou.utils.CurrentHolder;
import rao.congmou.utils.JwtUtils;

import java.io.IOException;

@Slf4j
@WebFilter(urlPatterns = "/*")
public class TokenFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        // 获取路径
        String requestURI = request.getRequestURI();
        // 判断是否是登录请求 如果路径中包含 /login 说明是登录操作 放行
        if(requestURI.contains("/login")) {
            filterChain.doFilter(request, response);
            return;
        }
        // 获取请求头中的token
        String token = request.getHeader("token");
        // 判断token是否存在 如果存不在 说明用户没有登录 返回错误信息(响应401)
        if(token == null || token.isEmpty()) {
            log.info("令牌为空，响应401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        // 如果token存在 校验令牌 颗校验失败 返回错误信息(响应401)
        try {
            Claims claims = JwtUtils.parseToken(token);
            log.info("令牌map对象:{}", claims.get("id"));
            log.info("令牌map对象2:{}", claims.get("id", Integer.class));

            Integer id = Integer.valueOf(claims.get("id").toString());
            // 存进线程局部变量中
            CurrentHolder.setCurrent(id);
        } catch (Exception e) {
            log.info("令牌非法，响应401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        // 校验通过 放行
        log.info("令牌合法，放行");
        // 放行
        filterChain.doFilter(request, response);

        // 删除ThreadLocal中的数据
        CurrentHolder.remove();
    }
}
