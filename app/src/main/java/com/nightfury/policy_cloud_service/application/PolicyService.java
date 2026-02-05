package com.nightfury.policy_cloud_service.application;

import com.nightfury.policy_cloud_service.domain.Policy;
import com.nightfury.policy_cloud_service.infrastructure.persistence.PolicyRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.micrometer.observation.annotation.Observed;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Slf4j
@Service
public class PolicyService {

    private final PolicyRepository repository;

    public PolicyService(PolicyRepository repository) {
        this.repository = repository;
    }

    @CircuitBreaker(name = "policyService")
    @Retry(name = "policyService")
    public Mono<Policy> createPolicy(String policyNumber, String holderName) {
        return repository.findByPolicyNumber(policyNumber)
                .flatMap(existing ->
                        Mono.<Policy>error(
                                new IllegalStateException("Duplicate policy")))
                .switchIfEmpty(
                        repository.save(new Policy(policyNumber, holderName))
                                .doOnSuccess(p ->
                                        log.info("Policy created {}", p.getId()))
                );
    }

    @Observed(name = "policy.service.call")
    public Flux<Policy> getAllPolicies() {
        log.info("Fetching all policies");
        return repository
                .findAll()
                .doFinally(signalType -> log.info("All policies fetched"));
    }
}


