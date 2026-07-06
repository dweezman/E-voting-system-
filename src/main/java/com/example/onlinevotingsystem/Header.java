package com.example.onlinevotingsystem;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class Header {

    public static VBox create(String pageTitle){

        Label systemTitle =
                new Label("🗳 ELECTRONIC VOTING SYSTEM");

        systemTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD,30));

        systemTitle.setStyle(
                "-fx-font-size:34px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-text-fill:white;"
        );

        Label page =
                new Label(pageTitle);

        page.setFont(Font.font("Segoe UI",18));

        page.setStyle(
                "-fx-font-size:18px;" +
                        "-fx-text-fill:white;"
        );

        VBox header = new VBox(8);

        header.setAlignment(Pos.CENTER);
        header.setMaxWidth(Double.MAX_VALUE);

        header.setPadding(new Insets(20));

        header.setPrefWidth(Double.MAX_VALUE);

        header.getChildren().addAll(
                systemTitle,
                page
        );

        header.setStyle(
                "-fx-background-color:#1B5E20;" +
                        "-fx-padding:25;" +
                        "-fx-background-radius:0 0 25 25;"
        );

        return header;

    }

}