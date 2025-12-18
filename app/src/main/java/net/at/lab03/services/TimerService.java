package net.at.lab03.services;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;

import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;

import net.at.lab03.models.Timer;

import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class TimerService extends Service {

    public static final String ACTION_START_TIMER = "START_TIMER";
    public static final String ACTION_STOP_TIMER = "STOP_TIMER";

    public static final String GLOBAL_TIMER_ID = "global_timer";

    public static final String EXTRA_ID = "id";
    public static final String EXTRA_DURATION = "duration_ms";
    public static final String EXTRA_REMAIN = "remain_ms";

    private static final int NOTIFICATION_ID = 1;

    private final Map<String, Long> timers = new ConcurrentHashMap<>();
    private ScheduledExecutorService scheduler;

    @Override
    public void onCreate() {
        super.onCreate();

        startForeground(NOTIFICATION_ID, createNotification());

        scheduler = Executors.newSingleThreadScheduledExecutor();
        scheduler.scheduleWithFixedDelay(this::tick, 0, 1, TimeUnit.SECONDS);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {

        if (intent != null && intent.getAction() != null) {

            String action = intent.getAction();

            if (ACTION_START_TIMER.equals(action)) {

                String id = intent.getStringExtra(EXTRA_ID);
                long duration = intent.getLongExtra(EXTRA_DURATION, 0);

                if (id != null && duration > 0) {
                    timers.put(id, duration);
                }

            } else if (ACTION_STOP_TIMER.equals(action)) {

                String id = intent.getStringExtra(EXTRA_ID);
                if (id != null) {
                    timers.remove(id);
                }
            }
        }

        return START_STICKY;
    }

    public void startTimer(@NotNull Timer timer) {
        timers.put(timer.getId(), timer.getTimeLeft());
    }

    public void stopTimer(@NotNull String id) {
        timers.remove(id);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        scheduler.shutdownNow();
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    private void tick() {
        for (Map.Entry<String, Long> entry : timers.entrySet()) {

            String id = entry.getKey();
            entry.setValue(entry.getValue() - 1);

            if (entry.getValue() <= 0) {
                timers.remove(id);
            }

            sendTick(id, entry.getValue());
        }
    }

    private void sendTick(@NotNull String id, long remainMs) {
        Intent intent = new Intent(GLOBAL_TIMER_ID);
        intent.putExtra(EXTRA_ID, id);
        intent.putExtra(EXTRA_REMAIN, remainMs);

        sendBroadcast(intent);
    }

    private Notification createNotification() {
        String channelId = "timer_channel";

        NotificationChannel channel = new NotificationChannel(
                channelId,
                "Timer Service",
                NotificationManager.IMPORTANCE_LOW
        );
        getSystemService(NotificationManager.class)
                .createNotificationChannel(channel);

        return new NotificationCompat.Builder(this, channelId)
                .setContentTitle("Таймеры работают")
                .setContentText("Сервис активен")
                .build();
    }

}
