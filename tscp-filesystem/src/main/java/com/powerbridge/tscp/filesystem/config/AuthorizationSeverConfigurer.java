package com.powerbridge.tscp.filesystem.config;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
//import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.http.HttpMethod;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.common.DefaultOAuth2AccessToken;
import org.springframework.security.oauth2.common.OAuth2AccessToken;
import org.springframework.security.oauth2.config.annotation.configurers.ClientDetailsServiceConfigurer;
import org.springframework.security.oauth2.config.annotation.web.configuration.AuthorizationServerConfigurerAdapter;
import org.springframework.security.oauth2.config.annotation.web.configuration.EnableAuthorizationServer;
import org.springframework.security.oauth2.config.annotation.web.configurers.AuthorizationServerEndpointsConfigurer;
import org.springframework.security.oauth2.config.annotation.web.configurers.AuthorizationServerSecurityConfigurer;
import org.springframework.security.oauth2.provider.OAuth2Authentication;
import org.springframework.security.oauth2.provider.token.TokenStore;
import org.springframework.security.oauth2.provider.token.store.JwtAccessTokenConverter;
import org.springframework.security.oauth2.provider.token.store.JwtTokenStore;
import org.springframework.security.oauth2.provider.token.store.KeyStoreKeyFactory;
import org.springframework.security.oauth2.provider.token.store.redis.RedisTokenStore;
import org.apache.commons.lang3.StringUtils;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author: wizard
 * @Time: 2019/10/10 8:45
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark:
 */
@Configuration
@EnableAuthorizationServer
public class AuthorizationSeverConfigurer extends AuthorizationServerConfigurerAdapter {
    //@Autowired
    //DataSource dataSource;
//    @Autowired
//    RedisConnectionFactory factory;

    //@Value("${jks.key.password}")
    private String jksKeyPwd = "SAQLOE23773oieamcjgjhghsafrig";
    //@Value("${jks.store.password}")
    private String jksStorePwd = "843jfahKAklsdieuxvkZFAHQ378";

    @Bean
    public PasswordEncoder bCryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Override
    public void configure(AuthorizationServerSecurityConfigurer oauthServer) throws Exception {
        oauthServer.tokenKeyAccess("permitAll()").checkTokenAccess("isAuthenticated()").
                allowFormAuthenticationForClients();
    }

    @Override
    public void configure(ClientDetailsServiceConfigurer clients) throws Exception {
        // 读数据库
        //clients.jdbc(dataSource);
        // 默认ClientId跟secret
        clients.inMemory().withClient("APP").
                secret(bCryptPasswordEncoder().encode("123456"))
                .accessTokenValiditySeconds(604800)
                .authorizedGrantTypes("client_credentials", "password", "refresh_token").scopes("all");
    }

    @Override
    public void configure(AuthorizationServerEndpointsConfigurer endpoints) throws Exception {
        endpoints.tokenStore(tokenStore()).tokenEnhancer(jwtTokenEnhancer())
                .allowedTokenEndpointRequestMethods(HttpMethod.GET, HttpMethod.POST);
    }

    @Bean
    public TokenStore tokenStore() {
        return new JwtTokenStore(jwtTokenEnhancer());
    }

    @Bean
    protected JwtAccessTokenConverter jwtTokenEnhancer() {
        KeyStoreKeyFactory keyStoreKeyFactory = new KeyStoreKeyFactory(new ClassPathResource("uaa.jks"), jksStorePwd.toCharArray());
        JwtAccessTokenConverter converter = new JwtAccessTokenConverter() {
            @Override
            public OAuth2AccessToken enhance(OAuth2AccessToken accessToken, OAuth2Authentication authentication) {
                String grantType = authentication.getOAuth2Request().getRequestParameters().get("grant_type");
                if (StringUtils.isNoneBlank(grantType) && grantType.equals("client_credentials")) {
                    OAuth2AccessToken enhancedToken = super.enhance(accessToken, authentication);
                    String clientId = authentication.getPrincipal().toString();
                    final Map<String, Object> additionalInfo = new HashMap<>();
                    additionalInfo.put("clientId", clientId);
                    ((DefaultOAuth2AccessToken) enhancedToken).setAdditionalInformation(additionalInfo);
                    return enhancedToken;
                }
                OAuth2AccessToken enhancedToken = super.enhance(accessToken, authentication);
                return enhancedToken;
            }

        };

        converter.setKeyPair(keyStoreKeyFactory.getKeyPair("uaa_powerbridge", jksKeyPwd.toCharArray()));

        return converter;
    }


}