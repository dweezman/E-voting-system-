package com.example.onlinevotingsystem;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ForgotPasswordPage {

    public static void show() {

        VBox header =
                LoginHeader.create("Reset Password");

        TextField voterIdField = new TextField();
        voterIdField.setPromptText("Enter Voter ID");

        TextField emailField = new TextField();
        emailField.setPromptText("Enter Registered Email");

        PasswordField newPassword = new PasswordField();
        newPassword.setPromptText("New Password");

        PasswordField confirmPassword = new PasswordField();
        confirmPassword.setPromptText("Confirm New Password");

        Button resetBtn = new Button("Reset Password");
        resetBtn.setPrefWidth(220);

        Button backBtn = new Button("Back To Login");
        backBtn.setPrefWidth(220);

        VBox card = new VBox(15);

        card.setAlignment(Pos.CENTER);

        card.setPadding(new Insets(30));

        card.setMaxWidth(420);

        card.setStyle(
                "-fx-background-color:white;" +
                        "-fx-background-radius:15;" +
                        "-fx-effect:dropshadow(gaussian,rgba(0,0,0,.25),15,0,0,4);"
        );

        card.getChildren().addAll(
                voterIdField,
                emailField,
                newPassword,
                confirmPassword,
                resetBtn,
                backBtn
        );

        resetBtn.setOnAction(e -> {

            String voterId = voterIdField.getText().trim();
            String email = emailField.getText().trim();
            String password = newPassword.getText();
            String confirm = confirmPassword.getText();

            if(voterId.isEmpty() ||
                    email.isEmpty() ||
                    password.isEmpty() ||
                    confirm.isEmpty()){

                alert(Alert.AlertType.ERROR,
                        "Please fill all fields.");

                return;
            }

            if(!password.equals(confirm)){

                alert(Alert.AlertType.ERROR,
                        "Passwords do not match.");

                return;
            }

            try{

                Connection conn =
                        DBConnection.getConnection();

                String checkSql =
                        "SELECT * FROM voters WHERE voter_id=? AND email=?";

                PreparedStatement check =
                        conn.prepareStatement(checkSql);

                check.setString(1,voterId);
                check.setString(2,email);

                ResultSet rs =
                        check.executeQuery();

                if(rs.next()){

                    PreparedStatement update =
                            conn.prepareStatement(

                                    "UPDATE voters SET password=? WHERE voter_id=?"

                            );

                    update.setString(
                            1,
                            PasswordUtil.hashPassword(password)
                    );
                    update.setString(2,voterId);

                    update.executeUpdate();

                    update.close();

                    alert(Alert.AlertType.INFORMATION,
                            "Password Updated Successfully!");

                    LoginPage.show();

                }

                else{

                    alert(Alert.AlertType.ERROR,
                            "Voter ID or Email is incorrect.");

                }

                rs.close();
                check.close();
                conn.close();

            }

            catch(Exception ex){

                ex.printStackTrace();

                alert(Alert.AlertType.ERROR,
                        "Database Error.");

            }

        });

        backBtn.setOnAction(e ->
                LoginPage.show());

        VBox root = new VBox(25);

        root.setAlignment(Pos.TOP_CENTER);

        root.setPadding(new Insets(20));

        root.getChildren().addAll(
                header,
                card
        );

        Scene scene = new Scene(root,700,550);

        ThemeManager.apply(scene);

        Main.primaryStage.setTitle("Forgot Password");

        Main.primaryStage.setScene(scene);

    }

    private static void alert(Alert.AlertType type,String msg){

        Alert alert = new Alert(type);

        alert.setHeaderText(null);

        alert.setContentText(msg);

        alert.showAndWait();

    }

}