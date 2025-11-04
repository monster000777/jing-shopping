package com.jingling.mall.core;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.jingling.mall"})
public class MallCoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(MallCoreApplication.class, args);
    }
}