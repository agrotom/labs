package net.at.lab03.adapter;

import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import net.at.lab03.R;
import net.at.lab03.callback.OnTimerActionListener;
import net.at.lab03.models.Timer;
import net.at.lab03.services.TimerService;

import java.util.List;
import java.util.Locale;

public class TimerAdapter extends RecyclerView.Adapter<TimerAdapter.ViewHolder> {

    private final OnTimerActionListener listener;

    private final LayoutInflater inflater;
    private final List<Timer> timers;

    public TimerAdapter(Context context, List<Timer> timers, OnTimerActionListener listener) {
        this.timers = timers;
        this.inflater = LayoutInflater.from(context);
        this.listener = listener;
    }

    @NonNull
    @Override
    public TimerAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = inflater.inflate(R.layout.list_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(TimerAdapter.ViewHolder holder, int position) {
        Timer timer = timers.get(position);
        holder.editName.setText(timer.getName());

        long seconds = timer.getTimeLeft();
        String formattedTimer = String.format(
                Locale.getDefault(),
                "%02d:%02d:%02d",
                seconds / 3600, (seconds % 3600) / 60, seconds % 60
        );

        holder.editTimeLeft.setText(formattedTimer);

        holder.editName.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                timer.setName(s.toString());
            }
        });

        holder.editTimeLeft.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    long totalTime = Integer.parseInt(holder.editTimeLeft.getText().toString());
                    timer.setTotalTime(totalTime);
                } catch (NumberFormatException ignored) {}
            }
        });

        holder.startButton.setOnClickListener(view -> {
            timer.setStatus(Timer.TimerStatus.RUNNING);
            listener.onStartTimer(timer.getId(), timer.getTimeLeft());
        });

        holder.pauseButton.setOnClickListener(view -> {
            timer.setStatus(Timer.TimerStatus.PAUSED);
            listener.onStopTimer(timer.getId());
        });

        holder.stopButton.setOnClickListener(view -> {
            timer.setStatus(Timer.TimerStatus.STOPPED);
            timer.setTimeLeft(timer.getTotalTime());
            listener.onStopTimer(timer.getId());
            notifyItemChanged(holder.getBindingAdapterPosition());
        });

        holder.deleteButton.setOnClickListener(view -> {
            timers.remove(timer);
            listener.onStopTimer(timer.getId());
            notifyItemRemoved(holder.getBindingAdapterPosition());
        });

    }

    @Override
    public int getItemCount() {
        return timers.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        final EditText editName;
        final EditText editTimeLeft;
        final Button startButton;
        final Button pauseButton;
        final Button stopButton;
        final Button deleteButton;

        public ViewHolder(View view){
            super(view);
            editName = view.findViewById(R.id.editName);
            editTimeLeft = view.findViewById(R.id.editTimeLeft);
            startButton = view.findViewById(R.id.start_button_timer);
            pauseButton = view.findViewById(R.id.pause_button_timer);
            stopButton = view.findViewById(R.id.stop_button_timer);
            deleteButton = view.findViewById(R.id.delete_button_timer);
        }
    }
}
