package com.superspace.super_space_api.services;

import com.superspace.super_space_api.dao.ReservationRepository;
import com.superspace.super_space_api.dto.ReservationDTO;
import com.superspace.super_space_api.models.Dock;
import com.superspace.super_space_api.models.Profile;
import com.superspace.super_space_api.models.Reservation;
import com.superspace.super_space_api.models.SpaceShip;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class ReservationService {


    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    public void createReservation(ReservationDTO reservationDTO) {

        Date startTime = reservationDTO.getStartTime();
        Date endTime = reservationDTO.getEndTime();
        SpaceShip spaceShip = reservationDTO.getSpaceship();
        Dock dock = reservationDTO.getDock();

        Reservation reservation = new Reservation(startTime, endTime, dock, spaceShip);

        reservationRepository.save(reservation);



    }
}
