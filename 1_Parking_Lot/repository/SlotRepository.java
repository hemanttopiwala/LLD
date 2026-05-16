package repository;

import domain.ParkingLot;
import domain.Vehical;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class SlotRepository {
    private Map<UUID, ParkingLot> slots = new ConcurrentHashMap<>();

    public ParkingLot save(ParkingLot slot) {
        slots.put(slot.getId(), slot);
        return slot;
    }

    public Optional<ParkingLot> findById(UUID slotId) {
        return Optional.ofNullable(slots.get(slotId));
    }

    public List<ParkingLot> findAvailableSlots(Vehical.VehicalType vehicleType) {
        return slots.values().stream()
                .filter(slot -> slot.getSlotType() == vehicleType && !slot.isOccupied())
                .collect(Collectors.toList());
    }

    public Optional<ParkingLot> allocateSlot(Vehical.VehicalType vehicleType) {
        return slots.values().stream()
                .filter(slot -> slot.getSlotType() == vehicleType && !slot.isOccupied())
                .findFirst()
                .map(slot -> {
                    slot.setOccupied(true);
                    return slot;
                });
    }

    public void releaseSlot(UUID slotId) {
        slots.computeIfPresent(slotId, (id, slot) -> {
            slot.setOccupied(false);
            return slot;
        });
    }

    public Map<Vehical.VehicalType, Long> getSlotStatistics() {
        return slots.values().stream()
                .collect(Collectors.groupingBy(
                        ParkingLot::getSlotType,
                        Collectors.counting()));
    }

    public void clear() {
        slots.clear();
    }
}