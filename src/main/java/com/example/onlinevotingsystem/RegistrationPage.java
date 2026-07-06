package com.example.onlinevotingsystem;


import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;
import java.time.Period;

public class RegistrationPage  {

    String imagePath = "";

    public static void show() {
        try {
            new RegistrationPage().start(Main.primaryStage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void start(Stage stage) {

        VBox header =
                Header.create("Voter Registration");

        TextField voterIdField = new TextField();
        voterIdField.setPromptText("Voter ID");

        TextField fullNameField = new TextField();
        fullNameField.setPromptText("Full Name");

        ComboBox<String> genderBox = new ComboBox<>();
        genderBox.getItems().addAll("Male", "Female");
        genderBox.setPromptText("Select Gender");

        DatePicker dobPicker = new DatePicker();

        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone Number");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        PasswordField confirmPasswordField = new PasswordField();
        confirmPasswordField.setPromptText("Confirm Password");

        ImageView imageView = new ImageView();
        imageView.setFitWidth(150);
        imageView.setFitHeight(150);
        imageView.setPreserveRatio(true);

        Button uploadBtn = new Button("Upload Photo");

        uploadBtn.setOnAction(e -> {
            FileChooser chooser = new FileChooser();

            chooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter(
                            "Image Files",
                            "*.jpg",
                            "*.jpeg",
                            "*.png"
                    )
            );

            File file = chooser.showOpenDialog(stage);

            if (file != null) {
                imagePath = file.getAbsolutePath();
                imageView.setImage(
                        new Image(file.toURI().toString())
                );
            }
        });

        Button registerBtn = new Button("Register");
        registerBtn.setPrefSize(220,45);

        registerBtn.getStyleClass().addAll(
                "button",
                "vote-btn"
        );
        Button backBtn = new Button("← Back to Login");

        backBtn.setPrefWidth(200);
        backBtn.setPrefHeight(45);

        backBtn.getStyleClass().addAll(
                "button",
                "back-btn"
        );

        backBtn.setOnAction(e -> {

            LoginPage.show();

        });

        registerBtn.setOnAction(e -> {

            String voterId = voterIdField.getText().trim();
            String fullName = fullNameField.getText().trim();
            String gender = genderBox.getValue();
            LocalDate dob = dobPicker.getValue();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();
            String password = passwordField.getText();
            String confirmPassword = confirmPasswordField.getText();

            if (voterId.isEmpty() ||
                    fullName.isEmpty() ||
                    gender == null ||
                    dob == null ||
                    phone.isEmpty() ||
                    email.isEmpty() ||
                    password.isEmpty() ||
                    confirmPassword.isEmpty()) {

                showAlert(Alert.AlertType.ERROR,
                        "Please fill all fields.");
                return;
            }

            int age = Period.between(dob, LocalDate.now()).getYears();

            if (age < 18) {
                showAlert(Alert.AlertType.ERROR,
                        "You must be at least 18 years old.");
                return;
            }

            if (!phone.matches("\\d{11}")) {
                showAlert(Alert.AlertType.ERROR,
                        "Phone number must contain 11 digits.");
                return;
            }

            if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                showAlert(Alert.AlertType.ERROR,
                        "Invalid email address.");
                return;
            }

            if (!password.equals(confirmPassword)) {
                showAlert(Alert.AlertType.ERROR,
                        "Passwords do not match.");
                return;
            }

            if (imagePath.isEmpty()) {
                showAlert(Alert.AlertType.ERROR,
                        "Please upload a photo.");
                return;
            }

            try {

                Connection conn = DBConnection.getConnection();

                String sql =
                        "INSERT INTO voters " +
                                "(voter_id, full_name, gender, date_of_birth, " +
                                "phone_number, email, password, photo_path) " +
                                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

                PreparedStatement ps = conn.prepareStatement(sql);

                ps.setString(1, voterId);
                ps.setString(2, fullName);
                ps.setString(3, gender);
                ps.setDate(4, java.sql.Date.valueOf(dob));
                ps.setString(5, phone);
                ps.setString(6, email);
                String hashedPassword = PasswordUtil.hashPassword(password);

                ps.setString(7, hashedPassword);
                ps.setString(8, imagePath);

                int rowsAffected = ps.executeUpdate();

                if (rowsAffected > 0) {

                    showAlert(Alert.AlertType.INFORMATION,
                            "Registration Successful!");
                    LoginPage.show();

                    voterIdField.clear();
                    fullNameField.clear();
                    genderBox.getSelectionModel().clearSelection();
                    dobPicker.setValue(null);
                    phoneField.clear();
                    emailField.clear();
                    passwordField.clear();
                    confirmPasswordField.clear();
                    imageView.setImage(null);
                    imagePath = "";
                }

                ps.close();
                conn.close();

            } catch (Exception ex) {

                ex.printStackTrace();

                showAlert(Alert.AlertType.ERROR,
                        "Database Error: " + ex.getMessage());
            }


        });

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(15);
        form.setAlignment(Pos.CENTER);

        form.add(new Label("Voter ID:"), 0, 0);
        form.add(voterIdField, 1, 0);

        form.add(new Label("Full Name:"), 0, 1);
        form.add(fullNameField, 1, 1);

        form.add(new Label("Gender:"), 0, 2);
        form.add(genderBox, 1, 2);

        form.add(new Label("Date of Birth:"), 0, 3);
        form.add(dobPicker, 1, 3);

        form.add(new Label("Phone Number:"), 0, 4);
        form.add(phoneField, 1, 4);

        form.add(new Label("Email:"), 0, 5);
        form.add(emailField, 1, 5);

        form.add(new Label("Password:"), 0, 6);
        form.add(passwordField, 1, 6);

        form.add(new Label("Confirm Password:"), 0, 7);
        form.add(confirmPasswordField, 1, 7);

        VBox photoBox = new VBox(10,
                imageView,
                uploadBtn);

        photoBox.setAlignment(Pos.CENTER);

        VBox root = new VBox(
                20,
                header,
                form,
                photoBox,
                registerBtn,
                backBtn
        );

        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);
        ScrollPane scroll = new ScrollPane(root);

        scroll.setFitToWidth(true);

        scroll.setFitToHeight(true);

        scroll.setPannable(true);

        Scene scene = new Scene(scroll,700,650);

        ThemeManager.apply(scene);

        Main.primaryStage.setScene(scene);

        stage.setTitle("Electronic Voting System");
        stage.setScene(scene);
        stage.show();
    }

    private void showAlert(Alert.AlertType type,
                           String message) {

        Alert alert = new Alert(type);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}