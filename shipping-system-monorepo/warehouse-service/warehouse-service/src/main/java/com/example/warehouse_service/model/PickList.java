package com.example.warehouseservice.model;

import jakarta.persistence.*;

@Entity
@Table(name = "pick_lists")
public class PickList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long orderId;
    private String staffName;
    private String status;

    public PickList() {}

    public PickList(Long orderId, String staffName, String status) {
        this.orderId = orderId;
        this.staffName = staffName;
        this.status = status;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public String getStaffName() { return staffName; }
    public void setStaffName(String staffName) { this.staffName = staffName; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}