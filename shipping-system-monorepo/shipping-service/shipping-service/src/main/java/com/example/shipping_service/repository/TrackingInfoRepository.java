package com.example.shippingservice.repository;

import com.example.shippingservice.model.TrackingInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TrackingInfoRepository extends JpaRepository<TrackingInfo, Long> {
    // جلب كل تحديثات التتبع الخاصة بشحنة معينة وترتيبها
    List<TrackingInfo> findByShipmentIdOrderByUpdatedAtDesc(Long shipmentId);
}