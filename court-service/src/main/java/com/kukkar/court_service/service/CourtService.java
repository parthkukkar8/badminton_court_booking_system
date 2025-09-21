package com.kukkar.court_service.service;

import java.util.List;

import com.kukkar.court_service.dto.CourtRequestDTO;
import com.kukkar.court_service.dto.CourtResponseDTO;

public interface CourtService {

    public CourtResponseDTO registerCourt(CourtRequestDTO request);

    public List<CourtResponseDTO>getAllCourts();
    
}
