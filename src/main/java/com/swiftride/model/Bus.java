package com.swiftride.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

// One Bus object = one row of the table "buses".
// The column names follow your ERD: id, bus_number, plate_number,
// total_seats, bus_type, status, create_at
@Entity
@Table(name = "buses")
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "bus_number", nullable = false, unique = true)
    private String busNumber;                                  // BUS-101

    @NotBlank
    @Column(name = "plate_number", nullable = false, unique = true)
    private String plateNumber;                                // 2AB-1234

    @Min(1)
    @Max(100)
    @Column(name = "total_seats", nullable = false)
    private int totalSeats;

    @NotBlank
    @Column(name = "bus_type", nullable = false)
    private String busType;                                    // Standard, VIP, Luxury ...

    @NotBlank
    @Pattern(regexp = "Active|Maintenance|Inactive")
    @Column(nullable = false)
    private String status = "Active";

    // The ERD calls this column "create_at". It is filled automatically
    // the first time the bus is saved, and never changed after.
    @Column(name = "create_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    void setCreatedTime() {
        createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getBusNumber() { return busNumber; }
    public void setBusNumber(String busNumber) { this.busNumber = busNumber; }
    public String getPlateNumber() { return plateNumber; }
    public void setPlateNumber(String plateNumber) { this.plateNumber = plateNumber; }
    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }
    public String getBusType() { return busType; }
    public void setBusType(String busType) { this.busType = busType; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}