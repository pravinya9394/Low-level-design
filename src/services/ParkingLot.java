package services;

import model.ParkingFloor;
import model.ParkingSlot;
import model.Ticket;
import model.Vehicle;
import strategy.SlotAllocationStrategy;

import java.util.*;

public class ParkingLot {

    private final List<ParkingFloor> floors;
    private final SlotAllocationStrategy allocationStrategy;
    private final Map<String, Ticket> activeTickets = new HashMap<>();

    public ParkingLot(List<ParkingFloor> floors,
                      SlotAllocationStrategy allocationStrategy) {
        this.floors = floors;
        this.allocationStrategy = allocationStrategy;
    }

    public Ticket parkVehicle(Vehicle vehicle) {
        ParkingSlot slot = allocationStrategy.allocate(vehicle, floors);

        if (slot == null) {
            return null; // No slot available
        }

        slot.park(vehicle);
        String ticketId = UUID.randomUUID().toString();
        Ticket ticket = new Ticket(ticketId, slot, vehicle);
        activeTickets.put(ticketId, ticket);
        return ticket;
    }

    public void unparkVehicle(String ticketId) {
        Ticket ticket = activeTickets.get(ticketId);
        if (ticket != null) {
            ticket.getSlot().unpark();
            activeTickets.remove(ticketId);
        }
    }
}

