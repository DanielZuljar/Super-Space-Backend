package com.superspace.super_space_api.util;

import com.superspace.super_space_api.dao.*;
import com.superspace.super_space_api.models.Maintenance;
import com.superspace.super_space_api.models.Profile;
import com.superspace.super_space_api.models.Reservation;
import com.superspace.super_space_api.models.SpaceShip;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class seeder {

    private DockDAO dockDAO;
    private MaintenanceDAO maintenanceDAO;
    private ProfileDAO profileDAO;
    private ReservationDAO reservationDAO;
    private SpaceShipDAO spaceShipDAO;

    public seeder(DockDAO dockDAO, MaintenanceDAO maintenanceDAO, ProfileDAO profileDAO, ReservationDAO reservationDAO, SpaceShipDAO spaceShipDAO) {
        this.dockDAO = dockDAO;
        this.maintenanceDAO = maintenanceDAO;
        this.profileDAO = profileDAO;
        this.reservationDAO = reservationDAO;
        this.spaceShipDAO = spaceShipDAO;
    }

    @EventListener
    public void seed(ContextRefreshedEvent event) {
        this.seedProfile();
    }


    private void seedProfile() {

        Profile profileAdmin = profileDAO.createProfile("Bernard", "Bernard123!?", Profile.Role.ADMIN);







    }
}
