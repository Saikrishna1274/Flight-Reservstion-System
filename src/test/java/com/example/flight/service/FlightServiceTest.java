package com.example.flight.service;
import com.example.flight.model.*;import org.junit.jupiter.api.*;import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;
public class FlightServiceTest {
    FlightService svc; Flight f;
    @BeforeEach void setup(){
        svc=new FlightService();
        f=new Flight("TST","X",LocalDateTime.now().plusDays(1),3);
        svc.addFlight(f);
    }
    @Test void testSearch(){assertFalse(svc.searchFlights("X",LocalDateTime.now().plusDays(1)).isEmpty());}
    @Test void testBook(){assertNotNull(svc.bookFlight("A",f,2));assertEquals(1,f.getAvailableSeats());}
    @Test void testOverbook(){svc.bookFlight("A",f,3);assertNull(svc.bookFlight("B",f,1));}
}