package com.kukkar.court_service.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="courts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Court {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long courtId;

    @Column(nullable=false,unique=true)
    private String courtName;

    @Column(nullable=false)
    private String courtAddress;

    @Column(nullable=false)
    private Double courtBookingAmount;
    
    @Column(nullable=false)
    private String openTimings;
    
}
