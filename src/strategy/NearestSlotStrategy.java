package strategy;

import model.ParkingFloor;
import model.ParkingSlot;
import model.Vehicle;

import java.util.List;

public class NearestSlotStrategy implements SlotAllocationStrategy {

    @Override
    public ParkingSlot allocate(Vehicle vehicle, List<ParkingFloor> floors) {
        for (ParkingFloor floor : floors) {
            for (ParkingSlot slot : floor.getSlots()) {
                if (slot.canPark(vehicle)) {
                    return slot;
                }
            }
        }
        return null;
    }
}

