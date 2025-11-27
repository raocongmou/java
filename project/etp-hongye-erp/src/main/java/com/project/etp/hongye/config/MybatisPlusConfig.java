package com.project.etp.hongye.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @Author: 刘胜
 * @DateTime: 2021/7/20 19:50
 * @e-mail: it.wizard@foxmail.com
 * @Description: 定义分页查询的配置
 */
@Configuration
@MapperScan("com.project.etp.hongye.mapper")
public class MybatisPlusConfig {


    /**
     * 分页的配置
     *
     * @return
     */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        DbType dbType = DbType.getDbType("sqlserver2005");
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(dbType));
        return interceptor;
    }
}
