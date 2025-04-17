package com.superspace.super_space_api.services;

import com.superspace.super_space_api.models.Profile;
import org.springframework.stereotype.Service;

@Service
public class AccessChecker {


    public boolean checkOwnsSpaceship(Profile profile, int spaceShipId) {
        return profile.getSpaceShips().stream().anyMatch(spaceShip -> spaceShip.getId() == spaceShipId);
    }
}
