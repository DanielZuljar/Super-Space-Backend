package com.superspace.super_space_api.services;

import com.superspace.super_space_api.dao.DockDAO;
import com.superspace.super_space_api.dao.ReservationRepository;
import com.superspace.super_space_api.dao.SpaceShipDAO;
import com.superspace.super_space_api.dto.ReservationDTO;
import com.superspace.super_space_api.models.Dock;
import com.superspace.super_space_api.models.Reservation;
import com.superspace.super_space_api.models.SpaceShip;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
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

        Instant startTimeParsed = Instant.from(timeFormatter.parse(startTime));
        Instant endTimeParsed = Instant.from(timeFormatter.parse(endTime));

        if(!startTimeParsed.isBefore(endTimeParsed)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Start time should be before end time");
        }

        if(!endTimeParsed.minus(24, ChronoUnit.HOURS).isBefore(startTimeParsed)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "The max time is 24 hours");
        }

        if(!dockDAO.getAvailableDocks(startTimeParsed).contains(dock) || !dockDAO.getAvailableDocks(endTimeParsed).contains(dock)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "The dock given is not available.");
        }

        if(!dock.getSize().equals(spaceShip.getSize())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ship only allowed on dock size: " + spaceShip.getSize());
        }


        Reservation reservation = new Reservation(Date.from(startTimeParsed), Date.from(endTimeParsed), dock, spaceShip);

        reservationRepository.save(reservation);



    }


}
