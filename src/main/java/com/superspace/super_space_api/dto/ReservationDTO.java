package com.superspace.super_space_api.dto;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalTime;

public class ReservationDTO {

    public int id;
    public LocalTime startTime;
    public LocalTime endTime;

}
