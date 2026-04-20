package com.byterun.ailangchain4jdemo;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import com.byterun.ailangchain4jdemo.part1.rag.PineconeProperties;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@MapperScan(value = {"com.byterun.ailangchain4jdemo.mapper",
        "com.byterun.ailangchain4jdemo.part2.lostsystem.mapper"})
public class AiLangchain4jDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiLangchain4jDemoApplication.class, args);
    }

    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL)); // 如果配置多个插件, 切记分页最后添加
        return interceptor;
    }

    @Bean
    public PineconeProperties pineconeProperties() {
        return new PineconeProperties();
    }
}
