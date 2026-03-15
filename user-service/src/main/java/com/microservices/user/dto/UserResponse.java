package com.microservices.user.dto;

import com.microservices.user.entity.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    private User user;
    private List<RatingWithHotel> ratings;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RatingWithHotel {
        private Rating rating;
        private Hotel hotel;
    }
}
