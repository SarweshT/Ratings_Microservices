package com.microservices.user.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Rating {
    private Long ratingId;
    private String userId;
    private Long hotelId;
    private Integer rating;
    private String feedback;
}
