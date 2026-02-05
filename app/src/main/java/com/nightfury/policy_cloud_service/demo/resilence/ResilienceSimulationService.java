package com.nightfury.policy_cloud_service.demo.resilence;

import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import io.micrometer.observation.annotation.Observed;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.time.Duration;

@Service
@Slf4j
public class ResilienceSimulationService {

    @CircuitBreaker(name = "simulationService", fallbackMethod = "cbFallback")
    public Mono<String> failure() {
        // The lambda here acts as the 'gatekeeper'
        return Mono.fromCallable(this::performBusinessLogic)
                .then(Mono.error(new RuntimeException("Simulated failure")));
    }

    private String performBusinessLogic() {
        log.info("🔥 This only logs if permitted!");
        return "start";
    }


    @Retry(name = "simulationService")
    public Mono<String> retryFailure() {
        return Mono.fromCallable(() -> {
            log.info("🔁 Retrying inside callable...");
            // Throwing the exception here triggers the error signal automatically
            throw new RuntimeException("Retry failure");
        });
    }

    @TimeLimiter(name = "simulationService")
    public Mono<String> delay(long millis) {
        log.info("⏱️ Delayed response {}", millis);
        return Mono
                .delay(Duration.ofMillis(millis))
                .map(v -> "Completed after delay")
                .subscribeOn(Schedulers.boundedElastic());
    }

    @Bulkhead(name = "simulationService", type = Bulkhead.Type.SEMAPHORE)
    @Observed(name = "demo.bulkhead")
    public Mono<String> bulkhead() {
        log.info("🚦 Bulkhead call");
        return Mono.delay(Duration.ofSeconds(1))
                .map(v -> "Bulkhead OK");
    }

    /* ---------- FALLBACK ---------- */

    public Mono<String> cbFallback(Throwable ex) {
        log.warn("⚠️ Circuit breaker fallback executed", ex);
        return Mono.just("CIRCUIT BREAKER FALLBACK");
    }


}

