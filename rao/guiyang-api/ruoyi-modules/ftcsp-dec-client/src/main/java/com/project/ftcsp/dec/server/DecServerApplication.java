package com.project.ftcsp.dec.server;

import com.baomidou.mybatisplus.autoconfigure.MybatisPlusAutoConfiguration;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
    (exclude = {
    DataSourceAutoConfiguration.class,
    MybatisPlusAutoConfiguration.class
})
public class DecServerApplication implements CommandLineRunner {
    public static void main(String[] args) {
        SpringApplication.run(DecServerApplication.class, args);
    }
    @Override
    public void run(String... args) throws Exception {
        Thread.currentThread().join();
    }




}
