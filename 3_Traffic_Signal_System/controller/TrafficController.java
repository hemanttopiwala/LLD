package controller;

import service.TrafficService;
import domain.Direction;

public class TrafficController {

    private TrafficService trafficService;

    public TrafficController(TrafficService trafficService) {
        this.trafficService = trafficService;
        System.out.println("TrafficController initialized with TrafficService.");
    }

    public void updateVehicleCount(Direction direction, int count) {
        System.out.println("TrafficController: Updating vehicle count to " + count);
        trafficService.updateVehicleCount(direction, count);
    }

    public int getVehicleCount(Direction direction) {
        System.out.println("Getting vehicle count for " + direction);
        return trafficService.getVehicleCount(direction);
    }

    public void incrementVehicleCount(Direction direction) {
        System.out.println("Incrementing vehicle count for " + direction);
        trafficService.incrementVehicleCount(direction);
    }

    public void resetVehicleCount(Direction direction) {
        System.out.println("Resetting vehicle count for " + direction);
        trafficService.resetVehicleCount(direction);
    }

    public void displayTrafficStatus() {
        System.out.println("=== Traffic Status ===");
        for (Direction direction : Direction.values()) {
            int count = trafficService.getVehicleCount(direction);
            System.out.println(direction + ": " + count + " vehicles");
        }
        System.out.println("=====================");
    }

    public void detectTrafficConditions() {
        System.out.println("Detecting traffic conditions for all directions");
        for (Direction direction : Direction.values()) {
            trafficService.detectTrafficCondition(direction);
        }
    }

}
