package com.superspace.super_space_api.dao;

import com.superspace.super_space_api.dto.SpaceShipDTO;
import com.superspace.super_space_api.models.Profile;
import com.superspace.super_space_api.models.SpaceShip;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Component
public class SpaceShipDAO {
    private SpaceShipRepository spaceShipRepository;

    public SpaceShipDAO(SpaceShipRepository spaceShipRepository) {
        this.spaceShipRepository = spaceShipRepository;
    }

    public List<SpaceShip> getAllSpaceShips() {
        List<SpaceShip> spaceShips = this.spaceShipRepository.findAll();
        if (spaceShips == null || spaceShips.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "No ships found"
            );
        } else {
            return spaceShips;
        }
    }

    public SpaceShip createSpaceShip(SpaceShipDTO spaceShipDTO, Profile profile) {
        SpaceShip spaceShip = new SpaceShip(spaceShipDTO.name, spaceShipDTO.type, spaceShipDTO.size, spaceShipDTO.imageUrl, profile, spaceShipDTO.dangerousCargo);
        return this.spaceShipRepository.save(spaceShip);
    }
}
