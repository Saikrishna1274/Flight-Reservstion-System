package com.example.flight.model;
import java.time.LocalDateTime;
public class Flight {
    private final String flightNumber;
    private final String destination;
    private final LocalDateTime departureTime;
    private int availableSeats;
    public Flight(String fn,String d,LocalDateTime dt,int s){
        this.flightNumber=fn;this.destination=d;this.departureTime=dt;this.availableSeats=s;
    }
    public String getFlightNumber(){return flightNumber;}
    public String getDestination(){return destination;}
    public LocalDateTime getDepartureTime(){return departureTime;}
    public int getAvailableSeats(){return availableSeats;}
    public synchronized boolean reserveSeats(int seats){
        if(seats<=0) return false;
        if(availableSeats-seats<0) return false;
        availableSeats-=seats; return true;
    }
    public synchronized void releaseSeats(int seats){ if(seats>0) availableSeats+=seats; }
    public String toString(){
        return "Flight["+flightNumber+"->"+destination+" "+departureTime+", seats="+availableSeats+"]";
    }
}