package com.superspace.super_space_api.dto;

import com.superspace.super_space_api.models.Dock;

import java.time.LocalTime;
import java.util.Date;

public class ReservationDTO {

    public int id;
    public Date startTime;
    public Date endTime;
    public int dockId;
    public int spaceId;

    public ReservationDTO(Date startTime, Date endTime, int dockId, int spaceId) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.dockId = dockId;
        this.spaceId = spaceId;
    }
}
