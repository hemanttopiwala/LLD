package domain;

public class SignalTiming {
    private int intersectionId;
    private Direction direction;
    private int greenDuration; // in seconds
    private boolean isDynamic; // Indicates if the timing is dynamic based on traffic conditions

    // Constant yellow duration for safety (3 seconds)
    public static final int YELLOW_DURATION = 3;

    public SignalTiming(int intersectionId, Direction direction) {
        this.intersectionId = intersectionId;
        this.direction = direction;
        this.greenDuration = 45; // Default 45 seconds
        this.isDynamic = false;
        System.out.println("Signal timing created for intersection " + intersectionId + ", direction " + direction);
    }

    /// Getters
    public int getIntersectionId() {
        return intersectionId;
    }

    public Direction getDirection() {
        return direction;
    }

    public int getYellowDuration() {
        return YELLOW_DURATION;
    }

    public int getGreenDuration() {
        return greenDuration;
    }

    public boolean isDynamic() {
        return isDynamic;
    }

    // Setters
    public void setGreenDuration(int greenDuration) {
        this.greenDuration = greenDuration;
        System.out.println("Green duration set to " + greenDuration + " seconds for " + direction);
    }

    public void setDynamic(boolean dynamic) {
        this.isDynamic = dynamic;
        System.out.println("Dynamic timing " + (dynamic ? "enabled" : "disabled") + " for " + direction);
    }

    public void updateTiming(int greenDuration) {
        this.greenDuration = greenDuration;
        System.out.println("Updated green duration to " + greenDuration + " seconds for " + direction);
    }
}
