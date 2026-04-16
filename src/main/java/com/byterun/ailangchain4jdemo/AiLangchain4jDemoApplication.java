package com.byterun.ailangchain4jdemo;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.byterun.ailangchain4jdemo.mapper")
public class AiLangchain4jDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiLangchain4jDemoApplication.class, args);
    }

}
