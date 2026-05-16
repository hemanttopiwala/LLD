package domain;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Floor {

    private UUID id;
    private int floorNumber;
    private List<ParkingLot> slots;

    public Floor(int floorNumber) {
        this.id = UUID.randomUUID();
        this.floorNumber = floorNumber;
        this.slots = new ArrayList<>();
    }

    public Floor(int floorNumber, List<ParkingLot> parkingLots) {
        this.id = UUID.randomUUID();
        this.floorNumber = floorNumber;
        this.slots = parkingLots != null ? parkingLots : new ArrayList<>();
    }

    public void addSlot(ParkingLot slot) {
        this.slots.add(slot);
    }

    public List<ParkingLot> getAvailableSlots(Vehical.VehicalType vehicleType) {
        List<ParkingLot> availableSlots = new ArrayList<>();
        for (ParkingLot slot : slots) {
            if (slot.getSlotType() == vehicleType && !slot.isOccupied()) {
                availableSlots.add(slot);
            }
        }
        return availableSlots;
    }

    public UUID getId() {
        return id;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public List<ParkingLot> getParkingLots() {
        return slots;
    }

    public int getAvailableSlotsCount(Vehical.VehicalType vehicleType) {
        return getAvailableSlots(vehicleType).size();
    }

    public int getSlotCount() {
        return slots.size();
    }

    public int getTotalSlots() {
        return slots.size();
    }

}