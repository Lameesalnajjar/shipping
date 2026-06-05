package com.example.warehouseservice.controller;

import com.example.warehouseservice.model.PickList;
import com.example.warehouseservice.repository.PickListRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/warehouse")
public class WarehouseController {

    @Autowired
    private PickListRepository pickListRepository;

    private final RestTemplate restTemplate = new RestTemplate();

    //  (Ready for Shipping)
    @PostMapping("/fulfill/{orderId}")
    public PickList fulfillOrder(@PathVariable Long orderId, @RequestParam String staffName) {
        //  إنشاء وحفظ قائمة التجهيز بالمستودع
        PickList pickList = new PickList(orderId, staffName, "FULFILLED");
        pickListRepository.save(pickList);

        //  الاتصال التلقائي بخدمة الشحن لإنشاء شحنة جديدة فوراً
        String shippingUrl = "http://localhost:8084/api/shipping/create";

        Map<String, Object> shippingRequest = new HashMap<>();
        shippingRequest.put("orderId", orderId);
        shippingRequest.put("customerName", "Customer of Order #" + orderId);
        shippingRequest.put("deliveryAddress("Main Street, Block A");
                shippingRequest.put("carrierId", 1L);

        try {
            // إرسال الطلب لخدمة الشحن
            restTemplate.postForObject(shippingUrl, shippingRequest, Object.class);
        } catch (Exception e) {
            System.out.println("ملاحظة: خدمة الشحن قد تكون متوقفة حالياً، ولكن تم حفظ التجهيز بنجاح.");
        }

        return pickList;
    }
}