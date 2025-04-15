package com.superspace.super_space_api.dto;

import java.time.LocalTime;

public class MaintenanceDTO {

    public int id;
    public LocalTime startTime;
    public LocalTime endTime;
    public int dockId;

    public MaintenanceDTO(LocalTime startTime, int dockId, LocalTime endTime) {
        this.startTime = startTime;
        this.dockId = dockId;
        this.endTime = endTime;
    }
}
