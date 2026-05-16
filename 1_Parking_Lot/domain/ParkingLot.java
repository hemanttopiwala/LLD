package domain;

import java.util.UUID;

public class ParkingLot {

    private UUID id;
    private Vehical.VehicalType slotType;
    private boolean isOccupied;
    private int floorNumber;

    public ParkingLot(Vehical.VehicalType slotType, int floorNumber) {
        this.id = UUID.randomUUID();
        this.slotType = slotType;
        this.isOccupied = false;
        this.floorNumber = floorNumber;
    }

    public UUID getId() {
        return id;
    }

    public Vehical.VehicalType getSlotType() {
        return slotType;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public String toString() {
        return "ParkingSlot{" +
                "id=" + id +
                ", slotType=" + slotType +
                ", isOccupied=" + isOccupied +
                ", floorNumber=" + floorNumber +
                '}';
    }

}