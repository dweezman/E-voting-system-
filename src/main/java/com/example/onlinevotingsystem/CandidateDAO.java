//This class connects to MySQL and loads every candidate into an ArrayList.

package com.example.onlinevotingsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class CandidateDAO {

    public static ArrayList<Candidate> getAllCandidates() {

        ArrayList<Candidate> candidates = new ArrayList<>();

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM candidates";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                candidates.add(new Candidate(
                        rs.getInt("candidate_id"),
                        rs.getString("candidate_name"),
                        rs.getString("party"),
                        rs.getString("position"),
                        rs.getString("manifesto"),
                        rs.getString("photo_path")
                ));
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return candidates;
    }

    public static ArrayList<Candidate> getCandidatesByPosition(String position) {



        ArrayList<Candidate> candidates = new ArrayList<>();

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM candidates WHERE position=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, position);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                candidates.add(new Candidate(
                        rs.getInt("candidate_id"),
                        rs.getString("candidate_name"),
                        rs.getString("party"),
                        rs.getString("position"),
                        rs.getString("manifesto"),
                        rs.getString("photo_path")
                ));
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return candidates;
    }
}

