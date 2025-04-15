package com.superspace.super_space_api.dao;

import com.superspace.super_space_api.models.Dock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DockRepository extends JpaRepository<Dock,Integer> {

}
