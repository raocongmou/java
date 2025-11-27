package org.dromara.gateway;

import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

/**
 * @author hudongdong
 * @version 1.0
 * @date 2025/5/21
 */
public class RuoYiAuthServletInitializer extends SpringBootServletInitializer {

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application)
    {
        return application.sources(RuoYiAuthServletInitializer.class);
    }
}
