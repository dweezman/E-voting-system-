package com.example.onlinevotingsystem;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;

import java.io.File;
import java.util.ArrayList;

public class ViewCandidatesPage {

    public static void show() {

        VBox root = new VBox(25);

        root.setPadding(new Insets(20));

        root.setAlignment(Pos.TOP_CENTER);

        VBox header =
                Header.create("View Candidates");



        root.getChildren().add(header);

        addPositionSection(root, "President");
        addPositionSection(root, "Vice President");
        addPositionSection(root, "Governor");
        addPositionSection(root, "Senator");
        addPositionSection(root, "House of Representatives");

        Button backBtn =
                new Button("Back To Dashboard");
        backBtn.getStyleClass().addAll(
                "button",
                "back-btn"
        );

        backBtn.setPrefWidth(220);

        backBtn.setOnAction(e ->
                DashboardPage.show());

        root.getChildren().add(backBtn);

        ScrollPane scroll = new ScrollPane(root);
        scroll.setStyle(
                "-fx-background:#E8F5E9;" +
                        "-fx-background-color:#E8F5E9;"
        );

        scroll.setFitToWidth(true);

        scroll.setFitToHeight(true);

        scroll.setPannable(true);

        Scene scene = new Scene(scroll,900,750);

        ThemeManager.apply(scene);

        Main.primaryStage.setScene(scene);

        Main.primaryStage.setTitle("View Candidates");

        Main.primaryStage.setScene(scene);

    }

    private static void addPositionSection(VBox root, String position){

        ArrayList<Candidate> candidates =
                CandidateDAO.getCandidatesByPosition(position);

        if(candidates.isEmpty()){

            return;

        }

        Label heading =
                new Label(position.toUpperCase());

        heading.getStyleClass().add("heading");

        FlowPane pane =
                new FlowPane();

        pane.setHgap(20);

        pane.setVgap(20);

        pane.setAlignment(Pos.CENTER);

        for(Candidate candidate : candidates){

            VBox card =
                    createCandidateCard(candidate);

            pane.getChildren().add(card);

        }

        root.getChildren().addAll(
                heading,
                pane
        );

    }

    private static VBox createCandidateCard(Candidate candidate){

        ImageView photo =
                new ImageView();

        try{

            File file =
                    new File(candidate.getPhotoPath());

            photo.setImage(
                    new Image(file.toURI().toString())
            );

        }

        catch(Exception ignored){

        }

        photo.setFitWidth(160);

        photo.setFitHeight(160);

        photo.setPreserveRatio(true);

        Label name =
                new Label(candidate.getCandidateName());

        name.setStyle(
                "-fx-font-size:18px;" +
                        "-fx-font-weight:bold;"
        );

        Label party =
                new Label("Party : " +
                        candidate.getParty());

        Label manifesto =
                new Label(candidate.getManifesto());

        manifesto.setWrapText(true);

        manifesto.setMaxWidth(220);

        VBox card =
                new VBox(10);

        card.setAlignment(Pos.TOP_CENTER);

        card.setPadding(new Insets(15));

        card.setPrefWidth(250);

        card.getStyleClass().add("card");

        card.getChildren().addAll(
                photo,
                name,
                party,
                manifesto
        );

        return card;

    }

}