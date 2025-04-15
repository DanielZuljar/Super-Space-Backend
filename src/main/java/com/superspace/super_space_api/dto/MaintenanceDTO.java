package com.superspace.super_space_api.dto;

import java.time.LocalTime;
import java.util.Date;

public class MaintenanceDTO {

    public int id;
    public Date startTime;
    public Date endTime;
    public int dockId;

    public MaintenanceDTO(Date startTime, int dockId, Date endTime) {
        this.startTime = startTime;
        this.dockId = dockId;
        this.endTime = endTime;
    }
}
