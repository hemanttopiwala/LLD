package domain;

import java.util.UUID;

public class Vehical {
    private UUID id;
    private String vehicalPlate;
    private VehicalType vehicalType;

    public enum VehicalType {
        CAR, BIKE, TRUCK, EV
    }

    public Vehical(String vehicalPlate, VehicalType vehicalType) {
        this.id = UUID.randomUUID();
        this.vehicalPlate = vehicalPlate;
        this.vehicalType = vehicalType;
    }

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    public String getVehicalPlate() {
        return vehicalPlate;
    }

    public VehicalType getVehicalType() {
        return vehicalType;
    }

}