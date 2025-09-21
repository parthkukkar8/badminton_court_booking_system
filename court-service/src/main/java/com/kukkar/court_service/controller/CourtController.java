package com.kukkar.court_service.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kukkar.court_service.dto.CourtRequestDTO;
import com.kukkar.court_service.dto.CourtResponseDTO;
import com.kukkar.court_service.service.CourtService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/courts")
public class CourtController {

    CourtService courtService;

    public CourtController(CourtService courtService){
        this.courtService=courtService; //similar to @requiredargsconstructor 
    }

    @PostMapping("/register")
    public ResponseEntity<CourtResponseDTO> registerCourt(@Valid @RequestBody CourtRequestDTO request){

        CourtResponseDTO response = courtService.registerCourt(request);
        return ResponseEntity.ok(response);


    }

    @GetMapping("/get-all-courts")
    public ResponseEntity<List<CourtResponseDTO>>  getAllCourts(){

        List<CourtResponseDTO>res= courtService.getAllCourts();
        return ResponseEntity.ok(res);

    }


    
}
