package com.djhb.ratings_service.controller;

import com.djhb.ratings_service.Model.Rating;
import com.djhb.ratings_service.Model.RatingRequest;
import com.djhb.ratings_service.Service.RatingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@Slf4j
@RequestMapping("/ratings")
public class RatingController {

    @Autowired
    private RatingService ratingService;

    // GET: /ratings/{name}
    @GetMapping("/{name}")
    public ResponseEntity<Rating> getRating(@PathVariable String name) {
        log.info("Fetching rating for {}", name);
        Rating rating = ratingService.fetchRating(name);
        return ResponseEntity.ok(rating);
    }

    // POST: /ratings
    @PostMapping
    public  ResponseEntity<Rating> updateRating(@RequestBody RatingRequest ratingRequest) {
        Rating rating = ratingService.updateAverage(ratingRequest.getName(), ratingRequest.getStars());
        log.info("Updated average rating for movie {}", ratingRequest.getName());

        return ResponseEntity.ok(rating);
    }

}
