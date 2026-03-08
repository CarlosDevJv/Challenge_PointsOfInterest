package com.carlos.gps.repository;

import com.carlos.gps.entities.POI;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface POIRepository extends JpaRepository<POI, Integer> {
}
