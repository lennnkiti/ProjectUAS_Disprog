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
public class Order extends MyModel {
    private int idOrders;
    private int idReservasi;
    private int totalHarga;
    private String statusPesanan;

    public Order() {
        super();
    }

    @Override
    public void insertData() {
        try {
            String query = "INSERT INTO orders (idOrders, idReservasi, totalHarga, statusPesanan) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, this.idOrders);
            ps.setInt(2, this.idReservasi);
            ps.setInt(3, this.totalHarga);
            ps.setString(4, this.statusPesanan);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error Insert Order: " + e.getMessage());
        }
    }

    @Override
    public void updateData() {}
    @Override
    public void deleteData() {}
    @Override
    public ArrayList<Object> viewListData() { return null; }
}
