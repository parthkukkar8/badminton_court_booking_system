package com.kukkar.booking_service.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="bookings",uniqueConstraints=@UniqueConstraint(columnNames={"court_id","date_of_court","start_time","end_time"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Booking {

    //this is the booking table
    //single source of truth regarding booking details

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long bookingId;

    @Column(name="court_id",nullable=false)
    private Long courtId;

    @Column(name="date_of_court", nullable=false)
    private LocalDate dateOfCourt; //the date for which user has booked the court 

    @Column(name="start_time",nullable=false)
    private LocalTime startTime;

    @Column(name="end_time",nullable=false)
    private LocalTime endTime;

    @Column(name="user_name",nullable=false)
    private String userName;

    @Column(name="user_email",nullable=false)
    private String userEmail;

    @Column(name="user_contact",nullable=false)
    private String userContact;

    @Column(name="status",nullable=false)
    private String status; //PENDING,CONFIRMED,FAILED

    @Column(name="created_at",nullable=false)
    private LocalDateTime createdAt;

}
