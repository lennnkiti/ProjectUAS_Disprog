/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.foodreservation.model;

import java.sql.PreparedStatement;
import java.util.ArrayList;

/**
 *
 * @author Valent
 */
public class OrderDetails extends MyModel {
    private int idOrderDetails;
    private int idOrders;
    private int idMenu;
    private int quantity;
    private int subtotal;

    public OrderDetails() {
        super();
    }

    @Override
    public void insertData() {
        try {
            String query = "INSERT INTO orderdetails (idOrderDetails, idOrders, idMenu, quantity, subtotal) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement sql = conn.prepareStatement(query);
            sql.setInt(1, this.idOrderDetails);
            sql.setInt(2, this.idOrders);
            sql.setInt(3, this.idMenu);
            sql.setInt(4, this.quantity);
            sql.setInt(5, this.subtotal);
            sql.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error Insert Order Detail: " + e.getMessage());
        }
    }

    @Override
    public void updateData() {}
    @Override
    public void deleteData() {}
    @Override
    public ArrayList<Object> viewListData() { return null; }
     public String getDetailPesananKasir(String idOrders) {
        String result = ""; // Pakai String biasa
        try {
            String query = "SELECT m.namaMenu, m.harga, od.quantity, od.subtotal " +
                           "FROM orderdetails od " +
                           "JOIN menus m ON od.idMenu = m.idMenu " +
                           "WHERE od.idOrders = ?";
            java.sql.PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, Integer.parseInt(idOrders));
            java.sql.ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                // Rangkai teks menggunakan +=
                result += rs.getString("namaMenu") + "," +
                          rs.getInt("harga") + "," +
                          rs.getInt("quantity") + "," +
                          rs.getInt("subtotal") + ";";
            }
            
            if(result.isEmpty()) return "KOSONG";
            return result;
        } catch (Exception e) {
            return "ERROR_DETAIL: " + e.getMessage();
        }
    }
}
