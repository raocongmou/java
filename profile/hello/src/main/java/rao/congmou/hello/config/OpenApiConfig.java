package rao.congmou.hello.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        // 配置服务器地址（适用于多环境）
        Server devServer = new Server();
        devServer.setUrl("http://localhost:81");
        devServer.setDescription("开发环境");

        Server prodServer = new Server();
        prodServer.setUrl("https://api.yourdomain.com");
        prodServer.setDescription("生产环境");

        // 配置联系人和许可证信息
        Contact contact = new Contact();
        contact.setEmail("developer@example.com");
        contact.setName("开发者");
        contact.setUrl("https://example.com");

        License mitLicense = new License().name("MIT License").url("https://choosealicense.com/licenses/mit/");

        // 构建 Info 对象
        Info info = new Info()
                .title("企业级项目管理API")
                .version("1.0")
                .contact(contact)
                .description("该API提供了企业级项目管理的所有接口。")
                .termsOfService("https://example.com/terms")
                .license(mitLicense);

        // 构建最终的 OpenAPI 对象
        return new OpenAPI()
                .info(info)
                .servers(List.of(devServer, prodServer)); // 可以配置多个服务器地址
    }
}