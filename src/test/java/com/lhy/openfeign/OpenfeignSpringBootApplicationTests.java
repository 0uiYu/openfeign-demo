package com.lhy.openfeign;

import com.lhy.openfeign.feign.FeignService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * <p>
 *
 * </p>
 *
 * @author lihaoyu
 * @description:
 * @since 2025/11/11 10:59
 */

@SpringBootTest
@Slf4j
public class OpenfeignSpringBootApplicationTests {

    @Autowired
    private FeignService feignService;

    @Test
    void test(){
        String s = feignService.feignTest1();
        log.info(s);
    }
}
