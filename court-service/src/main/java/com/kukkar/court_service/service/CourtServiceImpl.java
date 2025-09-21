package com.kukkar.court_service.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kukkar.court_service.dto.CourtRequestDTO;
import com.kukkar.court_service.dto.CourtResponseDTO;
import com.kukkar.court_service.entity.Court;
import com.kukkar.court_service.exception.CourtAlreadyExistException;
import com.kukkar.court_service.exception.CourtPersistenceException;
import com.kukkar.court_service.repository.CourtRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor //acting as constructor injection
public class CourtServiceImpl implements CourtService{

    @Autowired
    private CourtRepository courtRepository;

    @Override
    public CourtResponseDTO registerCourt(CourtRequestDTO request){

        //duplicate courts should not be added 

        courtRepository.findByCourtName(request.getCourtName())
     .ifPresent(c-> {
        throw new CourtAlreadyExistException("court with this name already exists");
     });//build Court object from CourtRequestDTO 
        Court court = Court.builder()
                        .courtName(request.getCourtName())
                        .courtAddress(request.getCourtAddress())
                        .courtBookingAmount(request.getCourtBookingAmount())
                        .openTimings(request.getOpenTimings())
                        .build();

        
        
        
        //save in db using repository object 
        //it can throw error as db operations can throw error due to connection down or constraints not met 
        //so wrap in try catch 
        try {
            
            Court savedCourt = courtRepository.save(court);


            //return the CourtResponseDTO 
           return CourtResponseDTO.builder().
            courtId(savedCourt.getCourtId())
            .courtName(savedCourt.getCourtName())
            .courtAddress(savedCourt.getCourtAddress())
            .courtBookingAmount(savedCourt.getCourtBookingAmount())
            .openTimings(savedCourt.getOpenTimings())
            .bookedTimings(Collections.emptyList())
            .build();
            

            
        } catch (Exception ex) 
        {
            throw new CourtPersistenceException("Failed to save court. Please try again later.",ex);

        }

        

    }

    @Override
    public List<CourtResponseDTO>getAllCourts(){

        List<Court>res = courtRepository.findAll();

        //map list of Court to List of CourtResponseDTO

        //this el will be of type Court map it to of type CourtResponseDTO 
        List<CourtResponseDTO>finalRes= res.stream().map(el->{

            return CourtResponseDTO.builder()
            .courtId(el.getCourtId())
            .courtName(el.getCourtName())
            .courtAddress(el.getCourtAddress())
            .courtBookingAmount(el.getCourtBookingAmount())
            .openTimings(el.getOpenTimings())
            .bookedTimings(Collections.emptyList()).build();
         }).collect(Collectors.toList());
         
        return finalRes;
        
    }
    
}
