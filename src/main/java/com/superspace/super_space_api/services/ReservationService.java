package com.superspace.super_space_api.services;

import com.superspace.super_space_api.dao.ReservationRepository;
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


    private final ReservationRepository reservationRepository;
    private final DateTimeFormatter timeFormatter;

    public ReservationService(ReservationRepository reservationRepository, DateTimeFormatter timeFormatter) {
        this.reservationRepository = reservationRepository;
        this.timeFormatter = timeFormatter;
    }

    public void createReservation(ReservationDTO reservationDTO) {

        String startTime = reservationDTO.getStartTime();
        String endTime = reservationDTO.getEndTime();

        Date startTimeParsed = Date.from(Instant.from(timeFormatter.parse(startTime)));
        Date endTimeParsed = Date.from(Instant.from(timeFormatter.parse(startTime)));

        Reservation reservation = new Reservation(startTimeParsed, endTimeParsed, reservationDTO.getDock(), reservationDTO.getSpaceship());

        reservationRepository.save(reservation);



    }


}
