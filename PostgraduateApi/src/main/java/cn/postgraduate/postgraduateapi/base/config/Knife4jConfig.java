package cn.postgraduate.postgraduateapi.base.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Knife4jConfig {

    // 配置 OpenAPI 文档基本信息
    @Bean
    public OpenAPI createOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        // 文档标题
                        .title("postgraduate项目")
                        // 文档描述信息
                        .description("postgraduate项目在线API文档")
                        // 文档版本号
                        .version("1.0")
                        .contact(new Contact()
                                .name("postgraduate")
                                .email("serein12658@gmail.com")));
    }

    // 配置扫描的接口分组
    @Bean
    public GroupedOpenApi defaultApi() {
        return GroupedOpenApi.builder()
                .group("default")
                .packagesToScan("cn.postgraduate.postgraduateapi")
                .pathsToMatch("/**")
                .build();
    }
}