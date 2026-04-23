package com.restaraunt.reiting.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class Restaurant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private  String name;
    private String city;
    private double estimatedCost;
    @OneToMany(mappedBy = "restarurant", cascade = CascadeType.ALL)
    private List<Rating> rating;
}



/*
Ресторан 1 Красный лобстер
Рейтинг - 4,5
Количество голосов 10

Новый рейтинг - 5

Ресторан 1 Красный лобстер
Рейтинг - 4,5
Количество голосов 11
 */
