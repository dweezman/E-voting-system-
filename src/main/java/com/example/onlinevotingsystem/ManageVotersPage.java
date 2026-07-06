package com.example.onlinevotingsystem;

import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.sql.Connection;
import java.sql.PreparedStatement;

import java.io.File;

public class ManageVotersPage {

    private static TableView<Voter> table =
            new TableView<>();

    private static Label totalLabel =
            new Label("0");

    private static Label votedLabel =
            new Label("0");

    private static Label pendingLabel =
            new Label("0");

    public static void show() {

        VBox header =
                Header.create("Manage Voters");


        VBox totalBox =
                createStatBox(
                        "Total Voters",
                        totalLabel,
                        "#3498db"
                );

        VBox votedBox =
                createStatBox(
                        "Votes Cast",
                        votedLabel,
                        "#27ae60"
                );

        VBox pendingBox =
                createStatBox(
                        "Pending",
                        pendingLabel,
                        "#e74c3c"
                );

        HBox stats =
                new HBox(
                        20,
                        totalBox,
                        votedBox,
                        pendingBox
                );

        stats.setAlignment(Pos.CENTER);

        TextField searchField =
                new TextField();

        searchField.setPromptText(
                "Search Voter ID or Name"
        );

        Button searchBtn =
                new Button("Search");

        searchBtn.getStyleClass().addAll(
                "button",
                "view-btn"
        );

        searchBtn.setPrefWidth(150);

        HBox searchBox =
                new HBox(
                        10,
                        searchField,
                        searchBtn
                );

        searchBtn.setOnAction(e -> {

            table.getItems().clear();

            String keyword =
                    searchField.getText().toLowerCase();

            for (Voter voter : VoterDAO.getAllVoters()) {

                if (voter.getVoterId().toLowerCase().contains(keyword)
                        ||
                        voter.getFullName().toLowerCase().contains(keyword)) {

                    table.getItems().add(voter);

                }

            }

        });

        searchBox.setAlignment(Pos.CENTER);
        searchBox.setPadding(new Insets(10));

        createColumns();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        table.setPrefHeight(500);
        loadVoters();
        loadStatistics();



        Button backBtn =
                new Button("⬅ Back to Dashboard");

        backBtn.getStyleClass().addAll(
                "button",
                "back-btn"
        );

        backBtn.setPrefWidth(220);

        backBtn.setOnAction(e ->
                AdminDashboard.show());

        VBox top =
                new VBox(
                        20,
                        header,
                        stats,
                        searchBox
                );

        top.setAlignment(Pos.CENTER);

        top.setPadding(
                new Insets(20)
        );

        BorderPane root =
                new BorderPane();

        root.setTop(top);

        root.setCenter(table);

        BorderPane.setMargin(
                table,
                new Insets(20)
        );

        HBox bottom =
                new HBox(backBtn);

        bottom.setAlignment(Pos.CENTER);

        bottom.setPadding(
                new Insets(20)
        );

        root.setBottom(bottom);

        ScrollPane scroll = new ScrollPane(root);

        scroll.setFitToWidth(true);
        scroll.setPannable(true);


        Scene scene = new Scene(scroll,1000,800);

        ThemeManager.apply(scene);
        Main.primaryStage.setTitle("Manage Voters");

        Main.primaryStage.setScene(scene);

    }

    private static VBox createStatBox(
            String title,
            Label value,
            String color){

        Label heading =
                new Label(title);

        heading.setStyle(
                "-fx-text-fill:white;" +
                        "-fx-font-size:16;" +
                        "-fx-font-weight:bold;"
        );

        value.setStyle(
                "-fx-text-fill:white;" +
                        "-fx-font-size:26;" +
                        "-fx-font-weight:bold;"
        );

        VBox box =
                new VBox(
                        10,
                        heading,
                        value
                );

        box.setAlignment(Pos.CENTER);

        box.setPrefSize(200,90);

        box.setStyle(
                "-fx-background-color:"
                        + color +
                        ";" +
                        "-fx-background-radius:10;"
        );

        return box;

    }

    private static void createColumns(){

        table.getColumns().clear();

        TableColumn<Voter, Button> viewCol =
                new TableColumn<>("View");

        viewCol.setCellValueFactory(data -> {

            Button btn = new Button("View");

            btn.setOnAction(e -> {

                VoterProfilePage.show(
                        data.getValue().getVoterId()
                );

            });

            return new SimpleObjectProperty<>(btn);

        });

        TableColumn<Voter, Button> deleteCol =
                new TableColumn<>("Delete");

        deleteCol.setCellValueFactory(data -> {

            Button btn = new Button("Delete");

            btn.setStyle(
                    "-fx-background-color:#e74c3c;" +
                            "-fx-text-fill:white;"
            );

            btn.setOnAction(e -> {

                Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);

                confirm.setHeaderText("Delete Voter");

                confirm.setContentText(
                        "Are you sure you want to delete "
                                + data.getValue().getFullName()
                                + "?"
                );

                if (confirm.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {

                    try {

                        Connection conn =
                                DBConnection.getConnection();

                        String sql =
                                "DELETE FROM voters WHERE voter_id=?";

                        PreparedStatement ps =
                                conn.prepareStatement(sql);

                        ps.setString(
                                1,
                                data.getValue().getVoterId()
                        );

                        ps.executeUpdate();

                        ps.close();
                        conn.close();

                        loadVoters();
                        loadStatistics();

                    }

                    catch (Exception ex) {

                        ex.printStackTrace();

                    }

                }

            });

            return new SimpleObjectProperty<>(btn);

        });

        TableColumn<Voter, ImageView> photoCol =
                new TableColumn<>("Photo");

        photoCol.setCellValueFactory(data -> {

            ImageView image = new ImageView();

            try {

                File file = new File(data.getValue().getPhotoPath());

                image.setImage(
                        new Image(file.toURI().toString())
                );

            } catch (Exception e) {

                image.setImage(null);

            }

            image.setFitWidth(50);
            image.setFitHeight(50);
            image.setPreserveRatio(true);

            return new SimpleObjectProperty<>(image);

        });





        TableColumn<Voter,String> idCol =
                new TableColumn<>("Voter ID");

        idCol.setCellValueFactory(data->
                new SimpleStringProperty(
                        data.getValue().getVoterId()
                ));

        TableColumn<Voter,String> nameCol =
                new TableColumn<>("Full Name");

        nameCol.setCellValueFactory(data->
                new SimpleStringProperty(
                        data.getValue().getFullName()
                ));

        TableColumn<Voter,String> genderCol =
                new TableColumn<>("Gender");

        genderCol.setCellValueFactory(data->
                new SimpleStringProperty(
                        data.getValue().getGender()
                ));

        TableColumn<Voter,String> phoneCol =
                new TableColumn<>("Phone");

        phoneCol.setCellValueFactory(data->
                new SimpleStringProperty(
                        data.getValue().getPhoneNumber()
                ));

        TableColumn<Voter,String> emailCol =
                new TableColumn<>("Email");

        emailCol.setCellValueFactory(data->
                new SimpleStringProperty(
                        data.getValue().getEmail()
                ));

        TableColumn<Voter,String> statusCol =
                new TableColumn<>("Status");

        statusCol.setCellValueFactory(data->

                new SimpleStringProperty(

                        data.getValue().isHasVoted()
                                ? "VOTED"
                                : "NOT VOTED"

                )

        );

        table.getColumns().addAll(

                photoCol,

                idCol,

                nameCol,

                genderCol,

                phoneCol,

                emailCol,

                statusCol,

                viewCol,

                deleteCol

        );

    }
    private static void loadVoters() {

        table.getItems().clear();

        for (Voter voter : VoterDAO.getAllVoters()) {

            table.getItems().add(voter);

        }

    }

    private static void loadStatistics() {

        int total = VoterDAO.getAllVoters().size();

        int voted = 0;

        for (Voter voter : VoterDAO.getAllVoters()) {

            if (voter.isHasVoted()) {

                voted++;

            }

        }

        totalLabel.setText(String.valueOf(total));

        votedLabel.setText(String.valueOf(voted));

        pendingLabel.setText(String.valueOf(total - voted));

    }

}