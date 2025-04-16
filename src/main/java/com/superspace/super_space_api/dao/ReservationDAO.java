package com.superspace.super_space_api.dao;

import com.superspace.super_space_api.models.Profile;
import com.superspace.super_space_api.models.Reservation;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Component
public class ReservationDAO {
    private ReservationRepository reservationRepository;

    public ReservationDAO(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    public List<Reservation> getAllReservations() {
        return this.reservationRepository.findAll();
    }

    public void removeReservation(int id) {
        this.reservationRepository.deleteById(id);
    }


    public List<Reservation> getUpcomingAndActiveUserReservations(Profile profile, Date date) {
        List<Reservation> userReservations = new ArrayList<>();
        for (Reservation reservation : this.reservationRepository.findAll()) {
            if (reservation.getEndTime().after(date) &&
                    profile.getSpaceShips().contains(reservation.getSpaceShip())) {
                userReservations.add(reservation);
            }
        }
        return userReservations;
    }

    public List<Reservation> getUpcomingAndActiveReservations(Date date) {
        List<Reservation> upcomingAndActiveReservations = new ArrayList<>();
        for (Reservation reservation : this.reservationRepository.findAll()) {
            if (reservation.getEndTime().after(date)) {
                upcomingAndActiveReservations.add(reservation);
            }
        }
        return upcomingAndActiveReservations;
    }


    public List<Reservation> getUserReservations(Profile profile) {
        List<Reservation> userReservations = new ArrayList<>();
        for (Reservation reservation : this.reservationRepository.findAll()){
            if (profile.getSpaceShips().contains(reservation.getSpaceShip())){
                userReservations.add(reservation);
            }
        }
        return userReservations;
    }


}
