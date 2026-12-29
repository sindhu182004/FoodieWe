package com.tap.test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.tap.util.DBConnection;

public class DBConnectionTest {

    public static void main(String[] args) {

        String query = "SELECT DATABASE()";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement pstmt =
                    con.prepareStatement(query);
            ResultSet rs = pstmt.executeQuery()
        ) {

            System.out.println(
                    "Database connected successfully!");

            if (rs.next()) {
                System.out.println(
                        "Database Name: " + rs.getString(1));
            }

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
    }
}