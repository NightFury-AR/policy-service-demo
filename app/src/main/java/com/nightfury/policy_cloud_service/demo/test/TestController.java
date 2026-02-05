package com.nightfury.policy_cloud_service.demo.test;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@Slf4j
public class TestController {

    @Autowired TestService testService;

    @GetMapping("/test" )
    public Mono<String> test() {
        log.info("test controller called");
        return testService.greet();
    }
}
