package com.example.onlinevotingsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class ElectionDAO {

    public static Election getCurrentElection() {

        Election election = null;

        try {

            Connection conn = DBConnection.getConnection();

            String sql =
                    "SELECT * FROM elections LIMIT 1";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()){

                election = new Election(

                        rs.getInt("election_id"),
                        rs.getString("election_name"),
                        rs.getTimestamp("start_datetime").toLocalDateTime(),
                        rs.getTimestamp("end_datetime").toLocalDateTime(),
                        rs.getString("status")

                );

            }

            rs.close();
            ps.close();
            conn.close();

        }

        catch(Exception e){

            e.printStackTrace();

        }

        return election;

    }

    public static void closeElection(){

        try{

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "UPDATE elections SET status='CLOSED' WHERE election_id=1 AND status='OPEN'";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.executeUpdate();

            ps.close();
            conn.close();

        }

        catch(Exception e){

            System.out.println("ElectionDAO Error:");
            e.printStackTrace();

        }

    }

    public static int getTotalRegisteredVoters(){

        int total = 0;

        try{

            Connection conn = DBConnection.getConnection();

            String sql = "SELECT COUNT(*) FROM voters";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                total = rs.getInt(1);

            }

            rs.close();
            ps.close();
            conn.close();

        }

        catch(Exception e){

            e.printStackTrace();

        }

        return total;

    }

    public static int getTotalVotesCast(){

        int total = 0;

        try{

            Connection conn = DBConnection.getConnection();

            String sql = "SELECT COUNT(*) FROM votes";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                total = rs.getInt(1);

            }

            rs.close();
            ps.close();
            conn.close();

        }

        catch(Exception e){

            e.printStackTrace();

        }

        return total;

    }

}