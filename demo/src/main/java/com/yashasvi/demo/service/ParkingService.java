package com.yashasvi.demo.service;

import com.yashasvi.demo.entity.ParkingSpot;
import com.yashasvi.demo.entity.Ticket;
import com.yashasvi.demo.repository.ParkingSpotRepository;
import com.yashasvi.demo.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class ParkingService {
    private final ParkingSpotRepository parkingSpotRepository;
    private final TicketRepository ticketRepository;

    //constructor injection
    public ParkingService(ParkingSpotRepository parkingSpotRepository, TicketRepository ticketRepository) {
        this.parkingSpotRepository = parkingSpotRepository;
        this.ticketRepository = ticketRepository;
    }

    //enter parking: allocate spot+create ticket
    public Ticket parkCar(String licensePlate) {
        //find first free spot
        Optional<ParkingSpot> freeSpot = parkingSpotRepository.findAll()
                .stream()
                .filter(s -> !s.isOccupied())
                .findFirst();

        if (freeSpot.isEmpty()) {
            throw new RuntimeException("No free parking spots available");
        }

        ParkingSpot spot = freeSpot.get();
        spot.setOccupied(true);
        parkingSpotRepository.save(spot);

        Ticket ticket = new Ticket(spot, licensePlate, LocalDateTime.now());
        return ticketRepository.save(ticket);
    }

    //exit parking: free spot + close ticket
    public Ticket exitCar(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        ParkingSpot spot = ticket.getSpot();
        spot.setOccupied(false);
        parkingSpotRepository.save(spot);

        ticket.setExitTime(LocalDateTime.now());
        return ticketRepository.save(ticket);
    }

}
