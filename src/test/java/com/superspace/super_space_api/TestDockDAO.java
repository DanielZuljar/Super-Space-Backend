package com.superspace.super_space_api;

import com.superspace.super_space_api.dao.DockDAO;
import com.superspace.super_space_api.dao.DockRepository;
import com.superspace.super_space_api.dao.ReservationDAO;
import com.superspace.super_space_api.models.Dock;
import com.superspace.super_space_api.models.Reservation;
import com.superspace.super_space_api.models.SpaceShip;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.*;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class TestDockDAO {

    @Mock
    private DockRepository dockRepository;

    @Test
    public void should_return_adjacent_docks_for_given_dock() {
        // Arrange
        DockDAO dockDAO = new DockDAO(dockRepository);

        List<Dock> allDocks = new ArrayList<>();
        for (int i = 1; i <= 12; i++) {
            Dock dock = new Dock();
            dock.setDockNummer(i);
            dock.setLevel(1);
            allDocks.add(dock);
        }

        Dock centerDock = allDocks.get(4);

        // Act
        List<Dock> adjacentDocks = dockDAO.getAdjacentDocks(centerDock, allDocks);

        // Assert
        assertThat(adjacentDocks.size(), is(2));
        assertThat(adjacentDocks, hasItems(
                allDocks.get(3),
                allDocks.get(5)
        ));
    }

    @Test
    public void should_return_empty_list_when_no_adjacent_docks_exist() {
        // Arrange
        DockDAO dockDAO = new DockDAO(dockRepository);

        Dock singleDock = new Dock();
        singleDock.setDockNummer(1);
        singleDock.setLevel(1);

        List<Dock> allDocks = new ArrayList<>();
        allDocks.add(singleDock);

        // Act
        List<Dock> adjacentDocks = dockDAO.getAdjacentDocks(singleDock, allDocks);

        // Assert
        assertThat(adjacentDocks, is(empty()));
    }

    @Test
    public void should_return_available_docks_when_no_reservations_exist() {
        // Arrange
        DockDAO dockDAO = new DockDAO(dockRepository);

        List<Dock> allDocks = Arrays.asList(
                createTestDock(1, 1, new ArrayList<>()),
                createTestDock(2, 1, new ArrayList<>())
        );

        when(dockRepository.findAll()).thenReturn(allDocks);
        Instant testTime = Instant.now();

        // Act
        List<Dock> availableDocks = dockDAO.getAvailableDocks(testTime);

        // Assert
        assertThat(availableDocks.size(), is(2));
        assertThat(availableDocks, containsInAnyOrder(allDocks.get(0), allDocks.get(1)));
    }

    @Test
    public void should_exclude_docks_with_dangerous_cargo_in_adjacent_docks() {
        // Arrange
        DockDAO dockDAO = new DockDAO(dockRepository);

        // Create test docks
        Dock dock1 = createTestDock(1, 1, new ArrayList<>());
        Dock dock2 = createTestDock(2, 1, new ArrayList<>());

        Reservation dangerousReservation = new Reservation();

        dangerousReservation.setStartTime(
                Date.from(ZonedDateTime.now().minusHours(1).toInstant()));
        dangerousReservation.setEndTime(
                Date.from(ZonedDateTime.now().plusHours(1).toInstant()));

        SpaceShip dangerousShip = new SpaceShip();
        dangerousShip.setDangerous_cargo(true);
        dangerousReservation.setSpaceShip(dangerousShip);

        dock2.getReservations().add(dangerousReservation);

        List<Dock> allDocks = Arrays.asList(dock1, dock2);

        when(dockRepository.findAll()).thenReturn(allDocks);
        Instant testTime = Instant.now();

        // Act
        List<Dock> availableDocks = dockDAO.getAvailableDocks(testTime);

        // Assert
        assertThat(availableDocks.size(), is(0));
    }

    private Dock createTestDock(int dockNumber, int level, List<Reservation> reservations) {
        Dock dock = new Dock();
        dock.setDockNummer(dockNumber);
        dock.setLevel(level);
        dock.setReservations(reservations);
        return dock;
    }
}