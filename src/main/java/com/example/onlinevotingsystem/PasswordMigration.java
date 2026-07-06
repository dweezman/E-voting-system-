package com.example.onlinevotingsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PasswordMigration {

    public static void migratePasswords() {

        try {

            Connection conn = DBConnection.getConnection();

            PreparedStatement select =
                    conn.prepareStatement(
                            "SELECT voter_id,password FROM voters"
                    );

            ResultSet rs = select.executeQuery();

            while(rs.next()){

                String voterId =
                        rs.getString("voter_id");

                String plainPassword =
                        rs.getString("password");

                String hashed =
                        PasswordUtil.hashPassword(plainPassword);

                PreparedStatement update =
                        conn.prepareStatement(

                                "UPDATE voters SET password=? WHERE voter_id=?"

                        );

                update.setString(1, hashed);

                update.setString(2, voterId);

                update.executeUpdate();

                update.close();

            }

            rs.close();

            select.close();

            conn.close();

            System.out.println("Migration Completed.");

        }

        catch(Exception ex){

            ex.printStackTrace();

        }

    }

}