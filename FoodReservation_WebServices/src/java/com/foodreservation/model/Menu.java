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
public class Menu extends MyModel {
    private int idMenu;
    private String namaMenu;
    private int harga;
    private String kategori; 
    private int stokMenu;
    
    public int getStokMenu() {
        return stokMenu;
    }

    public void setStokMenu(int stokMenu) {
        this.stokMenu = stokMenu;
    }


    public int getIdMenu() {
        return idMenu;
    }

    public void setIdMenu(int idMenu) {
        this.idMenu = idMenu;
    }

    public String getNamaMenu() {
        return namaMenu;
    }

    public void setNamaMenu(String namaMenu) {
        this.namaMenu = namaMenu;
    }

    public int getHarga() {
        return harga;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public Menu() {
        super();
    }

    public Menu(String namaMenu, int harga, String kategori, int stok) {
        super();
        this.namaMenu = namaMenu;
        this.harga = harga;
        this.kategori = kategori;
        this.stokMenu = stok;
    }

    @Override
    public void insertData() {
        try {
            String query = "INSERT INTO menus (namaMenu, harga, kategori, stok) VALUES (?, ?, ?, ?)";
            PreparedStatement sql = conn.prepareStatement(query);
            sql.setString(1, this.namaMenu);
            sql.setInt(2, this.harga);
            sql.setString(3, this.kategori);
            sql.setInt(4, this.stokMenu);
            sql.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error Insert Menu: " + e.getMessage());
        }
    }

    @Override
    public void updateData() {
        try {
            String query = "UPDATE menus SET namaMenu = ?, harga = ?, kategori = ?, stok = ? WHERE idMenu = ?";
            PreparedStatement sql = conn.prepareStatement(query);
            sql.setString(1, this.namaMenu);
            sql.setInt(2, this.harga);
            sql.setString(3, this.kategori);
            sql.setInt(4, this.stokMenu);
            sql.setInt(5, this.idMenu);
            sql.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error Update Menu: " + e.getMessage());
        }
    }

    @Override
    public void deleteData() {
        try {
            String query = "DELETE FROM menus WHERE idMenu = ?";
            PreparedStatement sql  = conn.prepareStatement(query);
            sql.setInt(1, this.idMenu);
            sql.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error Delete Menu: " + e.getMessage());
        }
    }

    @Override
    public ArrayList<Object> viewListData() {
        ArrayList<Object> list = new ArrayList<>();
        try {
            String query = "SELECT * FROM menus";
            statement = conn.createStatement();
            result = statement.executeQuery(query);
            while (result.next()) {
                Menu m = new Menu();
                m.idMenu = result.getInt("idMenu");
                m.namaMenu = result.getString("namaMenu");
                m.harga = result.getInt("harga");
                m.kategori = result.getString("kategori");
                m.stokMenu = result.getInt("stok");
                list.add(m);
            }
        } catch (Exception e) {
            System.out.println("Error View Menu List: " + e.getMessage());
        }
        return list;
    }
    // Fungsi khusus untuk Pencarian Menu
    public ArrayList<Object> searchData(String keyword, String kategori) {
        ArrayList<Object> list = new ArrayList<>();
        try {
            // Logika pintar: Kalau kategori "Semua" dipilih, kita pakai wildcard "%"
            String filterKategori = kategori.equalsIgnoreCase("Semua") ? "%" : kategori;
            
            // Query mencari nama yang mengandung keyword DAN sesuai kategori
            String query = "SELECT * FROM menus WHERE namaMenu LIKE ? AND kategori LIKE ?";
            java.sql.PreparedStatement ps = conn.prepareStatement(query);
            
            // Menambahkan % di depan dan belakang keyword agar bisa cari di tengah kata
            ps.setString(1, "%" + keyword + "%"); 
            ps.setString(2, filterKategori);
            
            java.sql.ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Menu m = new Menu();
                m.setIdMenu(rs.getInt("idMenu")); // Sesuaikan dengan nama kolom ID di database-mu
                m.setNamaMenu(rs.getString("namaMenu"));
                m.setHarga(rs.getInt("harga")); // Atau getInt jika harga pakai integer
                m.setKategori(rs.getString("kategori"));
                list.add(m);
            }
        } catch (Exception e) {
            System.out.println("Error Search Menu: " + e.getMessage());
        }
        return list;
    }
}
