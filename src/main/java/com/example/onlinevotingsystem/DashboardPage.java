package com.example.onlinevotingsystem;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DashboardPage {

    public static void show() {

        Election election = ElectionDAO.getCurrentElection();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd MMM yyyy hh:mm a");

        VBox header =
                Header.create("Voter Dashboard");


        Label welcome =
                new Label("Welcome, " + LoggedInUser.fullName);

        welcome.getStyleClass().add("heading");

        Label electionTitle =
                new Label("CURRENT ELECTION");

        electionTitle.getStyleClass().add("heading");

        VBox electionCard = new VBox(10);
        Label countdownTitle = new Label();

        countdownTitle.setStyle(
                "-fx-font-size:16px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-text-fill:#1B5E20;"
        );

        Label countdown = new Label();

        countdown.setStyle(
                "-fx-font-size:20px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-text-fill:#E53935;"
        );

        Timeline timeline = new Timeline(

                new KeyFrame(javafx.util.Duration.seconds(1), e -> {

                    LocalDateTime now = LocalDateTime.now();

                    if(now.isBefore(election.getStartDateTime())){

                        Duration d =
                                Duration.between(now,
                                        election.getStartDateTime());

                        countdownTitle.setText("Election Starts In");

                        countdown.setText(

                                d.toDays() + " Days  " +

                                        (d.toHours()%24) + " Hours  " +

                                        (d.toMinutes()%60) + " Min  " +

                                        (d.getSeconds()%60) + " Sec"

                        );

                    }

                    else if(now.isBefore(election.getEndDateTime())){

                        Duration d =
                                Duration.between(now,
                                        election.getEndDateTime());

                        countdownTitle.setText("Election Ends In");

                        countdown.setText(

                                d.toDays() + " Days  " +

                                        (d.toHours()%24) + " Hours  " +

                                        (d.toMinutes()%60) + " Min  " +

                                        (d.getSeconds()%60) + " Sec"

                        );

                    }

                    else{

                        countdownTitle.setText("Election Status");

                        countdown.setText("Election Closed");

                    }

                })

        );

        timeline.setCycleCount(Timeline.INDEFINITE);

        timeline.play();

        electionCard.getStyleClass().add("card");

        Label electionName =
                new Label("Election : " + election.getElectionName());

        Label electionStatus =
                new Label("Status : " + election.getStatus());


        electionCard.getChildren().addAll(
                electionTitle,
                new Separator(),
                electionName,
                electionStatus,
                new Separator(),
                countdownTitle,
                countdown
        );

        Button voteBtn =
                new Button("🗳 Cast Vote");

        voteBtn.setPrefSize(280,50);
        voteBtn.getStyleClass().addAll("button","vote-btn");

        Button candidateBtn =
                new Button("👥 View Candidates");

        candidateBtn.setPrefSize(280,50);
        candidateBtn.getStyleClass().addAll("button","view-btn");

        Button profileBtn =
                new Button("👤 My Profile");

        profileBtn.setPrefSize(280,50);
        profileBtn.getStyleClass().addAll("button","profile-btn");

        Button logoutBtn =
                new Button("🚪 Logout");

        logoutBtn.setPrefSize(280,50);
        logoutBtn.getStyleClass().addAll("button","logout-btn");

        voteBtn.setOnAction(e ->
                VotingPage.show());

        candidateBtn.setOnAction(e ->
                ViewCandidatesPage.show());

        profileBtn.setOnAction(e ->
                MyProfilePage.show());

        logoutBtn.setOnAction(e -> {

            LoggedInUser.voterId = null;
            LoggedInUser.fullName = null;

            LoginPage.show();

        });

        GridPane menu = new GridPane();

        menu.setHgap(20);
        menu.setVgap(20);
        menu.setAlignment(Pos.CENTER);

        menu.add(voteBtn,0,0);
        menu.add(candidateBtn,1,0);
        menu.add(profileBtn,0,1);
        menu.add(logoutBtn,1,1);

        VBox root = new VBox(25);

        root.setPadding(new Insets(30));

        root.setAlignment(Pos.TOP_CENTER);

        root.getChildren().addAll(
                header,
                welcome,
                electionCard,
                menu
        );

        ScrollPane scroll = new ScrollPane(root);
        scroll.setStyle(
                "-fx-background:#E8F5E9;" +
                        "-fx-background-color:#E8F5E9;"
        );

        scroll.setFitToWidth(true);

        scroll.setPannable(true);

        Scene scene = new Scene(scroll,900,700);

        ThemeManager.apply(scene);

        Main.primaryStage.setTitle("Dashboard");

        Main.primaryStage.setScene(scene);
    }

}