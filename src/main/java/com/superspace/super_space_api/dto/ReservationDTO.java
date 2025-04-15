package com.superspace.super_space_api.dto;

import com.superspace.super_space_api.models.Dock;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalTime;

public class ReservationDTO {

    public int id;
    public LocalTime startTime;
    public LocalTime endTime;
    public int dockId;
    public int spaceId;

    public ReservationDTO(LocalTime startTime, LocalTime endTime, int dockId, int spaceId) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.dockId = dockId;
        this.spaceId = spaceId;
    }
}
