package com.restaraunt.reiting.service;

import com.restaraunt.reiting.dto.RestaurantDto;
import com.restaraunt.reiting.dto.RestaurantRequest;
import com.restaraunt.reiting.dto.UpdateRestaurantRequest;
import com.restaraunt.reiting.entity.Rating;
import com.restaraunt.reiting.entity.Restaurant;
import com.restaraunt.reiting.repository.RatingRepository;
import com.restaraunt.reiting.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RestaurantService {
    private final RestaurantRepository repository;
    private final RatingRepository ratingRepository;

    public long createRestaurant(RestaurantRequest restaurantRequest){
        Restaurant restaurant = mappingRestaurant(restaurantRequest);
        Restaurant save = repository.save(restaurant);
        return save.getId();
    }

    private static @NonNull Restaurant mappingRestaurant(RestaurantRequest restaurantRequest) {
        Restaurant restaurant = new Restaurant();
        restaurant.setName(restaurantRequest.name());
        restaurant.setCity(restaurantRequest.city());
        restaurant.setEstimatedCost(restaurantRequest.estimatedCost());
        return restaurant;
    }

    public List<Restaurant> getAllRestautant(){
        return repository.findAll();
    }

    public void deleteRestaurantById(long id){
        repository.deleteById(id);
    }

    public RestaurantDto updaterestaurant(UpdateRestaurantRequest updateRestaurantRequest){
//        Rating rating = Rating.builder().restarurantId(updateRestaurantRequest.id())
//                .rating(updateRestaurantRequest.rating()).build();
//        ratingRepository.save(rating);
        Restaurant restaurant = repository.findById(updateRestaurantRequest.id()).orElseThrow(RuntimeException::new);
        RestaurantDto restaurantDto = new RestaurantDto();
        restaurantDto.setId(restaurant.getId());
        restaurantDto.setName(restaurant.getName());
        restaurantDto.setCity(restaurant.getCity());
        restaurantDto.setEstimatedCost(restaurant.getEstimatedCost());
        restaurantDto.setAvgRating(restaurant.getRating().stream().mapToDouble(r -> r.getRating()).average().getAsDouble());
        restaurantDto.setVote(restaurant.getRating().size());
        return restaurantDto;
    }
}
