/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.raven.utils;

import Connection.DatabaseConnection;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author hirag
 */
public class GeneratePengeluaranBarangTransaksiId {
    private static final String PREFIX = "PBR";

    public static String GetId() {
        String lastId = null;
        String query = "SELECT id FROM pengeluaran_barang_transaksi ORDER BY id DESC LIMIT 1";

        try {
            ResultSet rs = DatabaseConnection.getData(query);

            if (rs.next()) {
                lastId = rs.getString("id");
            }

            if (lastId == null) {
                return PREFIX + "01";
            }

            int lastNumber = Integer.parseInt(lastId.substring(PREFIX.length()));

            int newNumber = lastNumber + 1;

            return PREFIX + String.format("%02d", newNumber);

        } catch (SQLException e) {
            System.out.println("Error saat generate ID barang: " + e.getMessage());
        }

        return null;
    }
}
