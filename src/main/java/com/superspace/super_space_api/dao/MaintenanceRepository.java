package com.superspace.super_space_api.dao;

import com.superspace.super_space_api.models.Dock;
import com.superspace.super_space_api.models.Maintenance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MaintenanceRepository extends JpaRepository<Maintenance, Integer> {
    List<Maintenance> findAllByDock(Dock dock);
}
