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
public class Table extends MyModel {
    private int idTables;
    private int nomorMeja;
    private int kapasitas;
    private String status; // 'Tersedia', 'Dipesan', 'Digunakan'

    public Table() {
        super();
    }

    public Table(int nomorMeja, int kapasitas, String status) {
        super();
        this.nomorMeja = nomorMeja;
        this.kapasitas = kapasitas;
        this.status = status;
    }

    @Override
    public void insertData() {
        try {
            String query = "INSERT INTO tables (nomorMeja, kapasitas, status) VALUES (?, ?, ?)";
            PreparedStatement sql = conn.prepareStatement(query);
            sql.setInt(1, this.nomorMeja);
            sql.setInt(2, this.kapasitas);
            sql.setString(3, this.status);
            sql.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error Insert Table: " + e.getMessage());
        }
    }

    @Override
    public void updateData() {
        try {
            String query = "UPDATE tables SET nomorMeja = ?, kapasitas = ?, status = ? WHERE idTables = ?";
            PreparedStatement sql = conn.prepareStatement(query);
            sql.setInt(1, this.nomorMeja);
            sql.setInt(2, this.kapasitas);
            sql.setString(3, this.status);
            sql.setInt(4, this.idTables);
            sql.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error Update Table: " + e.getMessage());
        }
    }

    @Override
    public void deleteData() {}

    @Override
    public ArrayList<Object> viewListData() {
        ArrayList<Object> list = new ArrayList<>();
        try {
            String query = "SELECT * FROM tables";
            statement = conn.createStatement();
            result = statement.executeQuery(query);
            while (result.next()) {
                Table t = new Table();
                t.idTables = result.getInt("idTables");
                t.nomorMeja = result.getInt("nomorMeja");
                t.kapasitas = result.getInt("kapasitas");
                t.status = result.getString("status");
                list.add(t);
            }
        } catch (Exception e) {
            System.out.println("Error View Table List: " + e.getMessage());
        }
        return list;
    }
}
