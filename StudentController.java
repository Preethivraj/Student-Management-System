package com.preethivraj.sms;

import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;

public class StudentController {

    private final BorderPane root = new BorderPane();

    private final StudentManager manager =
            new StudentManager();

    private final TableView<Student> table =
            new TableView<>();

    private final TextField idField =
            new TextField();

    private final TextField nameField =
            new TextField();

    private final TextField ageField =
            new TextField();

    private final TextField emailField =
            new TextField();

    private final TextField phoneField =
            new TextField();

    private final TextField cgpaField =
            new TextField();

    private final TextField searchField =
            new TextField();

    private final ComboBox<String> genderBox =
            new ComboBox<>();

    private final ComboBox<String> deptBox =
            new ComboBox<>();

    private final Label totalStudents =
            new Label("0");

    public StudentController() {

        createForm();
        createTable();
        createTopBar();
        createDashboard();
    }

    public Parent getRoot() {
        return root;
    }

    private void createTopBar() {

        searchField.setPromptText("Search Student");

        FilteredList<Student> filtered =
                new FilteredList<>(
                        manager.getStudents(),
                        p -> true
                );

        searchField.textProperty().addListener(
                (obs, oldVal, newVal) -> {

                    filtered.setPredicate(student -> {

                        if(newVal == null ||
                                newVal.isEmpty())
                            return true;

                        return student.getName()
                                .toLowerCase()
                                .contains(
                                        newVal.toLowerCase());
                    });
                });

        table.setItems(filtered);

        root.setTop(searchField);
    }

    private void createDashboard() {

        HBox cards = new HBox(20);

        VBox card =
                new VBox(
                        new Label("Total Students"),
                        totalStudents
                );

        card.setPadding(
                new Insets(20));

        cards.getChildren().add(card);

        root.setBottom(cards);
    }

    private void createForm() {

        VBox form = new VBox(10);

        genderBox.getItems().addAll(
                "Male",
                "Female"
        );

        deptBox.getItems().addAll(
                "CSE",
                "IT",
                "ECE",
                "EEE",
                "MECH"
        );

        Button addBtn =
                new Button("Add");

        Button updateBtn =
                new Button("Update");

        Button deleteBtn =
                new Button("Delete");

        addBtn.setOnAction(e -> addStudent());

        updateBtn.setOnAction(e -> updateStudent());

        deleteBtn.setOnAction(e -> deleteStudent());

        form.setPadding(new Insets(20));

        form.getChildren().addAll(
                new Label("ID"),
                idField,

                new Label("Name"),
                nameField,

                new Label("Age"),
                ageField,

                new Label("Gender"),
                genderBox,

                new Label("Department"),
                deptBox,

                new Label("Email"),
                emailField,

                new Label("Phone"),
                phoneField,

                new Label("CGPA"),
                cgpaField,

                addBtn,
                updateBtn,
                deleteBtn
        );

        root.setLeft(form);
    }

    private void createTable() {

        TableColumn<Student,Integer> id =
                new TableColumn<>("ID");

        id.setCellValueFactory(
                new PropertyValueFactory<>("id"));

        TableColumn<Student,String> name =
                new TableColumn<>("Name");

        name.setCellValueFactory(
                new PropertyValueFactory<>("name"));

        TableColumn<Student,String> dept =
                new TableColumn<>("Department");

        dept.setCellValueFactory(
                new PropertyValueFactory<>(
                        "department"));

        TableColumn<Student,Double> cgpa =
                new TableColumn<>("CGPA");

        cgpa.setCellValueFactory(
                new PropertyValueFactory<>("cgpa"));

        table.getColumns().addAll(
                id,
                name,
                dept,
                cgpa
        );

        root.setCenter(table);
    }

    private void addStudent() {

        Student student =
                new Student(
                        Integer.parseInt(idField.getText()),
                        nameField.getText(),
                        Integer.parseInt(ageField.getText()),
                        genderBox.getValue(),
                        deptBox.getValue(),
                        emailField.getText(),
                        phoneField.getText(),
                        Double.parseDouble(cgpaField.getText())
                );

        manager.addStudent(student);

        totalStudents.setText(
                String.valueOf(
                        manager.getStudents().size()
                ));
    }

    private void updateStudent() {

        Student selected =
                table.getSelectionModel()
                        .getSelectedItem();

        if(selected == null)
            return;

        selected.setName(
                nameField.getText());

        selected.setEmail(
                emailField.getText());

        table.refresh();
    }

    private void deleteStudent() {

        Student selected =
                table.getSelectionModel()
                        .getSelectedItem();

        if(selected != null) {

            manager.deleteStudent(selected);

            totalStudents.setText(
                    String.valueOf(
                            manager.getStudents().size()
                    ));
        }
    }
}