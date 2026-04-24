package com.example.demo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MovieReviews {
    enum Sentiment {
        POSITIVE, NEUTRAL, NEGATIVE
    }

    private Sentiment sentiment;
    private String name;
}
