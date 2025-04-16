package com.superspace.super_space_api.services;

import com.superspace.super_space_api.dao.DockRepository;
import com.superspace.super_space_api.dao.ReservationRepository;
import com.superspace.super_space_api.dao.SpaceShipRepository;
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

    private static final DateTimeFormatter timeFormatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss")
                    .withZone(ZoneId.systemDefault());
    private final DockRepository dockRepository;
    private final SpaceShipRepository spaceShipRepository;

    public ReservationService(ReservationRepository reservationRepository, DockRepository dockRepository, SpaceShipRepository spaceShipRepository) {
        this.reservationRepository = reservationRepository;
        this.dockRepository = dockRepository;
        this.spaceShipRepository = spaceShipRepository;
    }

    public void createReservation(ReservationDTO reservationDTO) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ISO_INSTANT;

            Instant startInstant = Instant.from(formatter.parse(reservationDTO.getStartTime()));
            Instant endInstant = Instant.from(formatter.parse(reservationDTO.getEndTime()));

            Date startDate = Date.from(startInstant);
            Date endDate = Date.from(endInstant);

            Dock dock = dockRepository.findById(reservationDTO.getDock().getId())
                    .orElseThrow(() -> new RuntimeException("Dock not found"));

            SpaceShip spaceship = spaceShipRepository.findById(reservationDTO.getSpaceship().getId())
                    .orElseThrow(() -> new RuntimeException("Spaceship not found"));

            Reservation reservation = new Reservation(startDate, endDate, dock, spaceship);
            reservationRepository.save(reservation);
        } catch (Exception e) {
            throw new RuntimeException("Error creating reservation: " + e.getMessage(), e);
        }
    }
}