package com.restaraunt.reiting.controller;

import com.restaraunt.reiting.dto.RestaurantDto;
import com.restaraunt.reiting.dto.RestaurantRequest;
import com.restaraunt.reiting.dto.UpdateRestaurantRequest;
import com.restaraunt.reiting.entity.Restaurant;
import com.restaraunt.reiting.repository.RestaurantRepository;
import com.restaraunt.reiting.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/restaurant")
@RequiredArgsConstructor
public class RestaurantController {
    private final RestaurantService service;
    @PostMapping
    public long createRest(@RequestBody RestaurantRequest restaurantRequest){
       return service.createRestaurant(restaurantRequest);
    }
    @PutMapping
    public RestaurantDto updateRestaurant(@RequestBody UpdateRestaurantRequest updateRestaurantRequest){
        return service.updaterestaurant(updateRestaurantRequest);
    }
}
