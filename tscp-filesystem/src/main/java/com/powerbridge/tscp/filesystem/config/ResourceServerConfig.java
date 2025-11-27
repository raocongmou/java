package com.powerbridge.tscp.filesystem.config;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.config.annotation.web.configuration.EnableResourceServer;
import org.springframework.security.oauth2.config.annotation.web.configuration.ResourceServerConfigurerAdapter;
import org.springframework.security.oauth2.config.annotation.web.configurers.ResourceServerSecurityConfigurer;
import org.springframework.security.oauth2.provider.token.DefaultTokenServices;
import org.springframework.security.oauth2.provider.token.TokenStore;

/**
 * @Author: wizard
 * @Time: 2019/10/10 8:47
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark:
 */
@Configuration
@EnableResourceServer
public class ResourceServerConfig extends ResourceServerConfigurerAdapter {
    @Autowired
    private TokenStore tokenStore;

    @Override
    public void configure(final HttpSecurity http) throws Exception {
        http.csrf().disable()
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and().authorizeRequests()
                .antMatchers("/v2/api-docs", "/health", "/swagger-ui.html", "/swagger-resources/**", "/webjars/**").permitAll()   // 指定swagger不需要拦截
                //  .antMatchers("/ccpManifest/list/**/export", "/ccpExportShipping/pub/getEntrustInfo", "/ccpShipDatePub/**").permitAll() // 不需要拦截的控制器
//                .antMatchers("/getIeInvoicesDetail/**",
//                        "/getIeInvoicesList/**",
//                        "/getChargetList/**",
////                        "/download/**",
//                        "/getPaymentList/**").authenticated() // 需要拦截的控制器
                .anyRequest().permitAll();
    }

    @Override
    public void configure(ResourceServerSecurityConfigurer config) {
        config.tokenServices(tokenServices());
    }

    @Bean
    @Primary
    public DefaultTokenServices tokenServices() {
        final DefaultTokenServices defaultTokenServices = new DefaultTokenServices();
        defaultTokenServices.setTokenStore(tokenStore);
        return defaultTokenServices;
    }
}

