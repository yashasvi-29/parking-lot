package com.yashasvi.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ticket")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private ParkingSpot spot;

    @Column(nullable = false)
    private String licensePlate;

    private LocalDateTime entryTime;
    private LocalDateTime exitTime;

    public Ticket() {}

    public Ticket(ParkingSpot spot, String licensePlate, LocalDateTime entryTime) {
        this.spot = spot;
        this.licensePlate = licensePlate;
        this.entryTime = entryTime;
    }

    public Long getId() {
        return id;
    }

    public ParkingSpot getSpot(){
        return spot;
    }

    public void setSpot(ParkingSpot spot){
        this.spot = spot;
    }

    public String getLicensePlate(){
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate){
        this.licensePlate = licensePlate;
    }

    public LocalDateTime getEntryTime(){
        return entryTime;
    }

    public void setEntryTime(LocalDateTime entryTime){
        this.entryTime = entryTime;
    }

    public LocalDateTime getExitTime(){
        return exitTime;
    }

    public void setExitTime(LocalDateTime exitTime){
        this.exitTime = exitTime;
    }
}
