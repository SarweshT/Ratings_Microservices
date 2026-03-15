package com.microservices.user.service;

import com.microservices.user.dto.Hotel;
import com.microservices.user.dto.Rating;
import com.microservices.user.dto.UserResponse;
import com.microservices.user.entity.User;
import com.microservices.user.feign.HotelServiceClient;
import com.microservices.user.feign.RatingServiceClient;
import com.microservices.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final RatingServiceClient ratingServiceClient;
    private final HotelServiceClient hotelServiceClient;

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public Optional<User> getUserById(String id) {
        return userRepository.findById(id);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public UserResponse getUserWithRatingsAndHotels(String userId) {
        User user = getUserById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        List<Rating> ratings = ratingServiceClient.getRatingsByUserId(userId);
        
        List<UserResponse.RatingWithHotel> ratingsWithHotels = ratings.stream()
                .map(rating -> {
                    Hotel hotel = hotelServiceClient.getHotelById(rating.getHotelId());
                    return new UserResponse.RatingWithHotel(rating, hotel);
                })
                .collect(Collectors.toList());

        return new UserResponse(user, ratingsWithHotels);
    }
}
