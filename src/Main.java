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