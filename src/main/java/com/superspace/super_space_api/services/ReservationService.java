package com.superspace.super_space_api.services;

import com.superspace.super_space_api.dao.DockDAO;
import com.superspace.super_space_api.dao.ReservationRepository;
import com.superspace.super_space_api.dao.SpaceShipDAO;
import com.superspace.super_space_api.dto.ReservationDTO;
import com.superspace.super_space_api.models.Dock;
import com.superspace.super_space_api.models.Profile;
import com.superspace.super_space_api.models.Reservation;
import com.superspace.super_space_api.models.SpaceShip;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;

@Service
public class ReservationService {


    private final DockDAO dockDAO;
    private final SpaceShipDAO spaceShipDAO;
    private final ReservationRepository reservationRepository;
    private final DateTimeFormatter timeFormatter;

    public ReservationService(DockDAO dockDAO, SpaceShipDAO spaceShipDAO, ReservationRepository reservationRepository, DateTimeFormatter timeFormatter) {
        this.dockDAO = dockDAO;
        this.spaceShipDAO = spaceShipDAO;
        this.reservationRepository = reservationRepository;
        this.timeFormatter = timeFormatter;
    }

    public void createReservation(ReservationDTO reservationDTO) {

        Dock dock = dockDAO.getDock(reservationDTO.dockId);
        SpaceShip spaceShip = spaceShipDAO.getSpaceShip(reservationDTO.spaceShipId);

        String startTime = reservationDTO.startTime;
        String endTime = reservationDTO.endTime;

        Date startTimeParsed = Date.from(Instant.from(timeFormatter.parse(startTime)));
        Date endTimeParsed = Date.from(Instant.from(timeFormatter.parse(endTime)));

        Reservation reservation = new Reservation(startTimeParsed, endTimeParsed, dock, spaceShip);

        reservationRepository.save(reservation);



    }


}
