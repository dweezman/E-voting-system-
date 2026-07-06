
// Voting Logic
//
//When the voter clicks Submit Vote:
//
//Save the vote into the votes table.
//Update the voter's status from Not Voted to Voted.
//Prevent the voter from voting again.

package com.example.onlinevotingsystem;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class VotingPage {

    public static void show() {

        Election election = ElectionDAO.getCurrentElection();

        if (election == null) {

            new Alert(
                    Alert.AlertType.ERROR,
                    "No election has been created."
            ).showAndWait();

            DashboardPage.show();

            return;

        }

        if (election.getStatus().equalsIgnoreCase("CLOSED")) {

            new Alert(
                    Alert.AlertType.INFORMATION,
                    "The election has been closed.\nVoting is no longer available."
            ).showAndWait();

            DashboardPage.show();

            return;

        }

        try {

            Connection conn = DBConnection.getConnection();

            String checkSql =
                    "SELECT has_voted FROM voters WHERE voter_id=?";

            PreparedStatement checkPs =
                    conn.prepareStatement(checkSql);

            checkPs.setString(1, LoggedInUser.voterId);

            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {

                if (rs.getBoolean("has_voted")) {

                    Alert alert =
                            new Alert(Alert.AlertType.INFORMATION);

                    alert.setHeaderText(null);

                    alert.setContentText(
                            "You have already voted.\nThank you for participating."
                    );

                    alert.showAndWait();

                    DashboardPage.show();

                    rs.close();
                    checkPs.close();
                    conn.close();

                    return;
                }
            }

            rs.close();
            checkPs.close();
            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        VBox root = new VBox(20);
        root.setFillWidth(true);

        root.setPadding(new Insets(20));

        root.setAlignment(Pos.TOP_CENTER);

        ToggleGroup presidentGroup = new ToggleGroup();
        ToggleGroup governorGroup = new ToggleGroup();

        VBox header =
                Header.create("Cast Your Vote");



        root.getChildren().add(header);
        header.setMaxWidth(Double.MAX_VALUE);

        String[] positions = {

                "President",
                "Governor",

        };

        for(String position : positions){

            Label positionTitle = new Label(position.toUpperCase());

            positionTitle.setStyle(
                    "-fx-font-size:28px;" +
                            "-fx-font-weight:bold;" +
                            "-fx-text-fill:#0d47a1;"
            );

            Separator separator = new Separator();

            root.getChildren().addAll(positionTitle, separator);

            ArrayList<Candidate> candidates =
                    CandidateDAO.getCandidatesByPosition(position);

            if(candidates.isEmpty()){

                Label none =
                        new Label("No Candidates Available");

                root.getChildren().add(none);

                continue;

            }

            for(Candidate candidate : candidates){

                VBox card = new VBox(10);

                card.setAlignment(Pos.CENTER);

                card.setPadding(new Insets(15));

                card.getStyleClass().add("card");

                ImageView photo = new ImageView();

                try{

                    File file =
                            new File(candidate.getPhotoPath());

                    photo.setImage(
                            new Image(file.toURI().toString())
                    );

                }catch(Exception ex){

                }

                photo.setFitHeight(150);
                photo.setFitWidth(150);
                photo.setPreserveRatio(true);

                Label name =
                        new Label(candidate.getCandidateName());

                name.setStyle(
                        "-fx-font-size:20px;" +
                                "-fx-font-weight:bold;"
                );

                Label party =
                        new Label("Party : "
                                + candidate.getParty());

                Label positionLabel =
                        new Label("Position : " + candidate.getPosition());

                Label manifesto =
                        new Label(candidate.getManifesto());

                RadioButton select =
                        new RadioButton("Select");

                select.setUserData(candidate);

                if(candidate.getPosition().equalsIgnoreCase("President")){

                    select.setToggleGroup(presidentGroup);

                }

                else if(candidate.getPosition().equalsIgnoreCase("Governor")){

                    select.setToggleGroup(governorGroup);

                }

                manifesto.setWrapText(true);


                card.getChildren().addAll(
                        photo,
                        name,
                        party,
                        positionLabel,
                        manifesto,
                        select
                );

                root.getChildren().add(card);

            }

        }

        Button submitVotes =
                new Button("SUBMIT ALL VOTES");

        submitVotes.setPrefWidth(250);
        submitVotes.setPrefHeight(45);

        submitVotes.setOnAction(e -> {

            if(presidentGroup.getSelectedToggle()==null){

                new Alert(Alert.AlertType.ERROR,
                        "Select a President.")
                        .showAndWait();

                return;

            }

            if(governorGroup.getSelectedToggle()==null){

                new Alert(Alert.AlertType.ERROR,
                        "Select a Governor.")
                        .showAndWait();

                return;

            }

            Candidate president =

                    (Candidate) presidentGroup
                            .getSelectedToggle()
                            .getUserData();

            Candidate governor =

                    (Candidate) governorGroup
                            .getSelectedToggle()
                            .getUserData();

            try{

                Connection conn =
                        DBConnection.getConnection();

                conn.setAutoCommit(false);

                PreparedStatement ps =
                        conn.prepareStatement(

                                "INSERT INTO votes(voter_id,candidate_id,election_id) VALUES(?,?,?)"

                        );

                ps.setString(1,LoggedInUser.voterId);
                ps.setInt(2,president.getCandidateId());
                ps.setInt(3,1);

                ps.executeUpdate();

                ps.setString(1,LoggedInUser.voterId);
                ps.setInt(2,governor.getCandidateId());
                ps.setInt(3,1);

                ps.executeUpdate();

                PreparedStatement update =
                        conn.prepareStatement(

                                "UPDATE voters SET has_voted=1 WHERE voter_id=?"

                        );

                update.setString(1,LoggedInUser.voterId);

                update.executeUpdate();

                conn.commit();

                ps.close();
                update.close();
                conn.close();

                new Alert(
                        Alert.AlertType.INFORMATION,
                        "Your votes have been submitted successfully."
                ).showAndWait();

                DashboardPage.show();

            }

            catch(Exception ex){

                ex.printStackTrace();

            }

        });

        Button back =
                new Button("Back");


        back.setOnAction(e ->
                DashboardPage.show());

        root.getChildren().addAll(
                submitVotes,
                back
        );

        ScrollPane scroll = new ScrollPane(root);

        scroll.setFitToWidth(true);
        scroll.setStyle(
                "-fx-background:#E8F5E9;" +
                        "-fx-background-color:#E8F5E9;"
        );

        scroll.setFitToHeight(true);

        scroll.setPannable(true);

        Scene scene = new Scene(scroll,900,750);

        ThemeManager.apply(scene);

        Main.primaryStage.setScene(scene);

        Main.primaryStage.setTitle(
                "Voting Page"
        );

        Main.primaryStage.setScene(scene);

    }

}











































