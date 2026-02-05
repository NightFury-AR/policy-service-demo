package com.nightfury.policy_cloud_service.infrastructure.persistence;

import com.nightfury.policy_cloud_service.domain.Policy;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface PolicyRepository
        extends ReactiveCrudRepository<Policy, Long> {

    Mono<Policy> findByPolicyNumber(String policyNumber);
}

