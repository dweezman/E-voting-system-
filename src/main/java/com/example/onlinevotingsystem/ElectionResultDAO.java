package com.example.onlinevotingsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ElectionResultDAO {

    public static ArrayList<ElectionResult> getResults() {

        ArrayList<ElectionResult> results =
                new ArrayList<>();

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "SELECT c.position," +
                            " c.candidate_name," +
                            " c.party," +
                            " COUNT(v.vote_id) AS total_votes " +
                            "FROM candidates c " +
                            "LEFT JOIN votes v " +
                            "ON c.candidate_id = v.candidate_id " +
                            "GROUP BY c.candidate_id,c.position,c.candidate_name,c.party " +
                            "ORDER BY c.position,total_votes DESC";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                results.add(

                        new ElectionResult(

                                rs.getString("position"),
                                rs.getString("candidate_name"),
                                rs.getString("party"),
                                rs.getInt("total_votes")

                        )

                );

            }

            rs.close();
            ps.close();
            conn.close();

        }

        catch (Exception e) {

            e.printStackTrace();

        }

        return results;

    }

    public static int getTotalRegisteredVoters() {

        int total = 0;

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "SELECT COUNT(*) FROM voters";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                total = rs.getInt(1);

            }

            rs.close();
            ps.close();
            conn.close();

        }

        catch (Exception e) {

            e.printStackTrace();

        }

        return total;

    }

    public static int getTotalVotesCast() {

        int total = 0;

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "SELECT COUNT(*) FROM votes";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                total = rs.getInt(1);

            }

            rs.close();
            ps.close();
            conn.close();

        }

        catch (Exception e) {

            e.printStackTrace();

        }

        return total;

    }

}