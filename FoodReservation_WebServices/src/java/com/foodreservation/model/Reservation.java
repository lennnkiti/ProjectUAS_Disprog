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
public class Reservation extends MyModel {
    private int idReservasi;
    private int idUser;
    private int idTables;
    private String waktuReservasi; // Dikirim berwujud format String DATETIME YYYY-MM-DD HH:MM:SS
    private int jumlahTamu;
    private String statusReservasi; // 'Pending', 'Confirmed', 'Cancelled'

    public int getIdReservasi() {
        return idReservasi;
    }

    public void setIdReservasi(int idReservasi) {
        this.idReservasi = idReservasi;
    }

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public int getIdTables() {
        return idTables;
    }

    public void setIdTables(int idTables) {
        this.idTables = idTables;
    }

    public String getWaktuReservasi() {
        return waktuReservasi;
    }

    public void setWaktuReservasi(String waktuReservasi) {
        this.waktuReservasi = waktuReservasi;
    }

    public int getJumlahTamu() {
        return jumlahTamu;
    }

    public void setJumlahTamu(int jumlahTamu) {
        this.jumlahTamu = jumlahTamu;
    }

    public String getStatusReservasi() {
        return statusReservasi;
    }

    public void setStatusReservasi(String statusReservasi) {
        this.statusReservasi = statusReservasi;
    }

    public Reservation() {
        super();
    }

    @Override
    public void insertData() {
        try {
            String query = "INSERT INTO reservations (idUser, idTables, waktuReservasi, jumlahTamu, statusReservasi) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement sql = conn.prepareStatement(query);
            sql.setInt(1, this.idUser);
            sql.setInt(2, this.idTables);
            sql.setString(3, this.waktuReservasi);
            sql.setInt(4, this.jumlahTamu);
            sql.setString(5, this.statusReservasi);
            sql.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error Insert Reservation: " + e.getMessage());
        }
    }

    @Override
    public void updateData() {
        try {
            String query = "UPDATE reservations SET statusReservasi = ? WHERE idReservasi = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, this.statusReservasi);
            ps.setInt(2, this.idReservasi);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error Update Reservation Status: " + e.getMessage());
        }
    }

    @Override
    public void deleteData() {}

    @Override
    public ArrayList<Object> viewListData() { return null; }
}
