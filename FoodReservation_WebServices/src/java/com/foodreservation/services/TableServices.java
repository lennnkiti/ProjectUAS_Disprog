/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/WebServices/WebService.java to edit this template
 */
package com.foodreservation.services;

import javax.jws.WebService;
import javax.jws.WebMethod;
import javax.jws.WebParam;

/**
 *
 * @author Valent
 */
@WebService(serviceName = "TableServices")
public class TableServices {

    /**
     * This is a sample web service operation
     */
    @WebMethod(operationName = "hello")
    public String hello(@WebParam(name = "name") String txt) {
        return "Hello " + txt + " !";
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
}
