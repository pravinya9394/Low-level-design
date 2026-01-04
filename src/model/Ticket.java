package model;

public class Ticket {
    private final String ticketId;
    private final ParkingSlot slot;
    private final Vehicle vehicle;

    public Ticket(String ticketId, ParkingSlot slot, Vehicle vehicle) {
        this.ticketId = ticketId;
        this.slot = slot;
        this.vehicle = vehicle;
    }

    public ParkingSlot getSlot() {
        return slot;
    }

    public String getTicketId() {
        return ticketId;
    }
}

