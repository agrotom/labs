package net.at.lab03.callback;

public interface OnTimerActionListener {
    void onStartTimer(String id, long delayMs);
    void onStopTimer(String id);
}