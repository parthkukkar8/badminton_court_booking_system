package com.kukkar.court_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kukkar.court_service.entity.Court;

@Repository
public interface  CourtRepository extends  JpaRepository<Court,Long>{

    public Optional<Court> findByCourtName (String courtName);
}
