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
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, this.idOrderDetails);
            ps.setInt(2, this.idOrders);
            ps.setInt(3, this.idMenu);
            ps.setInt(4, this.quantity);
            ps.setInt(5, this.subtotal);
            ps.executeUpdate();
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
}
