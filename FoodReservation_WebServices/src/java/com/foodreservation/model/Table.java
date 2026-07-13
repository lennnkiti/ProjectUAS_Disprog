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

    private int idMeja;
    private int nomorMeja;
    private int kapasitas;
    private String status;

    public Table(int idMeja, int nomorMeja, int kapasitas, String status) {
        this.idMeja = idMeja;
        this.nomorMeja = nomorMeja;
        this.kapasitas = kapasitas;
        this.status = status;
    }

    public int getIdMeja() {
        return idMeja;
    }

    public void setIdMeja(int idMeja) {
        this.idMeja = idMeja;
    }

    public int getNomorMeja() {
        return nomorMeja;
    }

    public void setNomorMeja(int nomorMeja) {
        this.nomorMeja = nomorMeja;
    }

    public int getKapasitas() {
        return kapasitas;
    }

    public void setKapasitas(int kapasitas) {
        this.kapasitas = kapasitas;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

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
            throw new RuntimeException("Error Insert Table: " + e.getMessage());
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
            sql.setInt(4, this.idMeja);
            sql.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("Error Update Table: " + e.getMessage());
        }
    }

    @Override
    public void deleteData() {
        try {
            String query = "DELETE FROM tables WHERE idTables = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, this.idMeja);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("Error Delete Table: " + e.getMessage());
        }
    }

    @Override
    public ArrayList<Object> viewListData() {
        ArrayList<Object> list = new ArrayList<>();
        try {
           String query = "SELECT idTables, nomorMeja, kapasitas, "
                         + "CASE "
                         + "    WHEN EXISTS ("
                         + "        SELECT 1 FROM reservations r "
                         + "        WHERE r.idTables = tables.idTables "
                         + "        AND r.statusReservasi IN ('Menunggu', 'Diterima') "
                         + "        AND r.waktuReservasi BETWEEN NOW() AND DATE_ADD(NOW(), INTERVAL 1 HOUR)"
                         + "    ) THEN 'Digunakan' "
                         + "    ELSE status "
                         + "END AS status_aktif "
                         + "FROM tables";
            
            statement = conn.createStatement();
            result = statement.executeQuery(query);
            
            while (result.next()) {
                Table t = new Table();
                t.idMeja = result.getInt("idTables");
                t.nomorMeja = result.getInt("nomorMeja");
                t.kapasitas = result.getInt("kapasitas");
                t.status = result.getString("status_aktif"); 
                
                list.add(t);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error View Table List: " + e.getMessage());
        }
        return list;
    }
}
