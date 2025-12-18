package net.at.lab03;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import net.at.lab03.adapter.TimerAdapter;
import net.at.lab03.callback.OnTimerActionListener;
import net.at.lab03.models.Timer;
import net.at.lab03.services.TimerService;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements OnTimerActionListener {
    private final ArrayList<Timer> timers = new ArrayList<>();

    private TimerAdapter adapter;

    private final BroadcastReceiver receiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            String id = intent.getStringExtra(TimerService.EXTRA_ID);
            long remain = intent.getLongExtra(TimerService.EXTRA_REMAIN, 0);

            timers.stream().filter(timer -> timer.getId().equals(id)).forEach(timer -> {
                if (remain == 0) {
                    timer.setTimeLeft(timer.getTotalTime());
                    timer.setStatus(Timer.TimerStatus.STOPPED);
                }
                else {
                    timer.setTimeLeft(remain);
                }

                adapter.notifyItemChanged(timers.indexOf(timer));
            });
        }
    };

    @Override
    protected void onStart() {
        super.onStart();
        registerReceiver(receiver, new IntentFilter(TimerService.GLOBAL_TIMER_ID), RECEIVER_NOT_EXPORTED);
    }

    @Override
    protected void onStop() {
        super.onStop();
        unregisterReceiver(receiver);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(linearLayoutManager);

        adapter = new TimerAdapter(this, timers, this);

        recyclerView.setAdapter(adapter);

        Button addTimer = findViewById(R.id.control_button);
        Button startTimer = findViewById(R.id.start_button);
        Button stopTimer = findViewById(R.id.stop_button);
        Button removeTimers = findViewById(R.id.exit_button);

        addTimer.setOnClickListener(view -> {
            Timer newTimer = new Timer(0, "timer_" + timers.size(), "");
            timers.add(newTimer);
            adapter.notifyItemRangeChanged(0, timers.size(), newTimer);
        });

        startTimer.setOnClickListener(view -> {
            timers.forEach(timer -> {
                timer.setStatus(Timer.TimerStatus.RUNNING);
                onStartTimer(timer.getId(), timer.getTimeLeft());
            });

            adapter.notifyDataSetChanged();
        });

        stopTimer.setOnClickListener(view -> {
            timers.forEach(timer -> {
                onStopTimer(timer.getId());
                timer.setTimeLeft(timer.getTotalTime());
                timer.setStatus(Timer.TimerStatus.STOPPED);
            });

            adapter.notifyDataSetChanged();
        });

        removeTimers.setOnClickListener(view -> {
            timers.forEach(timer -> {
                onStopTimer(timer.getId());
                timer.setStatus(Timer.TimerStatus.STOPPED);
            });

            timers.clear();

            adapter.notifyDataSetChanged();
        });
    }

    @Override
    public void onStartTimer(String id, long delayMs) {
        Intent intent = new Intent(this, TimerService.class);
        intent.setAction(TimerService.ACTION_START_TIMER);
        intent.putExtra(TimerService.EXTRA_ID, id);
        intent.putExtra(TimerService.EXTRA_DURATION, delayMs);
        startService(intent);
    }

    @Override
    public void onStopTimer(String id) {
        Intent intent = new Intent(this, TimerService.class);
        intent.setAction(TimerService.ACTION_STOP_TIMER);
        intent.putExtra(TimerService.EXTRA_ID, id);
        startService(intent);
    }
}