package com.example.onlinevotingsystem;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.io.File;

public class MyProfilePage {

    public static void show() {

        VBox header =
                Header.create("My Profile");

        // Profile Picture
        ImageView photo = new ImageView();

        try {

            File file = new File(LoggedInUser.photoPath);

            photo.setImage(new Image(file.toURI().toString()));

        } catch (Exception ignored) {

        }

        photo.setFitWidth(200);
        photo.setFitHeight(200);
        photo.setPreserveRatio(true);

        photo.setStyle(
                "-fx-effect:dropshadow(gaussian,rgba(0,0,0,.25),10,0,0,3);" +
                        "-fx-background-radius:15;"
        );

        Label name =
                new Label("Full Name : " + LoggedInUser.fullName);

        Label voterId =
                new Label("Voter ID : " + LoggedInUser.voterId);

        Label gender =
                new Label("Gender : " + LoggedInUser.gender);

        Label dob =
                new Label("Date of Birth : " + LoggedInUser.dateOfBirth);

        Label phone =
                new Label("Phone Number : " + LoggedInUser.phoneNumber);

        Label email =
                new Label("Email : " + LoggedInUser.email);

        Label status;

        if (LoggedInUser.hasVoted) {

            status = new Label("Voting Status : ✅ VOTED");
            status.setTextFill(Color.GREEN);

        } else {

            status = new Label("Voting Status : ❌ NOT VOTED");
            status.setTextFill(Color.RED);

        }

        name.setFont(Font.font(16));
        voterId.setFont(Font.font(16));
        gender.setFont(Font.font(16));
        dob.setFont(Font.font(16));
        phone.setFont(Font.font(16));
        email.setFont(Font.font(16));
        status.setFont(Font.font(16));

        VBox infoCard = new VBox(
                12,
                name,
                voterId,
                gender,
                dob,
                phone,
                email,
                status
        );

        infoCard.setPadding(new Insets(20));
        infoCard.setMaxWidth(700);

        infoCard.setStyle(
                "-fx-background-color:white;" +
                        "-fx-background-radius:15;" +
                        "-fx-border-radius:15;" +
                        "-fx-padding:25;" +
                        "-fx-effect:dropshadow(gaussian,rgba(0,0,0,.20),12,0,0,3);"
        );

        Button backBtn = new Button("⬅ Back to Dashboard");
        backBtn.getStyleClass().addAll(
                "button",
                "back-btn"
        );

        backBtn.setPrefWidth(220);
        backBtn.setMaxWidth(220);
        backBtn.setPrefHeight(40);


        backBtn.setOnAction(e -> DashboardPage.show());

        VBox root = new VBox(
                20,
                header,
                photo,
                infoCard,
                backBtn
        );

        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(30));

        root.setStyle("-fx-background-color:#E8F5E9;");


        ScrollPane scroll = new ScrollPane(root);

        scroll.setFitToWidth(true);

        scroll.setFitToHeight(true);

        scroll.setPannable(true);

        Scene scene = new Scene(scroll,900,750);

        ThemeManager.apply(scene);


        Main.primaryStage.setTitle("My Profile");
        Main.primaryStage.setScene(scene);
    }
}