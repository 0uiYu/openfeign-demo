package com.lhy.openfeign;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * <p>
 *
 * </p>
 *
 * @author lihaoyu
 * @description:
 * @since 2025/11/11 10:45
 */
@SpringBootApplication
@EnableFeignClients(basePackages = "com.lhy.openfeign.feign")
public class OpenfeignSpringBootApplication {
    public static void main(String[] args) {
        SpringApplication.run(OpenfeignSpringBootApplication.class,args);
    }
}