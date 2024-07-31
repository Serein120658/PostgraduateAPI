package cn.postgraduate.postgraduateapi.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan("cn.postgraduate.postgraduateapi.pojo.mapper")
public class MybatisConfig {
}
