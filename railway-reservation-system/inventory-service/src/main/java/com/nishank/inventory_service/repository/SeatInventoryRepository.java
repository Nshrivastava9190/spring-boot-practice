package com.nishank.inventory_service.repository;

import com.nishank.inventory_service.entity.SeatInventory;
import org.springframework.data.jpa.repository.JpaRepository;


public interface SeatInventoryRepository extends JpaRepository<SeatInventory, Long> {

}