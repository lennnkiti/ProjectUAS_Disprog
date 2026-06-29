/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.foodreservation.model;

import java.sql.Statement;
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
    private String namaPemesan;

    public String getNamaPemesan() {
        return namaPemesan;
    }

    public void setNamaPemesan(String namaPemesan) {
        this.namaPemesan = namaPemesan;
    }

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
    public void deleteData() {
    }

    @Override
    public ArrayList<Object> viewListData() {
        return null;
    }

    public String insertBooking(String username, String namaPemesan, String tanggal, String jam, String jumlahOrang) {
        try {
            String waktuRes = tanggal + " " + jam + ":00";
            int jmlTamu = Integer.parseInt(jumlahOrang);

            // Cari meja kosong yang muat
            String qCariMeja = "SELECT nomorMeja FROM tables WHERE status = 'Kosong' AND kapasitas >= ? ORDER BY kapasitas ASC LIMIT 1";
            java.sql.PreparedStatement psCari = conn.prepareStatement(qCariMeja);
            psCari.setInt(1, jmlTamu);
            java.sql.ResultSet rsMeja = psCari.executeQuery();

            if (!rsMeja.next()) {
                return "ERROR_FULL;Maaf, tidak ada meja kosong yang memenuhi kapasitas tersebut!";
            }
            int noMejaOtomatis = rsMeja.getInt("nomorMeja");

            // Gunakan 'menunggu' (huruf kecil semua sesuai ENUM barumu)
            String q1 = "INSERT INTO reservations (idUser, idTables, waktuReservasi, jumlahTamu, statusReservasi, namaPemesan) "
                    + "VALUES ((SELECT idUser FROM users WHERE username = ?), "
                    + "(SELECT idTables FROM tables WHERE nomorMeja = ?), ?, ?, 'menunggu', ?)";

            java.sql.PreparedStatement ps1 = conn.prepareStatement(q1, java.sql.Statement.RETURN_GENERATED_KEYS);
            ps1.setString(1, username);
            ps1.setInt(2, noMejaOtomatis);
            ps1.setString(3, waktuRes);
            ps1.setInt(4, jmlTamu);
            ps1.setString(5, namaPemesan);
            ps1.executeUpdate();

            int idReservasiBaru = -1;
            java.sql.ResultSet rs = ps1.getGeneratedKeys();
            if (rs.next()) {
                idReservasiBaru = rs.getInt(1);
            }

            String q2 = "UPDATE tables SET status = 'Dipesan' WHERE nomorMeja = ?";
            java.sql.PreparedStatement ps2 = conn.prepareStatement(q2);
            ps2.setInt(1, noMejaOtomatis);
            ps2.executeUpdate();

            return "SUCCESS;" + idReservasiBaru + ";" + noMejaOtomatis;
        } catch (Exception e) {
            return "ERROR_DB_BOOKING: " + e.getMessage();
        }
    }

    public String insertOrder(String idReservasi, String totalHarga, String detailItems) {
        try {
            // statusPesanan diisi 'Pending' sesuai item ENUM pertama kamu
            String q1 = "INSERT INTO orders (idReservasi, totalHarga, statusPesanan) VALUES (?, ?, 'Pending')";
            java.sql.PreparedStatement ps1 = conn.prepareStatement(q1, java.sql.Statement.RETURN_GENERATED_KEYS);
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

            // MODUL POIN 3: statusReservasi diubah menjadi 'diterima' setelah checkout makan
            String q3 = "UPDATE reservations SET statusReservasi = 'diterima' WHERE idReservasi = ?";
            java.sql.PreparedStatement ps3 = conn.prepareStatement(q3);
            ps3.setInt(1, Integer.parseInt(idReservasi));
            ps3.executeUpdate();

            return "SUCCESS";
        } catch (Exception e) {
            return "ERROR_DB_CHECKOUT: " + e.getMessage();
        }
    }

    public String cancelReservation(String idReservasi) {
        try {
            String qGetMeja = "SELECT idTables FROM reservations WHERE idReservasi = ?";
            java.sql.PreparedStatement psGet = conn.prepareStatement(qGetMeja);
            psGet.setInt(1, Integer.parseInt(idReservasi));
            java.sql.ResultSet rs = psGet.executeQuery();

            if (rs.next()) {
                int idTables = rs.getInt("idTables");
                String qUpdateMeja = "UPDATE tables SET status = 'Tersedia' WHERE idTables = ?";
                java.sql.PreparedStatement psMeja = conn.prepareStatement(qUpdateMeja);
                psMeja.setInt(1, idTables);
                psMeja.executeUpdate();
            }

            String qCancel = "UPDATE reservations SET statusReservasi = 'dibatalkan' WHERE idReservasi = ?";
            java.sql.PreparedStatement psCancel = conn.prepareStatement(qCancel);
            psCancel.setInt(1, Integer.parseInt(idReservasi));
            psCancel.executeUpdate();

            return "SUCCESS";
        } catch (Exception e) {
            return "ERROR_CANCEL: " + e.getMessage();
        }
    }

    public String cekReservasiAktif(String username) {
        try {
            // Logika SQL: Cari idReservasi milik user ini yang BELUM ADA di tabel orders
            String query = "SELECT idReservasi FROM reservations WHERE idUser = (SELECT idUser FROM users WHERE username = ?) "
                    + "AND idReservasi NOT IN (SELECT idReservasi FROM orders) AND statusReservasi = 'Menunggu' LIMIT 1";

            java.sql.PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, username);
            java.sql.ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return "ADA;" + rs.getInt("idReservasi");
            }
            return "KOSONG";
        } catch (Exception e) {
            return "ERROR: " + e.getMessage();
        }
    }

    public String getHistoryReservasi(String username) {
        StringBuilder result = new StringBuilder();
        try {
            // Kita JOIN dengan tabel tables untuk mendapatkan nomor mejamu
            String query = "SELECT r.idReservasi, t.nomorMeja, r.waktuReservasi, r.jumlahTamu, r.statusReservasi "
                    + "FROM reservations r "
                    + "JOIN tables t ON r.idTables = t.idTables "
                    + "WHERE r.idUser = (SELECT idUser FROM users WHERE username = ?) "
                    + "ORDER BY r.idReservasi DESC";

            java.sql.PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, username);
            java.sql.ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                result.append(rs.getInt("idReservasi")).append(",")
                        .append(rs.getInt("nomorMeja")).append(",")
                        .append(rs.getString("waktuReservasi")).append(",")
                        .append(rs.getInt("jumlahTamu")).append(",")
                        .append(rs.getString("statusReservasi")).append(";");
            }

            if (result.length() == 0) {
                return "KOSONG";
            }
            return result.toString();
        } catch (Exception e) {
            return "ERROR_HISTORY: " + e.getMessage();
        }
    }

    public String getAntreanDapur() {
        StringBuilder result = new StringBuilder();
        try {
            // Melakukan JOIN ke 5 tabel sekaligus biar datanya lengkap untuk dapur!
            String query = "SELECT o.idOrders, t.nomorMeja, r.namaPemesan, m.namaMenu, od.quantity, o.statusPesanan "
                    + "FROM orders o "
                    + "JOIN reservations r ON o.idReservasi = r.idReservasi "
                    + "JOIN tables t ON r.idTables = t.idTables "
                    + "JOIN orderdetails od ON o.idOrders = od.idOrders "
                    + "JOIN menus m ON od.idMenu = m.idMenu "
                    + "WHERE o.statusPesanan != 'Served' "
                    + // Yang sudah disajikan tidak perlu tampil di dapur
                    "ORDER BY o.idOrders ASC"; // Urutkan dari pesanan paling lama

            java.sql.PreparedStatement ps = conn.prepareStatement(query);
            java.sql.ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                result.append(rs.getInt("idOrders")).append(",")
                        .append(rs.getInt("nomorMeja")).append(",")
                        .append(rs.getString("namaPemesan")).append(",")
                        .append(rs.getString("namaMenu")).append(",")
                        .append(rs.getInt("quantity")).append(",")
                        .append(rs.getString("statusPesanan")).append(";");
            }

            if (result.length() == 0) {
                return "KOSONG";
            }
            return result.toString();
        } catch (Exception e) {
            return "ERROR_GET_ANTREAN: " + e.getMessage();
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

    public String getAllReservations() {
        StringBuilder result = new StringBuilder();
        try {
            // JOIN dengan users dan tables biar nama customer dan nomor meja kelihatan jelas
            String query = "SELECT r.idReservasi, u.username, r.namaPemesan, t.nomorMeja, r.waktuReservasi, r.jumlahTamu, r.statusReservasi "
                    + "FROM reservations r "
                    + "JOIN users u ON r.idUser = u.idUser "
                    + "JOIN tables t ON r.idTables = t.idTables "
                    + "ORDER BY r.idReservasi DESC"; // Yang terbaru ada di atas

            java.sql.PreparedStatement ps = conn.prepareStatement(query);
            java.sql.ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                result.append(rs.getInt("idReservasi")).append(",")
                        .append(rs.getString("username")).append(",")
                        .append(rs.getString("namaPemesan")).append(",")
                        .append(rs.getInt("nomorMeja")).append(",")
                        .append(rs.getString("waktuReservasi")).append(",")
                        .append(rs.getInt("jumlahTamu")).append(",")
                        .append(rs.getString("statusReservasi")).append(";");
            }

            if (result.length() == 0) {
                return "KOSONG";
            }
            return result.toString();
        } catch (Exception e) {
            return "ERROR_ALL_RESERVASI: " + e.getMessage();
        }
    }
}
