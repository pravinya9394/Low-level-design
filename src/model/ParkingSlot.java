package model;

import enums.VehicleType;

public class ParkingSlot {
    private final int slotId;
    private final VehicleType supportedType;
    private Vehicle parkedVehicle;

    public ParkingSlot(int slotId, VehicleType supportedType) {
        this.slotId = slotId;
        this.supportedType = supportedType;
    }

    public boolean canPark(Vehicle vehicle) {
        return parkedVehicle == null && vehicle.getType() == supportedType;
    }

    public void park(Vehicle vehicle) {
        this.parkedVehicle = vehicle;
    }

    public void unpark() {
        this.parkedVehicle = null;
    }

    public int getSlotId() {
        return slotId;
    }
}

