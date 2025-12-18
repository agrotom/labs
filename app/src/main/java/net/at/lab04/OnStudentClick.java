package net.at.lab04;

import net.at.lab04.model.Student;

import org.jetbrains.annotations.NotNull;

public interface OnStudentClick {

    void onClick(@NotNull Student student);

}
