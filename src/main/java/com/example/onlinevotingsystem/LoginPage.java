package com.example.onlinevotingsystem;


import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginPage {

    public static void show() {

        VBox header =
                LoginHeader.create("Voter Login");

        TextField voterIdField = new TextField();
        voterIdField.setPromptText("Enter Voter ID");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter Password");

        TextField visiblePasswordField = new TextField();
        visiblePasswordField.setVisible(false);
        visiblePasswordField.setManaged(false);

        visiblePasswordField.textProperty()
                .bindBidirectional(passwordField.textProperty());

        CheckBox showPassword =
                new CheckBox("Show Password");

        showPassword.setOnAction(e -> {

            boolean show = showPassword.isSelected();

            visiblePasswordField.setVisible(show);
            visiblePasswordField.setManaged(show);

            passwordField.setVisible(!show);
            passwordField.setManaged(!show);
        });

        StackPane passwordPane =
                new StackPane(
                        passwordField,
                        visiblePasswordField
                );

        Button loginBtn = new Button("Login");

        Button registerBtn = new Button("Register");

        Button adminBtn = new Button("Admin Login");
        Button forgotBtn = new Button("Forgot Password?");

        forgotBtn.setStyle(
                "-fx-background-color:transparent;" +
                        "-fx-text-fill:#1565C0;" +
                        "-fx-font-size:14px;" +
                        "-fx-underline:true;"
        );

        loginBtn.setPrefWidth(200);
        registerBtn.setPrefWidth(200);
        adminBtn.setPrefWidth(200);

        loginBtn.setMaxWidth(Double.MAX_VALUE);
        registerBtn.setMaxWidth(Double.MAX_VALUE);
        adminBtn.setMaxWidth(Double.MAX_VALUE);

        voterIdField.setMaxWidth(Double.MAX_VALUE);
        passwordPane.setMaxWidth(Double.MAX_VALUE);

        adminBtn.setOnAction(e -> {

            AdminLoginPage.show();

        });

        forgotBtn.setOnAction(e -> {

            ForgotPasswordPage.show();

        });

        loginBtn.setOnAction(e -> {

            String voterId =
                    voterIdField.getText().trim();

            String password =
                    passwordField.getText();

            if (voterId.isEmpty() ||
                    password.isEmpty()) {

                showAlert(
                        Alert.AlertType.ERROR,
                        "Please fill all fields."
                );

                return;
            }

            try {

                Connection conn =
                        DBConnection.getConnection();

                String sql =
                        "SELECT * FROM voters WHERE voter_id = ?";

                PreparedStatement ps =
                        conn.prepareStatement(sql);

                ps.setString(1, voterId);


                ResultSet rs =
                        ps.executeQuery();

                if(rs.next()){

                    String storedHash = rs.getString("password");

                    if(PasswordUtil.verifyPassword(password, storedHash)){

                        LoggedInUser.voterId = rs.getString("voter_id");
                        LoggedInUser.fullName = rs.getString("full_name");
                        LoggedInUser.gender = rs.getString("gender");
                        LoggedInUser.dateOfBirth = rs.getString("date_of_birth");
                        LoggedInUser.phoneNumber = rs.getString("phone_number");
                        LoggedInUser.email = rs.getString("email");
                        LoggedInUser.photoPath = rs.getString("photo_path");
                        LoggedInUser.hasVoted = rs.getBoolean("has_voted");

                        showAlert(
                                Alert.AlertType.INFORMATION,
                                "Login Successful!"
                        );

                        DashboardPage.show();

                    } else {

                        showAlert(
                                Alert.AlertType.ERROR,
                                "Invalid Password."
                        );

                    }

                }else{

                    showAlert(
                            Alert.AlertType.ERROR,
                            "Voter ID not found."
                    );

                }

                rs.close();
                ps.close();
                conn.close();

            } catch (Exception ex) {

                ex.printStackTrace();

                showAlert(
                        Alert.AlertType.ERROR,
                        "Database Error!"
                );
            }
        });

        registerBtn.setOnAction(e -> {

            RegistrationPage.show();

        });


        VBox card = new VBox(15);

        card.setAlignment(Pos.CENTER);

        card.setPadding(new Insets(30));

        card.setMaxWidth(600);

        card.setStyle(
                "-fx-background-color:white;" +
                        "-fx-background-radius:15;" +
                        "-fx-effect:dropshadow(gaussian,rgba(0,0,0,.25),15,0,0,4);"
        );

        card.getChildren().addAll(

                voterIdField,
                passwordPane,
                showPassword,
                forgotBtn,
                loginBtn,
                registerBtn,
                adminBtn

        );

        VBox root = new VBox(
                25,
                header,
                card,
                forgotBtn
        );

        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color:#E8F5E9;");

        Scene scene =
                new Scene(root,900,700);

        ThemeManager.apply(scene);

        Main.primaryStage.setTitle("Voter Login");
        Main.primaryStage.setScene(scene);
    }



    private static void showAlert(
            Alert.AlertType type,
            String message) {

        Alert alert = new Alert(type);

        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }

}