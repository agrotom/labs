package net.at.lab04.adapter;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import net.at.lab04.OnStudentClick;
import net.at.lab04.R;
import net.at.lab04.model.Student;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ListStudentsAdapter extends RecyclerView.Adapter<ListStudentsAdapter.ViewHolder> {

    private final List<Student> students;

    private final LayoutInflater inflater;

    private final OnStudentClick listener;

    public ListStudentsAdapter(@NotNull List<Student> students, @NotNull OnStudentClick listener, @NotNull Context ctx) {
        this.students = students;
        this.inflater = LayoutInflater.from(ctx);
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(inflater.inflate(R.layout.student_item, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.button.setText(students.get(position).getName());
        holder.button.setOnClickListener(view -> {
            listener.onClick(students.get(position));
        });
    }

    @Override
    public int getItemCount() {
        return students.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        public Button button;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            button = itemView.findViewById(R.id.student_item);
        }
    }

}
