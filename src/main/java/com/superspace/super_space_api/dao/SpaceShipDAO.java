package com.superspace.super_space_api.dao;

import com.superspace.super_space_api.models.SpaceShip;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SpaceShipDAO {
    private SpaceShipRepository spaceShipRepository;

    public SpaceShipDAO(SpaceShipRepository spaceShipRepository) {
        this.spaceShipRepository = spaceShipRepository;
    }

    public List<SpaceShip> getAllSpaceShips() {
        return this.spaceShipRepository.findAll();
    }
}
