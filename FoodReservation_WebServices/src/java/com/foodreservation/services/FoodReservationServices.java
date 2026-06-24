/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/WebServices/WebService.java to edit this template
 */
package com.foodreservation.services;

import com.foodreservation.model.User;
import javax.jws.WebService;
import javax.jws.WebMethod;
import javax.jws.WebParam;

/**
 *
 * @author Valent
 */
@WebService(serviceName = "FoodReservationServices")
public class FoodReservationServices {

    /**
     * This is a sample web service operation
     */
    @WebMethod(operationName = "register")
    public String register(
            @WebParam(name = "nama") String nama,
            @WebParam(name = "email") String email,
            @WebParam(name = "username") String username,
            @WebParam(name = "password") String password,
            @WebParam(name = "role") String role) {

        try {
            User newUser = new User(nama, email, username, password, role);
            newUser.insertData();
            return "REGISTER_SUCCESS";
        } catch (Exception e) {
            return "REGISTER_FAILED: " + e.getMessage();
        }
    }

    @WebMethod(operationName = "login")
    public String login(
            @WebParam(name = "username") String username,
            @WebParam(name = "password") String password) {

        User userObj = new User();
        return userObj.checkLogin(username, password); // Menghasilkan 'Admin', 'Customer', atau 'NONE'
    }

    @WebMethod(operationName = "addMenu")
    public String addMenu(
            @WebParam(name = "namaMenu") String namaMenu,
            @WebParam(name = "harga") int harga,
            @WebParam(name = "kategori") String kategori,
            @WebParam(name = "stok") int stok) {

        try {
            // Memanggil class model Menu yang sudah pernah kita buat
            com.foodreservation.model.Menu newMenu = new com.foodreservation.model.Menu(namaMenu, harga, kategori, stok);
            newMenu.insertData();
            return "ADD_MENU_SUCCESS";
        } catch (Exception e) {
            return "ADD_MENU_FAILED: " + e.getMessage();
        }
    }

    @WebMethod(operationName = "viewMenu")
    public String viewMenu() {
        try {
            com.foodreservation.model.Menu menuModel = new com.foodreservation.model.Menu();
            java.util.ArrayList<Object> listMenu = menuModel.viewListData();

            // Kita ubah list dari database menjadi satu baris String panjang
            // Agar mudah dikirim balik lewat TCP Socket ke Client
            String hasil = "";
            for (Object obj : listMenu) {
                com.foodreservation.model.Menu m = (com.foodreservation.model.Menu) obj;
                // Format pemisah: id,nama,harga,kategori;
                hasil += m.getIdMenu() + "," + m.getNamaMenu() + "," + m.getHarga() + "," + m.getKategori() + "," + m.getStokMenu() + ";";
            }

            if (hasil.isEmpty()) {
                return "KOSONG";
            }
            return hasil;
        } catch (Exception e) {
            return "ERROR: " + e.getMessage();
        }
    }

    @WebMethod(operationName = "updateMenu")
    public String updateMenu(
            @WebParam(name = "idMenu") int idMenu,
            @WebParam(name = "namaMenu") String namaMenu,
            @WebParam(name = "harga") int harga,
            @WebParam(name = "kategori") String kategori,
            @WebParam(name = "stok") int stok) {

        try {
            com.foodreservation.model.Menu updateObj = new com.foodreservation.model.Menu(namaMenu, harga, kategori, stok);
            updateObj.setIdMenu(idMenu); // Pastikan kamu punya method setIdMenu() di class Menu.java
            updateObj.updateData();
            return "UPDATE_MENU_SUCCESS";
        } catch (Exception e) {
            return "UPDATE_MENU_FAILED: " + e.getMessage();
        }
    }

    @WebMethod(operationName = "deleteMenu")
    public String deleteMenu(@WebParam(name = "idMenu") int idMenu) {
        try {
            com.foodreservation.model.Menu deleteObj = new com.foodreservation.model.Menu();
            deleteObj.setIdMenu(idMenu);
            deleteObj.deleteData();
            return "DELETE_MENU_SUCCESS";
        } catch (Exception e) {
            return "DELETE_MENU_FAILED: " + e.getMessage();
        }
    }

    @WebMethod(operationName = "getProfile")
    public String getProfile(@WebParam(name = "username") String username) {
        com.foodreservation.model.User userObj = new com.foodreservation.model.User();
        return userObj.getProfile(username);
    }

    @WebMethod(operationName = "updateProfile")
    public String updateProfile(
            @WebParam(name = "nama") String nama,
            @WebParam(name = "email") String email,
            @WebParam(name = "oldUsername") String oldUsername,
            @WebParam(name = "newUsername") String newUsername,
            @WebParam(name = "password") String password) {
        try {
            com.foodreservation.model.User userObj = new com.foodreservation.model.User();
            // Panggil method dengan 5 parameter
            userObj.updateProfile(nama, email, oldUsername, newUsername, password);
            return "UPDATE_PROFILE_SUCCESS";
        } catch (Exception e) {
            return "UPDATE_PROFILE_FAILED: " + e.getMessage();
        }
    }

    @WebMethod(operationName = "deleteAccount")
    public String deleteAccount(@WebParam(name = "username") String username) {
        try {
            com.foodreservation.model.User userObj = new com.foodreservation.model.User();
            userObj.deleteAccount(username);
            return "DELETE_ACCOUNT_SUCCESS";
        } catch (Exception e) {
            return "DELETE_ACCOUNT_FAILED: " + e.getMessage();
        }
    }

    @WebMethod(operationName = "addTable")
    public String addTable(
            @WebParam(name = "nomorMeja") int nomorMeja,
            @WebParam(name = "kapasitas") int kapasitas,
            @WebParam(name = "status") String status) {

        try {
            // Memanggil class model Menu yang sudah pernah kita buat
            com.foodreservation.model.Table newTable = new com.foodreservation.model.Table(nomorMeja, kapasitas, status);
            newTable.insertData();
            return "ADD_TABLE_SUCCESS";
        } catch (Exception e) {
            return "ADD_TABLE_FAILED: " + e.getMessage();
        }
    }

    @WebMethod(operationName = "viewTable")
    public String viewTable() {
        try {
            com.foodreservation.model.Table tableModel = new com.foodreservation.model.Table();
            java.util.ArrayList<Object> listTable = tableModel.viewListData();

            // Kita ubah list dari database menjadi satu baris String panjang
            // Agar mudah dikirim balik lewat TCP Socket ke Client
            String hasil = "";
            for (Object obj : listTable) {
                com.foodreservation.model.Table t = (com.foodreservation.model.Table) obj;
                // Format pemisah: id,nama,harga,kategori;
                hasil += t.getIdMeja() + "," + t.getNomorMeja() + "," + t.getKapasitas() + "," + t.getStatus() + ";";
            }

            if (hasil.isEmpty()) {
                return "KOSONG";
            }
            return hasil;
        } catch (Exception e) {
            return "ERROR: " + e.getMessage();
        }
    }

    @WebMethod(operationName = "updateTable")
    public String updateTable(
            @WebParam(name = "idMeja") int idMeja,
            @WebParam(name = "nomorMeja") int nomorMeja,
            @WebParam(name = "kapasitas") int kapasitas,
            @WebParam(name = "status") String status) {

        try {
            com.foodreservation.model.Table updateObj = new com.foodreservation.model.Table(idMeja, nomorMeja, kapasitas, status);
            updateObj.setIdMeja(idMeja); // Pastikan kamu punya method setIdMenu() di class Menu.java
            updateObj.updateData();
            return "UPDATE_TABLE_SUCCESS";
        } catch (Exception e) {
            return "UPDATE_TABLE_FAILED: " + e.getMessage();
        }
    }

    @WebMethod(operationName = "deleteTable")
    public String deleteTable(@WebParam(name = "idMeja") int idMeja) {
        try {
            com.foodreservation.model.Table deleteObj = new com.foodreservation.model.Table();
            deleteObj.setIdMeja(idMeja);
            deleteObj.deleteData();
            return "DELETE_TABLE_SUCCESS";
        } catch (Exception e) {
            return "DELETE_TABLE_FAILED: " + e.getMessage();
        }
    }

    @WebMethod(operationName = "searchMenu")
    public String searchMenu(
            @WebParam(name = "keyword") String keyword,
            @WebParam(name = "kategori") String kategori) {
        try {
            com.foodreservation.model.Menu menuModel = new com.foodreservation.model.Menu();
            java.util.ArrayList<Object> listMenu = menuModel.searchData(keyword, kategori);

            // Kita ubah list dari database menjadi format String panjang seperti viewMenu
            String hasil = "";
            for (Object obj : listMenu) {
                com.foodreservation.model.Menu m = (com.foodreservation.model.Menu) obj;
                // Format pemisah: id,nama,harga,kategori;
                hasil += m.getIdMenu() + "," + m.getNamaMenu() + "," + m.getHarga() + "," + m.getKategori() + ";";
            }

            if (hasil.isEmpty()) {
                return "KOSONG";
            }
            return hasil;
        } catch (Exception e) {
            return "ERROR: " + e.getMessage();
        }
    }
}
