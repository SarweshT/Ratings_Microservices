package com.microservices.user.feign;

import com.microservices.user.dto.Hotel;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "HOTEL-SERVICE")
public interface HotelServiceClient {
    
    @GetMapping("/hotels/{hotelId}")
    @CircuitBreaker(name = "hotelService", fallbackMethod = "getHotelByIdFallback")
    @Retry(name = "hotelService")
    @RateLimiter(name = "hotelService")
    Hotel getHotelById(@PathVariable Long hotelId);
    
    default Hotel getHotelByIdFallback(Long hotelId, Exception ex) {
        return new Hotel(hotelId, "Hotel not available", "N/A", "Service temporarily unavailable");
    }
}
