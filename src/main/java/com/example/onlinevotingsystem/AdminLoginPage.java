package com.example.onlinevotingsystem;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminLoginPage {

    public static void show() {

        VBox header =
                LoginHeader.create("Administrator Login");



        TextField usernameField =
                new TextField();

        usernameField.setPromptText("Username");

        PasswordField passwordField =
                new PasswordField();

        passwordField.setPromptText("Password");

        Button loginBtn =
                new Button("Administrator Login");

        Button backBtn =
                new Button("Back");

        loginBtn.setPrefWidth(260);
        backBtn.setPrefWidth(260);

        loginBtn.setPrefHeight(45);
        backBtn.setPrefHeight(45);

        loginBtn.getStyleClass().addAll(
                "button",
                "logout-btn"
        );

        backBtn.getStyleClass().addAll(
                "button",
                "back-btn"
        );

        loginBtn.setOnAction(e -> {

            try{

                Connection conn =
                        DBConnection.getConnection();

                String sql =
                        "SELECT * FROM admin WHERE username=? AND password=?";

                PreparedStatement ps =
                        conn.prepareStatement(sql);

                ps.setString(1,
                        usernameField.getText());

                ps.setString(2,
                        passwordField.getText());

                ResultSet rs =
                        ps.executeQuery();

                if(rs.next()){

                    AdminDashboard.show();

                }else{

                    Alert alert =
                            new Alert(Alert.AlertType.ERROR);

                    alert.setHeaderText(null);

                    alert.setContentText("Invalid Login");

                    alert.showAndWait();

                }

                rs.close();
                ps.close();
                conn.close();

            }catch(Exception ex){

                ex.printStackTrace();

            }

        });

        backBtn.setOnAction(e -> {

            LoginPage.show();

        });

        VBox card = new VBox(18);

        card.setAlignment(Pos.CENTER);

        card.setPadding(new Insets(35));

        card.setMaxWidth(600);

        card.setStyle(
                "-fx-background-color:white;" +
                        "-fx-background-radius:20;" +
                        "-fx-effect:dropshadow(gaussian,rgba(0,0,0,.25),18,0,0,5);"
        );

        Label loginLabel =
                new Label("Administrator Access");

        loginLabel.setStyle(
                "-fx-font-size:24px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-text-fill:#B71C1C;"
        );

        usernameField.setMaxWidth(Double.MAX_VALUE);
        passwordField.setMaxWidth(Double.MAX_VALUE);

        card.getChildren().addAll(
                loginLabel,
                usernameField,
                passwordField,
                loginBtn,
                backBtn
        );

        VBox root = new VBox(30);

        root.setAlignment(Pos.TOP_CENTER);

        root.setPadding(new Insets(20));

        root.setStyle("-fx-background-color:#E8F5E9;");

        root.getChildren().addAll(
                header,
                card
        );

        Scene scene =
                new Scene(root,900,700);

        ThemeManager.apply(scene);


        Main.primaryStage.setTitle("Admin Login");

        Main.primaryStage.setScene(scene);

    }

}