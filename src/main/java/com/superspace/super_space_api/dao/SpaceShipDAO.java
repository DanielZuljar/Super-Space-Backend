package com.superspace.super_space_api.dao;

import com.superspace.super_space_api.dto.SpaceShipDTO;
import com.superspace.super_space_api.models.Profile;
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

    public SpaceShip createSpaceShip(SpaceShipDTO spaceShipDTO, Profile profile) {
        SpaceShip spaceShip = new SpaceShip(spaceShipDTO.name, spaceShipDTO.type, spaceShipDTO.size, spaceShipDTO.imageUrl, profile, spaceShipDTO.dangerousCargo);
        return this.spaceShipRepository.save(spaceShip);
    }
}
