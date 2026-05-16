package service;

import domain.Direction;
import domain.SignalTiming;
import repository.TimingRepository;

public class TimingService {

    private TimingRepository timingRepository;
    private TrafficService trafficService;

    public TimingService(TimingRepository timingRepository, TrafficService trafficService) {
        this.timingRepository = timingRepository;
        this.trafficService = trafficService;
        System.out.println("TimingRepository initialized");
    }

    public void setSignalTiming(int intersectionId, Direction direction, int greenDuration) {
        // Validate timing parameters
        if (greenDuration < 10) {
            System.out.println("Invalid timing parameters: minimum green duration not met (10s)");
            return;
        }

        timingRepository.updateSignalTiming(intersectionId, direction, greenDuration);
        System.out.println("Signal timing set for intersection " + intersectionId +
                ", direction " + direction +
                ": Y=" + SignalTiming.YELLOW_DURATION + "s, G=" + greenDuration + "s");
    }

    public SignalTiming getSignalTiming(int intersectionId, Direction direction) {
        SignalTiming timing = timingRepository.getSignalTiming(intersectionId, direction);
        if (timing != null) {
            System.out.println("Signal timing retrieved for intersection " + intersectionId +
                    ", direction " + direction);
        }
        return timing;
    }

}
