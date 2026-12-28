package com.shuvora.request;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CreateReviewRequest {
    private String reviewText;
    private Double reviewRating;
    private List<String> productImages;
}
