package com.example.shippingservice.controller;

import com.example.shippingservice.model.Shipment;
import com.example.shippingservice.model.TrackingInfo;
import com.example.shippingservice.repository.ShipmentRepository;
import com.example.shippingservice.repository.TrackingInfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shipping")
public class ShippingController {

    @Autowired
    private ShipmentRepository shipmentRepository;

    @Autowired
    private TrackingInfoRepository trackingInfoRepository;

    // 1. إنشاء شحنة جديدة (حستقبلها لاحقاً من الـ Order أو Warehouse)
    @PostMapping("/create")
    public Shipment createShipment(@RequestBody Shipment shipment) {
        shipment.setStatus("PENDING");
        return shipmentRepository.save(shipment);
    }

    // 2. إضافة تحديث جديد لتتبع الشحنة
    @PostMapping("/track/add")
    public TrackingInfo addTrackingStep(@RequestBody TrackingInfo trackingInfo) {
        // تحديث حالة الشحنة الأساسية بناءً على التتبع الجديد
        shipmentRepository.findById(trackingInfo.getShipmentId()).ifPresent(shipment -> {
            shipment.setStatus(trackingInfo.getStatusDescription());
            shipmentRepository.save(shipment);
        });
        return trackingInfoRepository.save(trackingInfo);
    }

    // 3. جلب تفاصيل شحنة معينة مع كل خطوات التتبع الخاصة بها
    @GetMapping("/{shipmentId}/history")
    public List<TrackingInfo> getShipmentHistory(@PathVariable Long shipmentId) {
        return trackingInfoRepository.findByShipmentIdOrderByUpdatedAtDesc(shipmentId);
    }

    // 4. جلب كل الشحنات الموجودة بالنظام
    @GetMapping("/all")
    public List<Shipment> getAllShipments() {
        return shipmentRepository.findAll();
    }
}