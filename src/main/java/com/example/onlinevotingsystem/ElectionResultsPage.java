package com.example.onlinevotingsystem;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import javafx.scene.control.Separator;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

public class ElectionResultsPage {

    public static void show() {

        VBox root = new VBox(20);

        root.setPadding(new Insets(20));

        root.setAlignment(Pos.TOP_CENTER);

        VBox header =
                Header.create("Election Results");


        int registered =
                ElectionResultDAO.getTotalRegisteredVoters();

        int totalVotes =
                ElectionResultDAO.getTotalVotesCast();

        double turnout = 0;

        if (registered > 0) {

            turnout =
                    (totalVotes * 100.0) / registered;

            VBox registeredCard = new VBox(10);

            registeredCard.setAlignment(Pos.CENTER);

            registeredCard.setPadding(new Insets(20));

            registeredCard.setPrefWidth(220);

            registeredCard.setStyle(
                    "-fx-background-color:white;" +
                            "-fx-background-radius:15;" +
                            "-fx-border-radius:15;" +
                            "-fx-effect:dropshadow(gaussian,rgba(0,0,0,.20),12,0,0,3);"
            );

            Label regTitle = new Label("Registered Voters");

            regTitle.setStyle(
                    "-fx-font-size:18px;" +
                            "-fx-font-weight:bold;" +
                            "-fx-text-fill:#2E7D32;"
            );

            Label regValue = new Label(String.valueOf(registered));

            regValue.setStyle(
                    "-fx-font-size:34px;" +
                            "-fx-font-weight:bold;"
            );

            registeredCard.getChildren().addAll(regTitle, regValue);



            VBox votesCard = new VBox(10);

            votesCard.setAlignment(Pos.CENTER);

            votesCard.setPadding(new Insets(20));

            votesCard.setPrefWidth(220);

            votesCard.setStyle(
                    "-fx-background-color:white;" +
                            "-fx-background-radius:15;" +
                            "-fx-border-radius:15;" +
                            "-fx-effect:dropshadow(gaussian,rgba(0,0,0,.20),12,0,0,3);"
            );

            Label votesTitle = new Label("Votes Cast");

            votesTitle.setStyle(
                    "-fx-font-size:18px;" +
                            "-fx-font-weight:bold;" +
                            "-fx-text-fill:#2E7D32;"
            );

            Label votesValue = new Label(String.valueOf(totalVotes));

            votesValue.setStyle(
                    "-fx-font-size:34px;" +
                            "-fx-font-weight:bold;"
            );

            votesCard.getChildren().addAll(votesTitle, votesValue);



            VBox turnoutCard = new VBox(10);

            turnoutCard.setAlignment(Pos.CENTER);

            turnoutCard.setPadding(new Insets(20));

            turnoutCard.setPrefWidth(220);

            turnoutCard.setStyle(
                    "-fx-background-color:white;" +
                            "-fx-background-radius:15;" +
                            "-fx-border-radius:15;" +
                            "-fx-effect:dropshadow(gaussian,rgba(0,0,0,.20),12,0,0,3);"
            );

            Label turnoutTitle = new Label("Voter Turnout");

            turnoutTitle.setStyle(
                    "-fx-font-size:18px;" +
                            "-fx-font-weight:bold;" +
                            "-fx-text-fill:#2E7D32;"
            );

            Label turnoutValue = new Label(
                    String.format("%.1f%%", turnout)
            );

            turnoutValue.setStyle(
                    "-fx-font-size:34px;" +
                            "-fx-font-weight:bold;"
            );

            turnoutCard.getChildren().addAll(turnoutTitle, turnoutValue);



            HBox statistics = new HBox(20);

            statistics.setAlignment(Pos.CENTER);

            HBox.setHgrow(registeredCard, Priority.ALWAYS);
            HBox.setHgrow(votesCard, Priority.ALWAYS);
            HBox.setHgrow(turnoutCard, Priority.ALWAYS);

            statistics.getChildren().addAll(
                    registeredCard,
                    votesCard,
                    turnoutCard
            );

            root.getChildren().addAll(
                    header,
                    statistics,
                    new Separator()
            );

            ArrayList<ElectionResult> results =
                    ElectionResultDAO.getResults();

            Map<String, ArrayList<ElectionResult>> grouped =
                    new LinkedHashMap<>();

            for (ElectionResult result : results) {

                grouped.putIfAbsent(
                        result.getPosition(),
                        new ArrayList<>()
                );

                grouped.get(result.getPosition()).add(result);

            }

            for (String position : grouped.keySet()) {

                Label positionLabel =
                        new Label(position.toUpperCase());

                positionLabel.setStyle(
                        "-fx-font-size:22px;" +
                                "-fx-font-weight:bold;" +
                                "-fx-text-fill:#2c3e50;"
                );

                root.getChildren().add(positionLabel);

                ArrayList<ElectionResult> candidates =
                        grouped.get(position);

                int highestVotes = -1;

                ArrayList<String> winners = new ArrayList<>();

                for (ElectionResult candidate : candidates) {

                    VBox card = new VBox(5);

                    card.setPadding(new Insets(10));

                    card.setStyle(
                            "-fx-background-color:white;" +
                                    "-fx-border-color:#cccccc;" +
                                    "-fx-border-radius:15;" +
                                    "-fx-background-radius:15;"
                    );

                    Label name =
                            new Label("Candidate : " + candidate.getCandidateName());

                    name.setStyle(
                            "-fx-font-size:18px;" +
                                    "-fx-font-weight:bold;"
                    );

                    Label party =
                            new Label("Party : " + candidate.getParty());

                    Label votes =
                            new Label("Votes : " + candidate.getVotes());

                    card.getChildren().addAll(
                            name,
                            party,
                            votes
                    );

                    root.getChildren().add(card);

                    if(candidate.getVotes() > highestVotes){

                        highestVotes = candidate.getVotes();

                        winners.clear();

                        winners.add(candidate.getCandidateName());

                    }
                    else if(candidate.getVotes() == highestVotes){

                        winners.add(candidate.getCandidateName());

                    }

                }

                Label winnerLabel;

                if(winners.size() == 1){

                    winnerLabel = new Label(
                            "🏆 Winner : "
                                    + winners.get(0)
                                    + " (" + highestVotes + " Votes)"
                    );

                }else{

                    winnerLabel = new Label(
                            "🤝 TIE : "
                                    + String.join(" & ", winners)
                                    + " (" + highestVotes + " Votes Each)"
                    );

                }

                if(winners.size() == 1){

                    winnerLabel.setStyle(
                            "-fx-font-size:18px;" +
                                    "-fx-font-weight:bold;" +
                                    "-fx-text-fill:green;"
                    );

                }else{

                    winnerLabel.setStyle(
                            "-fx-font-size:18px;" +
                                    "-fx-font-weight:bold;" +
                                    "-fx-text-fill:#F57C00;"
                    );

                }
                root.getChildren().addAll(
                        winnerLabel,
                        new Separator()
                );

            }

            Button refreshBtn =
                    new Button("Refresh");
            refreshBtn.getStyleClass().addAll(
                    "button",
                    "vote-btn"
            );

            refreshBtn.setPrefWidth(220);

            refreshBtn.setPrefWidth(180);

            refreshBtn.setOnAction(e -> {

                ElectionResultsPage.show();

            });

            Button backBtn =
                    new Button("⬅ Back to Dashboard");

            backBtn.getStyleClass().addAll(
                    "button",
                    "back-btn"
            );

            backBtn.setPrefWidth(220);

            backBtn.setPrefWidth(180);

            backBtn.setOnAction(e -> {

                AdminDashboard.show();

            });

            VBox buttons =
                    new VBox(
                            10,
                            refreshBtn,
                            backBtn
                    );

            buttons.setAlignment(Pos.CENTER);

            root.getChildren().add(buttons);
            ScrollPane scroll = new ScrollPane(root);

            scroll.setFitToWidth(true);
            scroll.setPannable(true);


            Scene scene = new Scene(scroll,900,800);

            ThemeManager.apply(scene);
            Main.primaryStage.setTitle("Election Results");

            Main.primaryStage.setScene(scene);



        }

    }
}