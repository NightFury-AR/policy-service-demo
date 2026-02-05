package com.nightfury.policy_cloud_service.demo.test;

import io.micrometer.observation.annotation.Observed;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Service
@Slf4j
public class TestService {

    @Observed(name = "test.greet" , contextualName = "test.greet")
    public Mono<String> greet() {
        log.info("greet !!!!!!!");
        return Mono
                .delay(Duration.ofSeconds(1))
                        .map(aLong ->  "Hello World !!!");
    }
}
