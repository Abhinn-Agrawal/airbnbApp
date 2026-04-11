package com.example.airbnbApp.repository;

import com.example.airbnbApp.entity.Inventory;
import com.example.airbnbApp.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface InventoryRepository extends JpaRepository<Inventory, Integer> {
    void deleteByDateAfterAndRoom(LocalDate date, Room room);
}
