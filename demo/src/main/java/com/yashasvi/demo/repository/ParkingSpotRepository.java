package com.yashasvi.demo.repository;

import com.yashasvi.demo.entity.ParkingSpot;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParkingSpotRepository extends JpaRepository<ParkingSpot, Long>{
}
