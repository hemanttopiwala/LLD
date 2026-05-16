package domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class Ticket {

    private UUID id;
    private UUID vehicalId;
    private UUID slotId;
    private LocalDateTime entryTime;
    private boolean isActive;

    public Ticket(UUID vehicalId, UUID slotId) {
        this.id = UUID.randomUUID();
        this.vehicalId = vehicalId;
        this.slotId = slotId;
        this.entryTime = LocalDateTime.now();
        this.isActive = true;
    }

    public void deactivate() {
        this.isActive = false;
    }

    public UUID getId() {
        return id;
    }

    public UUID getVehicalId() {
        return vehicalId;
    }

    public UUID getSlotId() {
        return slotId;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public boolean isActive() {
        return isActive;
    }

    public String toString() {
        return "Ticket{id=" + id + ", vehicalId=" + vehicalId + ", slotId=" + slotId + ", entryTime=" + entryTime
                + ", isActive=" + isActive + "}";
    }

}