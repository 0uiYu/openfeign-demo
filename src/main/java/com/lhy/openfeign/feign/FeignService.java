package com.lhy.openfeign.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * <p>
 *
 * </p>
 *
 * @author lihaoyu
 * @description:
 * @since 2025/11/11 10:50
 */
@FeignClient(name = "feign-service-111", url = "http://120.24.30.157:8080")
public interface FeignService {

    @GetMapping("/user/test")
    String feignTest1();
}
