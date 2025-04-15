package com.superspace.super_space_api.util;

import com.superspace.super_space_api.dao.*;
import com.superspace.super_space_api.models.Profile;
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
    private SpaceShipRepository spaceShipRepository;

    public seeder(DockDAO dockDAO, MaintenanceDAO maintenanceDAO, ProfileDAO profileDAO, ReservationDAO reservationDAO, SpaceShipDAO spaceShipDAO, SpaceShipRepository spaceShipRepository) {
        this.dockDAO = dockDAO;
        this.maintenanceDAO = maintenanceDAO;
        this.profileDAO = profileDAO;
        this.reservationDAO = reservationDAO;
        this.spaceShipDAO = spaceShipDAO;
        this.spaceShipRepository = spaceShipRepository;
    }

    @EventListener
    public void seed(ContextRefreshedEvent event) {
        Profile profileAdmin = profileDAO.createProfile("Bernard", "Bernard123!?", Profile.Role.ADMIN, "Super Earth");
        SpaceShip spaceShip = new SpaceShip("Trade", "M", "https://b.thumbs.redditmedia.com/AIw0BZx9igOlbv4D2t3_-5c8NPqA5MdjBK9LRHKNavY.png", profileAdmin, false);
        spaceShipRepository.save(spaceShip);
    }


}
