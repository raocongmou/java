package rao.congmou.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import rao.congmou.pojo.Result;

@Slf4j
@RestController
public class SessionController {

    @GetMapping("/c1")
    public Result cookie1(HttpServletResponse response) {
        response.addCookie(new Cookie("rao", "123456"));
        return Result.success();
    }

    @GetMapping("/c2")
    public Result cookie2(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        String result = null;
        for (Cookie cookie : cookies) {
            if (cookie.getName().equals("rao")) {
                result = cookie.getName();
            } else {
                result = null;
            }
        }
        return Result.success(result);
    }

    @GetMapping("/s1")
    public Result session1(HttpSession session) {
        log.info("哈希值:{}", session.hashCode());
        session.setAttribute("888", "999");
        return Result.success();
    }

    @GetMapping("/s2")
    public Result session2(HttpSession session) {
        log.info("哈希值:{}", session.hashCode());
        String result = (String) session.getAttribute("888");
        return Result.success(result);
    }
}
