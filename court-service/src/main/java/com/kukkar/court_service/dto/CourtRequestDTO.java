package com.kukkar.court_service.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourtRequestDTO {

    @NotBlank(message="Court name cannot be blank")
    private String courtName;

    @NotBlank(message="Court Address cannot be blank")
    private String courtAddress;

    @Min(value=0, message="Booking amount must be non-negative")
    private Double courtBookingAmount;

    @NotBlank(message="Open timings cannot be blank")
    private String openTimings;
    
}
