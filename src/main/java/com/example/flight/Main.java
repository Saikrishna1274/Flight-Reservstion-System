package com.example.flight;
import com.example.flight.model.*; import com.example.flight.service.*;
import java.time.*; import java.util.*;
public class Main {
    private static FlightService svc=new FlightService();
    public static void main(String[] args){
        seed();
        Scanner sc=new Scanner(System.in);
        while(true){
            System.out.println("1 Search 2 Book 3 My Reservations 0 Exit");
            String o=sc.nextLine();
            if(o.equals("1")) search(sc);
            else if(o.equals("2")) book(sc);
            else if(o.equals("3")) view(sc);
            else if(o.equals("0")) return;
        }
    }
    static void seed(){
        svc.addFlight(new Flight("FL100","NY",LocalDateTime.now().plusDays(1).withHour(9),10));
        svc.addFlight(new Flight("FL101","NY",LocalDateTime.now().plusDays(1).withHour(15),5));
    }
    static void search(Scanner sc){
        System.out.print("Dest: ");String d=sc.nextLine();
        System.out.print("Date yyyy-mm-dd: ");LocalDate date=LocalDate.parse(sc.nextLine());
        svc.searchFlights(d,date.atStartOfDay()).forEach(System.out::println);
    }
    static void book(Scanner sc){
        System.out.print("Name: ");String n=sc.nextLine();
        System.out.print("Dest: ");String d=sc.nextLine();
        System.out.print("Date yyyy-mm-dd: ");LocalDate date=LocalDate.parse(sc.nextLine());
        List<Flight> list=svc.searchFlights(d,date.atStartOfDay());
        for(int i=0;i<list.size();i++) System.out.println((i+1)+") "+list.get(i));
        System.out.print("Choose: ");int c=Integer.parseInt(sc.nextLine());
        Flight f=list.get(c-1);
        System.out.print("Seats: ");int s=Integer.parseInt(sc.nextLine());
        System.out.println(svc.bookFlight(n,f,s));
    }
    static void view(Scanner sc){
        System.out.print("Name: ");String n=sc.nextLine();
        svc.getReservationsForCustomer(n).forEach(System.out::println);
    }
}