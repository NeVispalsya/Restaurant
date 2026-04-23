package com.restaraunt.reiting.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RestaurantDto {
    private long id;
    private  String name;
    private String city;
    private double estimatedCost;
    private double avgRating;
    private int vote;
}
