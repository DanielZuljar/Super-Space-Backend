package com.superspace.super_space_api.dto;

import java.time.LocalTime;
import java.util.Date;

public class MaintenanceDTO {

    public String startTime;
    public String endTime;
    public int dockId;

    public MaintenanceDTO(String startTime, int dockId, String endTime) {
        this.startTime = startTime;
        this.dockId = dockId;
        this.endTime = endTime;
    }
}
