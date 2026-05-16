package controller;

import domain.Vehicle;
import domain.Ticket;
import service.SlotService;
import service.TicketService;
import java.util.Optional;
import java.util.UUID;

public class EntryController {
    private SlotService slotService;
    private TicketService ticketService;

    public EntryController(SlotService slotService, TicketService ticketService) {
        this.slotService = slotService;
        this.ticketService = ticketService;
    }

    public EntryResult enterVehicle(String vehiclePlate, Vehicle.VehicleType vehicleType) {
        // Create a new vehicle instance

        System.out.println("Creating vehicle instance for plate: " + vehiclePlate + " and type: " + vehicleType);

        try {
            Vehicle vehicle = new Vehicle(vehiclePlate, vehicleType);
            System.out.println("Vehicle created with ID: " + vehicle.getId());
            Optional<UUID> slotId = slotService.allocateSlot(vehicleType)
                    .map(slot -> slot.getId());
            if (slotId.isEmpty()) {
                return new EntryResult(false, null, null, "No available slots for vehicle type: " + vehicleType);
            }

            Ticket ticket = ticketService.createTicket(vehicle, slotId.get());
            System.out.println("Ticket created with ID: " + ticket.getId() + " for vehicle ID: " + vehicle.getId()
                    + " in slot ID: " + slotId.get());

            return new EntryResult(true, ticket.getId(), slotId.get(), "Vehicle entered successfully");

        } catch (Exception e) {
            return new EntryResult(false, null, null, "Error creating vehicle: " + e.getMessage());
        }

        // Find an available slot for the vehical type

    }

    public static class EntryResult {
        private boolean success;
        private final UUID ticketId;
        private final UUID slotId;
        private final String message;

        public EntryResult(boolean success, UUID ticketId, UUID slotId, String message) {
            this.success = success;
            this.ticketId = ticketId;
            this.slotId = slotId;
            this.message = message;
        }

        public boolean isSuccess() {
            return success;
        }

        public UUID getTicketId() {
            return ticketId;
        }

        public UUID getSlotId() {
            return slotId;
        }

        public String getMessage() {
            return message;
        }

    }

}
