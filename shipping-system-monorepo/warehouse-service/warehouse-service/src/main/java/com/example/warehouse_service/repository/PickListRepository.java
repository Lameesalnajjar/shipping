package com.example.warehouseservice.repository;

import com.example.warehouseservice.model.PickList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PickListRepository extends JpaRepository<PickList, Long> {
}