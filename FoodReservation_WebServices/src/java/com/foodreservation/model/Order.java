/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.foodreservation.model;

import java.sql.PreparedStatement;
import java.sql.Statement;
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
            PreparedStatement sql = conn.prepareStatement(query);
            sql.setInt(1, this.idOrders);
            sql.setInt(2, this.idReservasi);
            sql.setInt(3, this.totalHarga);
            sql.setString(4, this.statusPesanan);
            sql.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error Insert Order: " + e.getMessage());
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

    public String insertOrder(String idReservasi, String totalHarga, String detailItems) {
        try {
            String q1 = "INSERT INTO orders (idReservasi, totalHarga, statusPesanan, statusPembayaran) VALUES (?, ?, 'Pending','Belum Bayar')";
            PreparedStatement ps1 = conn.prepareStatement(q1, Statement.RETURN_GENERATED_KEYS);
            ps1.setInt(1, Integer.parseInt(idReservasi));
            ps1.setInt(2, Integer.parseInt(totalHarga));
            ps1.executeUpdate();

            int idOrderBaru = -1;
            java.sql.ResultSet rs = ps1.getGeneratedKeys();
            if (rs.next()) {
                idOrderBaru = rs.getInt(1);
            }

            if (idOrderBaru != -1 && detailItems != null && !detailItems.isEmpty()) {
                String q2 = "INSERT INTO orderdetails (idOrders, idMenu, quantity, subtotal) VALUES (?, ?, ?, ?)";
                java.sql.PreparedStatement ps2 = conn.prepareStatement(q2);
                String[] items = detailItems.split("\\|");
                for (String item : items) {
                    String[] detail = item.split(",");
                    ps2.setInt(1, idOrderBaru);
                    ps2.setInt(2, Integer.parseInt(detail[0]));
                    ps2.setInt(3, Integer.parseInt(detail[1]));
                    ps2.setInt(4, Integer.parseInt(detail[2]));
                    ps2.executeUpdate();
                }
            }

            String q3 = "UPDATE reservations SET statusReservasi = 'diterima' WHERE idReservasi = ?";
            java.sql.PreparedStatement ps3 = conn.prepareStatement(q3);
            ps3.setInt(1, Integer.parseInt(idReservasi));
            ps3.executeUpdate();

            String q4 = "UPDATE tables SET status = 'Digunakan' WHERE idTables = (SELECT idTables FROM reservations WHERE idReservasi = ?)";
            java.sql.PreparedStatement ps4 = conn.prepareStatement(q4);
            ps4.setInt(1, Integer.parseInt(idReservasi));
            ps4.executeUpdate();

            return "SUCCESS";
        } catch (Exception e) {
            return "ERROR_DB_CHECKOUT: " + e.getMessage();
        }
    }

    public String getAntreanStaff() {
        String result = "";
        try {
            String query = "SELECT o.idOrders, t.nomorMeja, r.namaPemesan, m.namaMenu, od.quantity, o.statusPesanan "
                    + "FROM orders o "
                    + "INNER JOIN reservations r ON o.idReservasi = r.idReservasi "
                    + "INNER JOIN tables t ON r.idTables = t.idTables "
                    + "INNER JOIN orderdetails od ON o.idOrders = od.idOrders "
                    + "INNER JOIN menus m ON od.idMenu = m.idMenu "
                    + "WHERE o.statusPesanan IN ('Pending', 'Preparing', 'Ready') "
                    + "ORDER BY o.idOrders ASC";

            java.sql.PreparedStatement ps = conn.prepareStatement(query);
            java.sql.ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                result += rs.getInt("idOrders") + ","
                        + rs.getInt("nomorMeja") + ","
                        + rs.getString("namaPemesan") + ","
                        + rs.getString("namaMenu") + ","
                        + rs.getInt("quantity") + ","
                        + rs.getString("statusPesanan") + ";";
            }
            if (result.isEmpty()) {
                return "KOSONG";
            }
            return result;
        } catch (Exception e) {
            return "ERROR_STAFF: " + e.getMessage();
        }
    }

    public String getAntreanDapur() {
        String result = "";
        try {
            String query = "SELECT o.idOrders, t.nomorMeja, r.namaPemesan, m.namaMenu, od.quantity, o.statusPesanan "
                    + "FROM orders o "
                    + "INNER JOIN reservations r ON o.idReservasi = r.idReservasi "
                    + "INNER JOIN tables t ON r.idTables = t.idTables "
                    + "INNER JOIN orderdetails od ON o.idOrders = od.idOrders "
                    + "INNER JOIN menus m ON od.idMenu = m.idMenu "
                    + "WHERE o.statusPesanan IN ('Pending', 'Preparing') "
                    + "ORDER BY o.idOrders ASC";

            java.sql.PreparedStatement ps = conn.prepareStatement(query);
            java.sql.ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                result += rs.getInt("idOrders") + ","
                        + rs.getInt("nomorMeja") + ","
                        + rs.getString("namaPemesan") + ","
                        + rs.getString("namaMenu") + ","
                        + rs.getInt("quantity") + ","
                        + rs.getString("statusPesanan") + ";";
            }
            if (result.isEmpty()) {
                return "KOSONG";
            }
            return result;
        } catch (Exception e) {
            return "ERROR_DAPUR: " + e.getMessage();
        }
    }

    public String updateStatusPesanan(String idOrders, String statusBaru) {
        try {
            String query = "UPDATE orders SET statusPesanan = ? WHERE idOrders = ?";
            java.sql.PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, statusBaru);
            ps.setInt(2, Integer.parseInt(idOrders));
            ps.executeUpdate();

            return "SUCCESS";
        } catch (Exception e) {
            return "ERROR_UPDATE_STATUS: " + e.getMessage();
        }
    }

    public String prosesPembayaran(String idOrders, String uangBayar, String kembalian) {
        try {
            String qGetMeja = "SELECT r.idTables, r.idReservasi FROM orders o "
                    + "INNER JOIN reservations r ON o.idReservasi = r.idReservasi "
                    + "WHERE o.idOrders = ?";
            java.sql.PreparedStatement psGet = conn.prepareStatement(qGetMeja);
            psGet.setInt(1, Integer.parseInt(idOrders));
            java.sql.ResultSet rs = psGet.executeQuery();

            if (rs.next()) {
                int idTables = rs.getInt("idTables");
                int idReservasi = rs.getInt("idReservasi");
                
                String qUpdateMeja = "UPDATE tables SET status = 'Tersedia' WHERE idTables = ?";
                java.sql.PreparedStatement psMeja = conn.prepareStatement(qUpdateMeja);
                psMeja.setInt(1, idTables);
                psMeja.executeUpdate();

                String qUpdateOrder = "UPDATE orders SET statusPembayaran = 'Lunas', uangBayar = ?, kembalian = ? WHERE idOrders = ?";
                java.sql.PreparedStatement psOrder = conn.prepareStatement(qUpdateOrder);
                psOrder.setInt(1, Integer.parseInt(uangBayar));
                psOrder.setInt(2, Integer.parseInt(kembalian));
                psOrder.setInt(3, Integer.parseInt(idOrders));
                psOrder.executeUpdate();
                
                String qUpdateReservasi = "UPDATE reservations SET statusReservasi = 'Selesai' WHERE idReservasi = ?";
                java.sql.PreparedStatement psRes = conn.prepareStatement(qUpdateReservasi);
                psRes.setInt(1, idReservasi);
                psRes.executeUpdate();

                return "SUCCESS";
            }
            return "ERROR_MEJA_NOT_FOUND";
        } catch (Exception e) {
            return "ERROR_PAYMENT: " + e.getMessage();
        }
    }

    public String getOrdersKasir() {
        String result = ""; 
        try {
            String query = "SELECT o.idOrders, t.nomorMeja, r.namaPemesan, o.totalHarga, o.statusPesanan "
                    + "FROM orders o "
                    + "INNER JOIN reservations r ON o.idReservasi = r.idReservasi "
                    + "INNER JOIN tables t ON r.idTables = t.idTables "
                    + "WHERE o.statusPembayaran = 'Belum Bayar' AND o.statusPesanan = 'Served' "
                    + "ORDER BY o.idOrders ASC";

            java.sql.PreparedStatement ps = conn.prepareStatement(query);
            java.sql.ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                result += rs.getInt("idOrders") + ","
                        + rs.getInt("nomorMeja") + ","
                        + rs.getString("namaPemesan") + ","
                        + rs.getInt("totalHarga") + ","
                        + rs.getString("statusPesanan") + ";";
            }

            if (result.isEmpty()) {
                return "KOSONG";
            }
            return result;
        } catch (Exception e) {
            return "ERROR_KASIR: " + e.getMessage();
        }
    }

    public String getOrdersAll() {
        String result = "";
        try {
            String query = "SELECT o.idOrders, t.nomorMeja, r.namaPemesan, o.totalHarga, o.statusPesanan, o.statusPembayaran "
                    + "FROM orders o "
                    + "INNER JOIN reservations r ON o.idReservasi = r.idReservasi "
                    + "INNER JOIN tables t ON r.idTables = t.idTables "
                    + "ORDER BY o.idOrders ASC";

            java.sql.PreparedStatement ps = conn.prepareStatement(query);
            java.sql.ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                result += rs.getInt("idOrders") + ","
                        + rs.getInt("nomorMeja") + ","
                        + rs.getString("namaPemesan") + ","
                        + rs.getInt("totalHarga") + ","
                        + rs.getString("statusPesanan") + ","
                        + rs.getString("statusPembayaran") + ";";
            }

            if (result.isEmpty()) {
                return "KOSONG";
            }
            return result;
        } catch (Exception e) {
            return "ERROR_ADMIN: " + e.getMessage();
        }
    }

    public String updateStatusPembayaran(String idOrders, String statusBaru) {
        try {
            String query = "UPDATE orders SET statusPembayaran = ? WHERE idOrders = ?";
            java.sql.PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, statusBaru);
            ps.setInt(2, Integer.parseInt(idOrders));
            ps.executeUpdate();

            return "SUCCESS";
        } catch (Exception e) {
            return "ERROR_UPDATE_STATUS: " + e.getMessage();
        }
    }
}
