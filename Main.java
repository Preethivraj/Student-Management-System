package com.preethivraj.sms;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        StudentController controller =
                new StudentController();

        Scene scene =
                new Scene(
                        controller.getRoot(),
                        1300,
                        700
                );

        stage.setTitle(
                "Student Management System"
        );

        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}