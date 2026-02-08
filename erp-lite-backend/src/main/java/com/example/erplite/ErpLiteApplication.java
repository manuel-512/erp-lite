package com.example.erplite;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.erplite.modules.*.mapper")
public class ErpLiteApplication {

    public static void main(String[] args) {
        SpringApplication.run(ErpLiteApplication.class, args);
    }
}
