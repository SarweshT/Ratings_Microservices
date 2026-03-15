package com.microservices.user.feign;

import com.microservices.user.dto.Rating;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;

@FeignClient(name = "RATING-SERVICE")
public interface RatingServiceClient {
    
    @GetMapping("/ratings/users/{userId}")
    @CircuitBreaker(name = "ratingService", fallbackMethod = "getRatingsByUserIdFallback")
    @Retry(name = "ratingService")
    @RateLimiter(name = "ratingService")
    List<Rating> getRatingsByUserId(@PathVariable String userId);
    
    default List<Rating> getRatingsByUserIdFallback(String userId, Exception ex) {
        return new ArrayList<>();
    }
}
