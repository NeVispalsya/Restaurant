package com.restaraunt.reiting.repository;

import com.restaraunt.reiting.entity.Rating;
import com.restaraunt.reiting.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RatingRepository extends JpaRepository<Rating, Long> {
}
