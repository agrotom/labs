package net.at.lab03.models;

import org.jetbrains.annotations.NotNull;

public class Timer {

    public enum TimerStatus {
        RUNNING,
        PAUSED,
        STOPPED
    }

    private long totalTime = 0;
    private long timeLeft = 0;
    private String id = "No name";
    private String name = "No name";

    private TimerStatus status = TimerStatus.STOPPED;

    public Timer(long totalTime, String id, String name) {
        this.totalTime = totalTime;
        this.timeLeft = totalTime;
        this.id = id;
        this.name = name;
    }

    public void setTimeLeft(long timeLeft) throws IllegalArgumentException {
        if (timeLeft < 0) {
            throw new IllegalArgumentException("Timer's left time must be positive or zero!");
        }

        this.timeLeft = timeLeft;
    }

    public long getTimeLeft() {
        return timeLeft;
    }

    public void setTotalTime(long totalTime) throws IllegalArgumentException {
        if (totalTime < 0) {
            throw new IllegalArgumentException("Timer's left time must be positive or zero!");
        }

        this.totalTime = totalTime;
        this.timeLeft = totalTime;
    }

    public long getTotalTime() {
        return totalTime;
    }

    public boolean down() {
        if (timeLeft < 1) {
            return true;
        }

        return --timeLeft < 1;
    }

    public void setStatus(@NotNull TimerStatus status) {
        this.status = status;
    }

    public TimerStatus getStatus() {
        return status;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
