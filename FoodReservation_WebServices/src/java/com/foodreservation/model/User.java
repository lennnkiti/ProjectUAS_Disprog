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
public class User extends MyModel {
    private int idUser;
    private String nama;
    private String email;
    private String username;
    private String password;
    private String role;

    // Constructor Kosong
   public User() {
        this.username = "";
        this.password = "";
        this.getConnection();
    }

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Constructor untuk Register
    public User(String nama, String email, String username, String password, String role) {
        super();
        this.nama = nama;
        this.email = email;
        this.username = username;
        this.password = password;
        this.role = role;
    }
    
    // Prosedur simpan data register ke database
    @Override
    public void insertData() {
        try {
            String query = "INSERT INTO users (nama, email, username, password, role) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, this.nama);
            ps.setString(2, this.email);
            ps.setString(3, this.username);
            ps.setString(4, this.password);
            ps.setString(5, this.role);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error Insert User: " + e.getMessage());
        }
    }

    // Fungsi bantu untuk mengecek login
    public String checkLogin(String username, String password) {
        try {
            String query = "SELECT role FROM users WHERE username = ? AND password = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, username);
            ps.setString(2, password);
            result = ps.executeQuery();
            
            if (result.next()) {
                return result.getString("role"); // Mengembalikan 'Admin' atau 'Customer'
            }
        } catch (Exception e) {
            System.out.println("Error Login: " + e.getMessage());
        }
        return "NONE"; // Jika data tidak ditemukan
    }

    @Override
    public void updateData() {}

    @Override
    public void deleteData() {}

    @Override
    public ArrayList<Object> viewListData() { return null; }
}
