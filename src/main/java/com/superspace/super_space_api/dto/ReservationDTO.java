package com.superspace.super_space_api.dto;


import com.superspace.super_space_api.models.Dock;
import com.superspace.super_space_api.models.Profile;
import com.superspace.super_space_api.models.SpaceShip;

import java.util.Date;

public class ReservationDTO {

    public String startTime;
    public String endTime;
    public int dockId;
    public int spaceShipId;

    public ReservationDTO(String startTime, String endTime, int dockId, int spaceShipId) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.dockId = dockId;
        this.spaceShipId = spaceShipId;
    }
}
