package com.example.onlinevotingsystem;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class LoginHeader {

    public static VBox create(String pageTitle){

        Label systemTitle =
                new Label("🗳 ELECTRONIC VOTING SYSTEM");

        systemTitle.setFont(
                Font.font("Segoe UI", FontWeight.BOLD,30)
        );

        systemTitle.setStyle(
                "-fx-text-fill:white;"
        );

        Label page =
                new Label(pageTitle);

        page.setFont(
                Font.font("Segoe UI",20)
        );

        page.setStyle(
                "-fx-text-fill:white;"
        );

        VBox header = new VBox(10);

        header.setAlignment(Pos.CENTER);

        header.setPadding(new Insets(25));

        header.setMaxWidth(Double.MAX_VALUE);

        header.setStyle(
                "-fx-background-color:#B71C1C;" +
                        "-fx-background-radius:0 0 25 25;"
        );

        header.getChildren().addAll(
                systemTitle,
                page
        );

        return header;

    }

}