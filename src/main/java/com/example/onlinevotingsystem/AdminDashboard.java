package com.example.onlinevotingsystem;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class AdminDashboard {

    public static void show(){

        VBox header =
                Header.create("Administrator Dashboard");

        Button candidateBtn =
                new Button("Manage Candidates");

        Button votersBtn =
                new Button("Manage Voters");

        Button resultsBtn =
                new Button("Election Results");

        Button closeElectionBtn =
                new Button("Close Election");

        closeElectionBtn.setPrefWidth(400);

        Button logoutBtn =
                new Button("Logout");

        candidateBtn.setPrefWidth(400);
        votersBtn.setPrefWidth(400);
        resultsBtn.setPrefWidth(400);
        logoutBtn.setPrefWidth(400);

        candidateBtn.setOnAction(e->{

            new CandidatePage().show();

        });

        closeElectionBtn.setOnAction(e -> {

            Alert confirm =
                    new Alert(Alert.AlertType.CONFIRMATION);

            confirm.setHeaderText("Close Election");

            confirm.setContentText(
                    "Are you sure you want to close the election?\nThis cannot be undone."
            );

            if(confirm.showAndWait().get() == ButtonType.OK){

                ElectionDAO.closeElection();

                new Alert(
                        Alert.AlertType.INFORMATION,
                        "Election Closed Successfully."
                ).showAndWait();

                AdminDashboard.show();

            }

        });

        votersBtn.setOnAction(e -> {

            ManageVotersPage.show();

        });

        resultsBtn.setOnAction(e -> {

            ElectionResultsPage.show();

        });

        logoutBtn.setOnAction(e->{

            LoginPage.show();

        });

        VBox root =
                new VBox(
                        30,
                        header,
                        candidateBtn,
                        votersBtn,
                        resultsBtn,
                        closeElectionBtn,
                        logoutBtn
                );
        root.setFillWidth(true);

        root.setPadding(new Insets(30));

        root.setAlignment(Pos.TOP_CENTER);

        ScrollPane scroll = new ScrollPane(root);
        scroll.setFitToWidth(true);

        scroll.setStyle(
                "-fx-background:#E8F5E9;" +
                        "-fx-background-color:#E8F5E9;"
        );

        scroll.setFitToWidth(true);

        scroll.setFitToHeight(true);

        scroll.setPannable(true);

        Scene scene =
                new Scene(root,900,700);

        ThemeManager.apply(scene);


        Main.primaryStage.setTitle("Admin Dashboard");

        Main.primaryStage.setScene(scene);

    }

}