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
    private String kategori; // 'Makanan', 'Minuman'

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

    public Menu(String namaMenu, int harga, String kategori) {
        super();
        this.namaMenu = namaMenu;
        this.harga = harga;
        this.kategori = kategori;
    }

    @Override
    public void insertData() {
        try {
            String query = "INSERT INTO menus (namaMenu, harga, kategori) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, this.namaMenu);
            ps.setInt(2, this.harga);
            ps.setString(3, this.kategori);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error Insert Menu: " + e.getMessage());
        }
    }

    @Override
    public void updateData() {
        try {
            String query = "UPDATE menus SET namaMenu = ?, harga = ?, kategori = ? WHERE idMenu = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, this.namaMenu);
            ps.setInt(2, this.harga);
            ps.setString(3, this.kategori);
            ps.setInt(4, this.idMenu);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error Update Menu: " + e.getMessage());
        }
    }

    @Override
    public void deleteData() {
        try {
            String query = "DELETE FROM menus WHERE idMenu = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, this.idMenu);
            ps.executeUpdate();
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
                list.add(m);
            }
        } catch (Exception e) {
            System.out.println("Error View Menu List: " + e.getMessage());
        }
        return list;
    }
}
