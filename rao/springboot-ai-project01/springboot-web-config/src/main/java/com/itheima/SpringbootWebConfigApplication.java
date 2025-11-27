package com.itheima;

// import com.itheima.utils.AliyunOSSOperator;
// import com.itheima.utils.AliyunOSSProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
// import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringbootWebConfigApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringbootWebConfigApplication.class, args);
    }

    // 不推荐直接在入口文件中定义第三方的bean
    // @Bean
    // public AliyunOSSOperator abc(AliyunOSSProperties aliyunOSSProperties) {
    //     return new AliyunOSSOperator(aliyunOSSProperties);
    // }
}
