package com.superspace.super_space_api.dao;

import com.superspace.super_space_api.config.DateFormatterConfig;
import com.superspace.super_space_api.dto.MaintenanceDTO;
import com.superspace.super_space_api.models.Dock;
import com.superspace.super_space_api.models.Maintenance;
import com.superspace.super_space_api.models.Reservation;
import org.jboss.jandex.Main;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class MaintenanceDAOTests {

    @Mock
    private DockRepository dockRepository;

    @Mock
    private MaintenanceRepository maintenanceRepository;

    @Test
    public void should_return_on_going_maintenances() {
        // Arrange
        DockDAO dockDAO = new DockDAO(dockRepository);
        DateFormatterConfig config = new DateFormatterConfig();
        DateTimeFormatter formatter = config.DateFormatter();
        MaintenanceDAO maintenanceDAO = new MaintenanceDAO(maintenanceRepository, dockDAO, formatter);

        ArrayList<Maintenance> onGoingMaintenances = new ArrayList<>();
        ArrayList<Maintenance> otherMaintenances = new ArrayList<>();
        for(int i=1; i < 10;i++){
            Dock dock = createTestDock(i, 1, List.of());
            onGoingMaintenances.add(createTestMaintenance("2025-05-06_12:00:00", "2025-05-06_12:30:00", dock));
            otherMaintenances.add(createTestMaintenance("2026-05-06_12:00:00", "2026-05-06_12:30:00", dock));
        }

        List<Maintenance> AllMaintenances = new ArrayList<>();
        AllMaintenances.addAll(onGoingMaintenances);
        AllMaintenances.addAll(otherMaintenances);

        when(maintenanceRepository.findAll()).thenReturn(AllMaintenances);

        // Act
        List<Maintenance> actualMaintenanceList = maintenanceDAO.getAllOnGoingMaintenance(Instant.from(formatter.parse("2025-05-06_12:15:00")));

        // Assert
        assertThat(actualMaintenanceList, containsInAnyOrder(onGoingMaintenances.toArray()));
    }

    @Test
    public void should_return_empty_on_going_maintenances() {
        // Arrange
        DockDAO dockDAO = new DockDAO(dockRepository);
        DateFormatterConfig config = new DateFormatterConfig();
        DateTimeFormatter formatter = config.DateFormatter();
        MaintenanceDAO maintenanceDAO = new MaintenanceDAO(maintenanceRepository, dockDAO, formatter);

        ArrayList<Maintenance> otherMaintenances = new ArrayList<>();
        ArrayList<Maintenance> moreOtherMaintenances = new ArrayList<>();

        for(int i=1; i < 10;i++){
            Dock dock = createTestDock(i, 1, List.of());
            otherMaintenances.add(createTestMaintenance("2025-05-06_12:00:00", "2025-05-06_12:30:00", dock));
            moreOtherMaintenances.add(createTestMaintenance("2026-05-06_12:00:00", "2026-05-06_12:30:00", dock));
        }

        List<Maintenance> AllMaintenances = new ArrayList<>();
        AllMaintenances.addAll(moreOtherMaintenances);
        AllMaintenances.addAll(otherMaintenances);

        when(maintenanceRepository.findAll()).thenReturn(AllMaintenances);

        // Act
        List<Maintenance> actualMaintenanceList = maintenanceDAO.getAllOnGoingMaintenance(Instant.from(formatter.parse("2025-07-06_12:15:00")));

        // Assert
        assertThat(actualMaintenanceList, containsInAnyOrder(List.of().toArray()));
    }

    @Test
    public void should_return_maintenance_by_id() {
        // Arrange
        DockDAO dockDAO = new DockDAO(dockRepository);
        DateFormatterConfig config = new DateFormatterConfig();
        DateTimeFormatter formatter = config.DateFormatter();
        MaintenanceDAO maintenanceDAO = new MaintenanceDAO(maintenanceRepository, dockDAO, formatter);

        Dock dock = createTestDock(1, 1, List.of());
        Maintenance testMaintenance = createTestMaintenance("2025-05-06_12:00:00", "2025-05-06_12:30:00", dock);

        when(maintenanceRepository.findById(1)).thenReturn(Optional.of(testMaintenance));
        // Act
        Maintenance actualFoundMaintenance = maintenanceDAO.findMaintenanceById(1);

        // Assert
        assertThat(actualFoundMaintenance, is(testMaintenance));
    }

    @Test
    public void should_throw_error_NOT_FOUND_when_no_maintenance_by_id() {
        // Arrange
        DockDAO dockDAO = new DockDAO(dockRepository);
        DateFormatterConfig config = new DateFormatterConfig();
        DateTimeFormatter formatter = config.DateFormatter();
        MaintenanceDAO maintenanceDAO = new MaintenanceDAO(maintenanceRepository, dockDAO, formatter);
        String ExpectedErrorMessage = "Maintenance with ID 1 not found";

        // Act
        boolean exceptionThrown = false;
        ResponseStatusException responseStatusException = null;
        try {
            maintenanceDAO.findMaintenanceById(1);
        } catch (ResponseStatusException exception) {
            exceptionThrown = true;
            responseStatusException = exception;
        }

        // Assert
        assertThat(exceptionThrown, is(true));
        assertThat(responseStatusException.getStatusCode(), is(HttpStatus.NOT_FOUND));
        assertThat(responseStatusException.getMessage(), containsString(ExpectedErrorMessage));
    }

    private Dock createTestDock(int dockNumber, int level, List<Reservation> reservations) {
        Dock dock = new Dock();
        dock.setDockNummer(dockNumber);
        dock.setLevel(level);
        dock.setReservations(reservations);
        return dock;
    }

    private Maintenance createTestMaintenance(String startTime, String endTime, Dock dock) {
        DateFormatterConfig config = new DateFormatterConfig();
        DateTimeFormatter formatter = config.DateFormatter();
        return new Maintenance(Date.from(Instant.from(formatter.parse(startTime))), Date.from(Instant.from(formatter.parse(endTime))), dock);
    }

}
