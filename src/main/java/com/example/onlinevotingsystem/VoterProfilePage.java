package com.example.onlinevotingsystem;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class VoterProfilePage {

    public static void show(String voterId) {

        try {

            Connection conn = DBConnection.getConnection();

            String sql =
                    "SELECT * FROM voters WHERE voter_id=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, voterId);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()){

                ImageView photo = new ImageView();

                try{

                    File file =
                            new File(rs.getString("photo_path"));

                    photo.setImage(
                            new Image(file.toURI().toString())
                    );

                }
                catch(Exception ignored){}

                photo.setFitWidth(180);
                photo.setFitHeight(180);
                photo.setPreserveRatio(true);

                Label title =
                        new Label("VOTER PROFILE");

                title.setStyle(
                        "-fx-font-size:28px;" +
                                "-fx-font-weight:bold;"
                );

                Label name =
                        new Label("Name : "
                                + rs.getString("full_name"));

                Label id =
                        new Label("Voter ID : "
                                + rs.getString("voter_id"));

                Label gender =
                        new Label("Gender : "
                                + rs.getString("gender"));

                Label dob =
                        new Label("Date of Birth : "
                                + rs.getString("date_of_birth"));

                Label phone =
                        new Label("Phone : "
                                + rs.getString("phone_number"));

                Label email =
                        new Label("Email : "
                                + rs.getString("email"));

                Label status =
                        new Label(
                                rs.getBoolean("has_voted")
                                        ? "Voting Status : VOTED"
                                        : "Voting Status : NOT VOTED"
                        );

                Label regDate =
                        new Label("Registered : "
                                + rs.getString("registration_date"));

                Button back =
                        new Button("Back");

                back.setOnAction(e->{

                    ManageVotersPage.show();

                });

                VBox root =
                        new VBox(
                                15,
                                title,
                                photo,
                                name,
                                id,
                                gender,
                                dob,
                                phone,
                                email,
                                status,
                                regDate,
                                back
                        );

                root.setAlignment(Pos.CENTER);

                root.setPadding(new Insets(20));

                Scene scene =
                        new Scene(root,700,550);

                ThemeManager.apply(scene);

                Main.primaryStage.setTitle("Voter Profile");

                Main.primaryStage.setScene(scene);

            }

            rs.close();
            ps.close();
            conn.close();

        }

        catch(Exception e){

            e.printStackTrace();

        }

    }

}