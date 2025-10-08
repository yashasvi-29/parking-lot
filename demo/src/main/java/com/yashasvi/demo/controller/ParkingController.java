package com.yashasvi.demo.controller;

import com.yashasvi.demo.entity.Ticket;
import com.yashasvi.demo.service.ParkingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/parking")
public class ParkingController{

    @Autowired
    private ParkingService service;

    //entry gate: park a car
    @PostMapping("/park")
    public Ticket parkCar(@RequestParam String licensePlate){
        return service.parkCar(licensePlate);
    }

    //exit gate: unpark a car
    @PostMapping("/exit/{ticketId}")
    public Ticket exitCar(@PathVariable Long ticketId){
        return service.exitCar(ticketId);
    }
}



