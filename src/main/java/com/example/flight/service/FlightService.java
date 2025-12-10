package com.example.flight.service;
import com.example.flight.model.*;
import java.time.LocalDateTime; import java.util.*; import java.util.stream.Collectors;
public class FlightService {
    private final List<Flight> flights = Collections.synchronizedList(new ArrayList<>());
    private final List<Reservation> reservations = Collections.synchronizedList(new ArrayList<>());
    public void addFlight(Flight f){ flights.add(f); }
    public List<Flight> searchFlights(String dest, LocalDateTime dt){
        return flights.stream().filter(f->f.getDestination().equalsIgnoreCase(dest)
                && f.getDepartureTime().toLocalDate().equals(dt.toLocalDate())
                && f.getAvailableSeats()>0)
                .sorted((a,b)->a.getDepartureTime().compareTo(b.getDepartureTime()))
                .collect(Collectors.toList());
    }
    public Reservation bookFlight(String name,Flight f,int seats){
        synchronized(f){
            if(f.getAvailableSeats()-seats<0) return null;
            if(!f.reserveSeats(seats)) return null;
        }
        Reservation r=new Reservation(name,f,seats);
        reservations.add(r); return r;
    }
    public List<Reservation> getReservationsForCustomer(String name){
        return reservations.stream().filter(r->r.getCustomerName().equalsIgnoreCase(name)).toList();
    }
}