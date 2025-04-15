package com.superspace.super_space_api.dao;

import com.superspace.super_space_api.models.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<Profile, Long> {
    Profile findByUsername(String username);
}
