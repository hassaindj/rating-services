package com.djhb.ratings_service.Service;

import com.djhb.ratings_service.Model.Rating;
import com.djhb.ratings_service.Repository.RatingRepository;
import com.djhb.ratings_service.exception.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RatingService {

    @Autowired
    RatingRepository ratingRepository;

    public Rating updateAverage(String name, double stars) {

        Rating rating = ratingRepository.findByName(name);

        // Case 1: New Movie Rating
        if (rating == null) {
            rating = new Rating();
            rating.setName(name);
            rating.setAvgRating(stars);
            rating.setCount(1);
                    }
        else {

            // Case 2: Update Existing Rating
            int oldCount = rating.getCount();
            double oldAvg = rating.getAvgRating();

            double newAverage = (oldAvg * oldCount + stars) / (oldCount + 1);

            rating.setAvgRating(newAverage);
            rating.setCount(oldCount + 1);
        }

            return ratingRepository.save(rating);



    }

    public Rating fetchRating(String name) {
        Rating rating = ratingRepository.findByName(name);

        if (rating == null) {
            throw new NotFoundException("Rating with name " + name + " not found");
        }

        return rating;
    }
}
