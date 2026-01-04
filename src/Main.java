import enums.VehicleType;
import factory.VehicleFactory;
import model.ParkingFloor;
import model.ParkingSlot;
import model.Ticket;
import model.Vehicle;
import services.ParkingLot;
import strategy.NearestSlotStrategy;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        // Create slots
        List<ParkingSlot> slots = Arrays.asList(
                new ParkingSlot(1, VehicleType.CAR),
                new ParkingSlot(2, VehicleType.CAR),
                new ParkingSlot(3, VehicleType.BIKE)
        );

        // Create floor
        ParkingFloor floor1 = new ParkingFloor(1, slots);

        // Create parking lot with strategy
        ParkingLot parkingLot = new ParkingLot(
                Arrays.asList(floor1),
                new NearestSlotStrategy()
        );

        // Create vehicle using Factory
        Vehicle car = VehicleFactory.createVehicle("KA-01-1234", VehicleType.CAR);

        // Park
        Ticket ticket = parkingLot.parkVehicle(car);
        if (ticket != null) {
            System.out.println("Vehicle parked. Ticket ID: " + ticket.getTicketId());
        }

        // Unpark
        parkingLot.unparkVehicle(ticket.getTicketId());
        System.out.println("Vehicle unparked.");
    }
}


//    Problem Statement (What the interviewer gives)
//    Parking Lot – Machine Coding Round
//
//    Design a Parking Lot system that supports parking and unparking of vehicles.
//
//    Requirements
//
//    The parking lot has multiple floors
//
//    Each floor has multiple parking slots
//
//    Support different vehicle types:
//
//    BIKE
//
//            CAR
//
//    TRUCK
//
//    Each vehicle type can park only in compatible slot types
//
//    On parking:
//
//    Allocate the nearest available slot
//
//    Generate a parking ticket
//
//    On unparking:
//
//    Free the slot using the ticket
//
//    Keep the system extensible and clean

//    Out of Scope (unless asked)
//
//    Payments
//
//            Database
//
//    Concurrency
//
//    REST APIs

//    Design Patterns Explicitly Used
//
//    Facade Pattern → ParkingLot
//
//    Strategy Pattern → SlotAllocationStrategy
//
//    Factory Pattern → VehicleFactory
//
//    Composition + SRP → core design
//
//    Encapsulation → slot state control