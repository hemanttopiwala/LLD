package domain;

public class VehicleCounter {
    private Direction direction;
    private int count;
    private long lastUpdatedTime;

    public VehicleCounter(Direction direction) {
        this.direction = direction;
        this.count = 0;
        this.lastUpdatedTime = System.currentTimeMillis();
    }

    public Direction getDirection() {
        return direction;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
        this.lastUpdatedTime = System.currentTimeMillis();
        System.out.println("Vehicle count updated for " + direction + ": " + count);
    }

    public void incrementCount() {
        this.count++;
        this.lastUpdatedTime = System.currentTimeMillis();
        System.out.println("Vehicle count incremented for " + direction + ": " + count);
    }

    public void resetCount() {
        this.count = 0;
        this.lastUpdatedTime = System.currentTimeMillis();
        System.out.println("Vehicle count reset for " + direction);
    }

    public long getLastUpdatedTime() {
        return lastUpdatedTime;
    }

    public String toString() {
        return "VehicleCounter{" +
                "direction=" + direction +
                ", count=" + count +
                ", lastUpdated=" + lastUpdatedTime +
                '}';
    }

}
