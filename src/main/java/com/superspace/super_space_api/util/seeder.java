package com.superspace.super_space_api.util;

import com.superspace.super_space_api.dao.*;
import com.superspace.super_space_api.models.Dock;
import com.superspace.super_space_api.models.Profile;
import com.superspace.super_space_api.models.Reservation;
import com.superspace.super_space_api.models.SpaceShip;
import org.springframework.cglib.core.Local;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Component
public class seeder {

    private DockDAO dockDAO;
    private MaintenanceDAO maintenanceDAO;
    private ProfileDAO profileDAO;
    private ReservationDAO reservationDAO;
    private SpaceShipDAO spaceShipDAO;
    private SpaceShipRepository spaceShipRepository;
    private DockRepository dockRepository;
    private final DateTimeFormatter timeFormatter;
    private final ReservationRepository reservationRepository;

    public seeder(DateTimeFormatter timeFormatter, ReservationRepository reservationRepository, DockDAO dockDAO, MaintenanceDAO maintenanceDAO, ProfileDAO profileDAO, ReservationDAO reservationDAO, SpaceShipDAO spaceShipDAO, SpaceShipRepository spaceShipRepository, DockRepository dockRepository) {
        this.timeFormatter = timeFormatter;
        this.reservationRepository = reservationRepository;
        this.dockDAO = dockDAO;
        this.maintenanceDAO = maintenanceDAO;
        this.profileDAO = profileDAO;
        this.reservationDAO = reservationDAO;
        this.spaceShipDAO = spaceShipDAO;
        this.spaceShipRepository = spaceShipRepository;
        this.dockRepository = dockRepository;
    }

    @EventListener
    public void seed(ContextRefreshedEvent event) {
        Dock dock1 = new Dock(1, 1, "M");
        Dock dock2 = new Dock(2, 1, "S");
        Dock dock3 = new Dock(3, 1, "S");
        Dock dock4 = new Dock(4, 1, "L");
        Dock dock5 = new Dock(5, 1, "S");
        Dock dock6 = new Dock(6, 1, "S");
        Dock dock7 = new Dock(7, 1, "M");
        Dock dock8 = new Dock(8, 1, "S");
        Dock dock9 = new Dock(9, 1, "S");
        Dock dock10 = new Dock(10, 1, "L");
        Dock dock11 = new Dock(11, 1, "S");
        Dock dock12 = new Dock(12, 1, "S");

        Dock dock13 = new Dock(1, 2, "M");
        Dock dock14 = new Dock(2, 2, "S");
        Dock dock15 = new Dock(3, 2, "S");
        Dock dock16 = new Dock(4, 2, "L");
        Dock dock17 = new Dock(5, 2, "S");
        Dock dock18 = new Dock(6, 2, "S");
        Dock dock19 = new Dock(7, 2, "M");
        Dock dock20 = new Dock(8, 2, "S");
        Dock dock21 = new Dock(9, 2, "S");
        Dock dock22 = new Dock(10, 2, "L");
        Dock dock23 = new Dock(11, 2, "S");
        Dock dock24 = new Dock(12, 2, "S");

        dockRepository.save(dock1);
        dockRepository.save(dock2);
        dockRepository.save(dock3);
        dockRepository.save(dock4);
        dockRepository.save(dock5);
        dockRepository.save(dock6);
        dockRepository.save(dock7);
        dockRepository.save(dock8);
        dockRepository.save(dock9);
        dockRepository.save(dock10);
        dockRepository.save(dock11);
        dockRepository.save(dock12);
        dockRepository.save(dock13);
        dockRepository.save(dock14);
        dockRepository.save(dock15);
        dockRepository.save(dock16);
        dockRepository.save(dock17);
        dockRepository.save(dock18);
        dockRepository.save(dock19);
        dockRepository.save(dock20);
        dockRepository.save(dock21);
        dockRepository.save(dock22);
        dockRepository.save(dock23);
        dockRepository.save(dock24);


        Profile profileAdmin = profileDAO.createProfile("Bernard", "Bernard123!?", Profile.Role.ADMIN, "Super Earth");
        SpaceShip spaceShip = new SpaceShip("Super mooi schip", "Trade", "M", "https://public.blenderkit.com/thumbnails/assets/4417107aabaa4a46b4225172c1008b8f/files/thumbnail_f5cdda86-4e61-4222-924b-215aaadd86ca.png.256x256_q85.png.webp?webp_generated=1742820361", profileAdmin, false);
        spaceShipRepository.save(spaceShip);

        Profile profileUser = profileDAO.createProfile("John5", "John_456!", Profile.Role.USER, "Super Earth");
        SpaceShip spaceShip1 = new SpaceShip("Nog een mooi schip", "Trade", "S", "https://public.blenderkit.com/thumbnails/assets/4417107aabaa4a46b4225172c1008b8f/files/thumbnail_f5cdda86-4e61-4222-924b-215aaadd86ca.png.256x256_q85.png.webp?webp_generated=1742820361", profileUser, false);
        spaceShipRepository.save(spaceShip1);

        Date now = new Date();
        Date then = new Date(2099, 4, 15);
        Reservation reservation = new Reservation(now, then, dock12, spaceShip1);
        reservationRepository.save(reservation);

        List<Reservation> reservationList = new ArrayList<>();
        reservationList.add(reservation);
        dock12.setReservations(reservationList);

        dockRepository.save(dock12);






    }


}
