package com.yashasvi.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "parking_spot")
public class ParkingSpot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private boolean occupied;

    public ParkingSpot(){}

    public ParkingSpot(boolean occupied){
        this.occupied = occupied;
    }

    public Long getId(){
        return id;
    }

    public boolean isOccupied(){
        return occupied;
    }

    public void setOccupied(boolean occupied){
        this.occupied = occupied;
    }
}
