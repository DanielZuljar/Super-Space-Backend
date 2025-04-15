package com.superspace.super_space_api.services;

import com.superspace.super_space_api.dao.ReservationRepository;
import com.superspace.super_space_api.dto.ReservationDTO;
import com.superspace.super_space_api.models.Dock;
import com.superspace.super_space_api.models.Profile;
import com.superspace.super_space_api.models.Reservation;
import com.superspace.super_space_api.models.SpaceShip;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.Date;

@Service
public class ReservationService {


    private final ReservationRepository reservationRepository;
    private final DateTimeFormatter timeFormatter;

    public ReservationService(ReservationRepository reservationRepository, DateTimeFormatter timeFormatter) {
        this.reservationRepository = reservationRepository;
        this.timeFormatter = timeFormatter;
    }

    public void createReservation(ReservationDTO reservationDTO) {

        String startTime = reservationDTO.getStartTime();
        String endTime = reservationDTO.getEndTime();
        SpaceShip spaceShip = reservationDTO.getSpaceship();
        Dock dock = reservationDTO.getDock();

        Date startTimeParsed = (Date) timeFormatter.parse(startTime);
        Date endTimeParsed = (Date) timeFormatter.parse(endTime);

        Reservation reservation = new Reservation(startTimeParsed, endTimeParsed, dock, spaceShip);

        reservationRepository.save(reservation);



    }
}
