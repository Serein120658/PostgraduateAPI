package cn.postgraduate.postgraduateapi.base.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan("cn.postgraduate.postgraduateapi.*.mapper")
public class MybatisConfig {
}
