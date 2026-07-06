package com.example.onlinevotingsystem;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class CandidatePage {

    private String imagePath = "";

    public void show() {
        start(Main.primaryStage);
    }

    public void start(Stage stage) {

        VBox header =
                Header.create("Manage Candidates");


        TextField nameField = new TextField();
        nameField.setPromptText("Candidate Name");

        TextField partyField = new TextField();
        partyField.setPromptText("Political Party");

        ComboBox<String> positionBox = new ComboBox<>();

        positionBox.getItems().addAll(
                "President",
                "Vice President",
                "Governor",
                "Senator",
                "House of Representatives"
        );

        positionBox.setPromptText("Select Position");

        TextArea manifestoArea = new TextArea();
        manifestoArea.setPromptText("Manifesto");
        manifestoArea.setPrefHeight(120);

        ImageView imageView = new ImageView();

        imageView.setFitWidth(150);
        imageView.setFitHeight(150);
        imageView.setPreserveRatio(true);

        Button uploadBtn = new Button("Upload Photo");

        uploadBtn.setOnAction(e -> {

            FileChooser chooser = new FileChooser();

            chooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter(
                            "Images",
                            "*.jpg",
                            "*.jpeg",
                            "*.png"
                    )
            );

            File file = chooser.showOpenDialog(stage);

            if(file != null){

                imagePath = file.getAbsolutePath();

                imageView.setImage(
                        new Image(file.toURI().toString())
                );
            }

        });

        Button saveBtn = new Button("Register Candidate");

        Button backBtn = new Button("Back To Dashboard");
        saveBtn.getStyleClass().addAll(
                "button",
                "vote-btn"
        );

        backBtn.getStyleClass().addAll(
                "button",
                "back-btn"
        );

        saveBtn.setPrefWidth(250);
        backBtn.setPrefWidth(250);

        saveBtn.setOnAction(e -> {

            String name = nameField.getText().trim();
            String party = partyField.getText().trim();
            String position = positionBox.getValue();
            String manifesto = manifestoArea.getText().trim();

            if(name.isEmpty() ||
                    party.isEmpty() ||
                    position == null ||
                    manifesto.isEmpty()){

                showAlert(
                        Alert.AlertType.ERROR,
                        "Please complete all fields."
                );

                return;
            }

            if(imagePath.isEmpty()){

                showAlert(
                        Alert.AlertType.ERROR,
                        "Please upload candidate photo."
                );

                return;
            }

            try{

                Connection conn =
                        DBConnection.getConnection();

                String sql =
                        "INSERT INTO candidates(candidate_name,party,position,manifesto,photo_path) VALUES(?,?,?,?,?)";

                PreparedStatement ps =
                        conn.prepareStatement(sql);

                ps.setString(1,name);
                ps.setString(2,party);
                ps.setString(3,position);
                ps.setString(4,manifesto);
                ps.setString(5,imagePath);

                int rows = ps.executeUpdate();

                if(rows>0){

                    showAlert(
                            Alert.AlertType.INFORMATION,
                            "Candidate Registered Successfully."
                    );

                    nameField.clear();
                    partyField.clear();
                    positionBox.getSelectionModel().clearSelection();
                    manifestoArea.clear();
                    imageView.setImage(null);
                    imagePath="";
                }

                ps.close();
                conn.close();

            }
            catch(Exception ex){

                ex.printStackTrace();

                showAlert(
                        Alert.AlertType.ERROR,
                        "Database Error."
                );

            }

        });

        backBtn.setOnAction(e -> {

            AdminDashboard.show();

        });

        GridPane form = new GridPane();

        form.setAlignment(Pos.CENTER);
        form.setPadding(new Insets(15));

        form.setHgap(15);
        form.setVgap(15);

        form.add(new Label("Candidate Name"),0,0);
        form.add(nameField,1,0);

        form.add(new Label("Political Party"),0,1);
        form.add(partyField,1,1);

        form.add(new Label("Position"),0,2);
        form.add(positionBox,1,2);

        form.add(new Label("Manifesto"),0,3);
        form.add(manifestoArea,1,3);

        VBox formCard = new VBox(form);

        formCard.getStyleClass().add("card");

        formCard.setPadding(new Insets(20));

        VBox photoBox = new VBox(10,imageView,uploadBtn);

        photoBox.setAlignment(Pos.CENTER);

        VBox buttons = new VBox(10,saveBtn,backBtn);

        buttons.setAlignment(Pos.CENTER);

        VBox root = new VBox(
                20,
                header,
                formCard,
                photoBox,
                buttons
        );
        root.setFillWidth(true);

        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        ScrollPane scroll = new ScrollPane(root);
        scroll.setFitToWidth(true);

        scroll.setStyle(
                "-fx-background:#E8F5E9;" +
                        "-fx-background-color:#E8F5E9;"
        );

        scroll.setFitToWidth(true);

        scroll.setFitToHeight(true);

        scroll.setPannable(true);

        Scene scene = new Scene(scroll,900,750);

        ThemeManager.apply(scene);

        Main.primaryStage.setTitle("Candidate Management");
        Main.primaryStage.setScene(scene);

        stage.setScene(scene);

        stage.show();

    }

    private void showAlert(Alert.AlertType type,String message){

        Alert alert = new Alert(type);

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();

    }

}