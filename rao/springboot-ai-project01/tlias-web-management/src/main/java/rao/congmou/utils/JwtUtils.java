package rao.congmou.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.Map;

public class JwtUtils {

    // 密钥, 用于签名和解析JWT令牌
    private static final String SECRET_KEY = "cmFv";

    // 令牌过期时间（3小时）
    private static final long EXPIRATION_TIME = 3 * 60 * 60 * 1000; // 3小时（毫秒）

    /**
     * 生成JWT令牌
     *
     * @param dataMap 令牌自定义负载信息
     * @return 生成的JWT令牌
     */
    public static String generateToken(Map<String, Object> dataMap) {
        return Jwts.builder()
                .setClaims(dataMap)  // 设置负载信息
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))  // 设置过期时间（3小时）
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)  // 设置签名算法与密钥
                .compact();  // 生成JWT令牌
    }

    /**
     * 解析JWT令牌
     *
     * @param token 需要解析的JWT令牌
     * @return 解析后的Claims
     * @throws Exception 如果令牌解析失败或过期，抛出异常
     */
    public static Claims parseToken(String token) throws Exception {
        return Jwts.parser()
                .setSigningKey(SECRET_KEY)  // 设置密钥
                .parseClaimsJws(token)  // 解析JWT令牌
                .getBody();  // 获取负载信息（Claims）
    }

    public static void main(String[] args) {
        // 测试生成JWT
        Map<String, Object> dataMap = Map.of("id", 1, "username", "admin");
        String jwt = generateToken(dataMap);
        System.out.println("Generated JWT: " + jwt);

        // 测试解析JWT
        try {
            Claims claims = parseToken(jwt);
            System.out.println("Parsed Claims: " + claims);
        } catch (Exception e) {
            System.out.println("Token is invalid or expired.");
        }
    }
}
