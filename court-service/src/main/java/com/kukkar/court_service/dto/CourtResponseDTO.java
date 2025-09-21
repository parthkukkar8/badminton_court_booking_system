package com.kukkar.court_service.dto;

import java.util.List;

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
public class CourtResponseDTO {

    //this response dto will be used for apis like get-all-courts 
    private Long courtId;
    private String courtName;
    private String courtAddress;
    private Double courtBookingAmount;
    private String openTimings;
    private List<String> bookedTimings; //currently empty list, in future will be enriched  from booking-service

    
}
