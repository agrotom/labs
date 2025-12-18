package net.at.lab04.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import net.at.lab04.R;
import net.at.lab04.model.Student;

public class StudentFragment extends Fragment {
    private Student student;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (getArguments() == null) {
            throw new RuntimeException("Fragment arguments is null!");
        }

        String name = getArguments().getString("name");
        int skips = getArguments().getInt("skips");
        int labs = getArguments().getInt("labs");

        if (name == null) {
            throw new RuntimeException("Fragment arguments must have \"name\" arg!");
        }

        student = new Student(name, skips, labs);

        return inflater.inflate(R.layout.student_fragment, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TextView title = view.findViewById(R.id.titleView);
        TextView name = view.findViewById(R.id.nameView);
        TextView skips = view.findViewById(R.id.skipsView);
        TextView labs = view.findViewById(R.id.labsView);

        String sureName = student.getName().split(" ")[0];

        title.setText(String.join(" ", "Студент", sureName));
        name.setText(student.getName());
        skips.setText(String.valueOf(student.getSkipped()));
        labs.setText(String.valueOf(student.getLabs()));
    }
}
