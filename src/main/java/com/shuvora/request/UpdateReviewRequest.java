package com.shuvora.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateReviewRequest {
    private String reviewText;
    private Double reviewRating;
}
