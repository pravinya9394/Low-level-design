package strategy;

import model.ParkingFloor;
import model.ParkingSlot;
import model.Vehicle;

import java.util.List;

public interface SlotAllocationStrategy {
    ParkingSlot allocate(Vehicle vehicle, List<ParkingFloor> floors);
}
