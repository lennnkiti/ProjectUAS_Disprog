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

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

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
            PreparedStatement sql = conn.prepareStatement(query);
            sql.setString(1, this.nama);
            sql.setString(2, this.email);
            sql.setString(3, this.username);
            sql.setString(4, this.password);
            sql.setString(5, this.role);
            sql.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error Insert User: " + e.getMessage());
            throw new RuntimeException(e.getMessage());
        }
    }

    // Fungsi bantu untuk mengecek login
    public String checkLogin(String username, String password) {
        try {
            String query = "SELECT role FROM users WHERE username = ? AND password = ?";
            PreparedStatement sql = conn.prepareStatement(query);
            sql.setString(1, username);
            sql.setString(2, password);
            result = sql.executeQuery();

            if (result.next()) {
                return result.getString("role"); // Mengembalikan 'Admin' atau 'Customer'
            }
        } catch (Exception e) {
            System.out.println("Error Login: " + e.getMessage());
        }
        return "NONE"; // Jika data tidak ditemukan
    }
// 1. Fungsi Ambil Data Profil

    public String getProfile(String targetUsername) {
        try {
            String query = "SELECT nama, email, username, password FROM users WHERE username = ?";
            java.sql.PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, targetUsername);
            java.sql.ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // Return format: nama,email,username,password
                return rs.getString("nama") + "," + rs.getString("email") + "," + rs.getString("username") + "," + rs.getString("password");
            }
            return "NOT_FOUND";
        } catch (Exception e) {
            return "ERROR:" + e.getMessage();
        }
    }

    /// 2. Fungsi Update Profil (Username bisa diubah)
    public void updateProfile(String namaBaru, String emailBaru, String usernameLama, String usernameBaru, String passBaru) {
        try {
            // Tambahkan SET username = ?
            String query = "UPDATE users SET nama = ?, email = ?, username = ?, password = ? WHERE username = ?";
            java.sql.PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, namaBaru);
            ps.setString(2, emailBaru);
            ps.setString(3, usernameBaru); // Username baru untuk disimpan
            ps.setString(4, passBaru);
            ps.setString(5, usernameLama); // Username lama sebagai acuan pencarian
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("Error Update Profil: " + e.getMessage());
        }
    }

    // 3. Fungsi Hapus Akun
    public void deleteAccount(String targetUsername) {
        try {
            String query = "DELETE FROM users WHERE username = ?";
            java.sql.PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, targetUsername);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("Error Delete Akun: " + e.getMessage());
        }
    }

    @Override
    public void updateData() {
    }

    @Override
    public void deleteData() {
    }

    @Override
    public ArrayList<Object> viewListData() {
        return null;
    }
}
