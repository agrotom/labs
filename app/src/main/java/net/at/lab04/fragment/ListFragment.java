package net.at.lab04.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import net.at.lab04.OnStudentClick;
import net.at.lab04.R;
import net.at.lab04.adapter.ListStudentsAdapter;
import net.at.lab04.model.Student;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ListFragment extends Fragment {

    private final List<Student> students = new ArrayList<>(Arrays.asList(new Student[]{
            new Student("Шарафиев Альберт Флюрович", 0, 4),
            new Student("Виноградов Владимир Андреевич", 4, 0)
    }));

    private RecyclerView recyclerView;

    private OnStudentClick listener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);

        if (context instanceof OnStudentClick) {
            listener = (OnStudentClick) context;
        } else {
            throw new RuntimeException("Must implement OnDataSendListener");
        }
    }

    private void sendDataToActivity(@NotNull Student student) {
        if (listener != null) {
            listener.onClick(student);
        }
    }

    @Override
    public void onDetach() {
        super.onDetach();
        listener = null;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_students, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(
                new LinearLayoutManager(requireContext())
        );

        ListStudentsAdapter adapter = new ListStudentsAdapter(students, this::sendDataToActivity, requireContext());

        recyclerView.setAdapter(adapter);
    }
}
