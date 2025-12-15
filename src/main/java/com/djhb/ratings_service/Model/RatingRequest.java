package com.djhb.ratings_service.Model;


import lombok.Data;

@Data
public class RatingRequest {

    private String name;
    private double stars;
}
