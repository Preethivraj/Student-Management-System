package com.preethivraj.sms;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class StudentManager {

    private final ObservableList<Student> students =
            FXCollections.observableArrayList();

    public ObservableList<Student> getStudents() {
        return students;
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void deleteStudent(Student student) {
        students.remove(student);
    }
}