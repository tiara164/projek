/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.raven.utils;

/**
 *
 * @author hirag
 */
import Connection.DatabaseConnection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.sql.PreparedStatement;

public class GenerateTransaksiId {
    private static final String PREFIX = "TRN";
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("ddMMyy");

    public static String GetId() {
        final String PREFIX = "TRN";
        final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("ddMMyy");
        String currentDate = DATE_FORMAT.format(new Date());
        String lastId = null;

        String query = "SELECT kode FROM transaksi WHERE kode LIKE ? ORDER BY kode DESC LIMIT 1";

        try {
            PreparedStatement ps = DatabaseConnection.getConn().prepareStatement(query);
            ps.setString(1, PREFIX + currentDate + "%");

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                lastId = rs.getString("kode");
            }

            if (lastId == null) {
                return PREFIX + currentDate + "001";
            }

            int lastNumber = Integer.parseInt(lastId.substring(PREFIX.length() + currentDate.length()));

            int newNumber = lastNumber + 1;

            return PREFIX + currentDate + String.format("%03d", newNumber);

        } catch (SQLException e) {
            System.out.println("Error saat generate ID transaksi: " + e.getMessage());
        }

        return null;
    }

}

