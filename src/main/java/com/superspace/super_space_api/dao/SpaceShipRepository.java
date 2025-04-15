package com.superspace.super_space_api.dao;

import com.superspace.super_space_api.models.SpaceShip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpaceShipRepository extends JpaRepository<SpaceShip, Integer> {

}
