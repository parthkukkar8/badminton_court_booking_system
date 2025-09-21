package com.kukkar.booking_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BookingRequestDTO {

    @NotNull(message="courtId is required")
    private Long courtId;

    @NotBlank(message="dateOfCourt is required in yyyy-MM-dd")
    private String courtBookingDate; //yyyy-MM-dd see we are receivng as string but in db we will store as localdate cause our entity has type local date for it 

    @NotBlank(message="startTime is required in HH:mm")
    private String startTime;

    @NotBlank(message="endTime is required in HH:mm")
    private String endTime;

    @NotBlank(message="userName is required")
    private String userName;

    @Email(message="invalid email")
    @NotBlank(message="userEmail is required")
    private String userEmail;

    @NotBlank(message="userContact is required")
    private String userContact;




    
}
