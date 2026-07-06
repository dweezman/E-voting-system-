package com.example.onlinevotingsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class VoterDAO {

    public static ArrayList<Voter> getAllVoters() {

        ArrayList<Voter> voters = new ArrayList<>();

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM voters";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                voters.add(new Voter(

                        rs.getString("voter_id"),
                        rs.getString("full_name"),
                        rs.getString("gender"),
                        rs.getString("date_of_birth"),
                        rs.getString("phone_number"),
                        rs.getString("email"),
                        rs.getString("photo_path"),
                        rs.getBoolean("has_voted"),
                        rs.getString("registration_date")

                ));

            }

            rs.close();
            ps.close();
            conn.close();

        }

        catch (Exception e) {

            e.printStackTrace();

        }

        return voters;

    }

}