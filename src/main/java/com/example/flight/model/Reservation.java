package com.example.flight.model;
public class Reservation {
    private final String customerName;
    private final Flight flight;
    private final int seatsBooked;
    public Reservation(String name, Flight flight, int seats){
        this.customerName=name;this.flight=flight;this.seatsBooked=seats;
    }
    public String getCustomerName(){return customerName;}
    public Flight getFlight(){return flight;}
    public int getSeatsBooked(){return seatsBooked;}
    public String toString(){return "Reservation["+customerName+","+flight.getFlightNumber()+", seats="+seatsBooked+"]";}
}