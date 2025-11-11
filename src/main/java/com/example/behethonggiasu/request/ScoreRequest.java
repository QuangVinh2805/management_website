package com.example.behethonggiasu.request;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class ScoreRequest {
    private Float score;
    private String feedback;
}
