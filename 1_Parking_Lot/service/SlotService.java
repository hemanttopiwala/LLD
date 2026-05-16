package service;

import java.util.Optional;
import java.util.UUID;

import domain.ParkingLot;
import domain.Vehical;
import repository.SlotRepository;

public class SlotService {

    private SlotRepository slotRepository;

    public SlotService(SlotRepository slotRepository) {
        this.slotRepository = slotRepository;
    }

    public Optional<ParkingLot> allocateSlot(Vehical.VehicalType vehicleType) {
        System.out.println("[SERVICE] Allocating slot for vehicle type: " + vehicleType);

        Optional<ParkingLot> slot = slotRepository.allocateSlot(vehicleType);
        if (slot.isPresent()) {
            System.out.println("[SERVICE] Slot allocated successfully: " + slot.get().getId());
        } else {
            System.out.println("[SERVICE] No available slots for vehicle type: " + vehicleType);
        }

        return slot;
    }

    public void releaseSlot(UUID slotId) {
        System.out.println("[SERVICE] Releasing slot: " + slotId);
        slotRepository.releaseSlot(slotId);
        System.out.println("[SERVICE] Slot released successfully: " + slotId);
    }

    public ParkingLot createSlot(Vehical.VehicalType slotType, int floorNumber) {
        ParkingLot slot = new ParkingLot(slotType, floorNumber);
        slotRepository.save(slot);
        return slot;
    }

    public long getAvailableSlotCount(Vehical.VehicalType vehicleType) {
        return slotRepository.findAvailableSlots(vehicleType).size();
    }

}
