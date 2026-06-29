/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/WebServices/WebService.java to edit this template
 */
package com.foodreservation.services;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.jws.WebService;
import javax.jws.WebMethod;
import javax.jws.WebParam;

/**
 *
 * @author Valent
 */
@WebService(serviceName = "Reservation")
public class Reservation {

    /**
     * This is a sample web service operation
     */
    @WebMethod(operationName = "hello")
    public String hello(@WebParam(name = "name") String txt) {
        return "Hello " + txt + " !";
    }

    @WebMethod(operationName = "addReservation")
    public String addReservation(
            @WebParam(name = "username") String username,
            @WebParam(name = "namaPemesan") String namaPemesan,
            @WebParam(name = "tanggal") String tanggal,
            @WebParam(name = "jam") String jam,
            @WebParam(name = "jumlahOrang") String jumlahOrang) {

        // Panggil model yang barusan kita buat
        com.foodreservation.model.Reservation resModel = new com.foodreservation.model.Reservation();
        return resModel.insertBooking(username, namaPemesan, tanggal, jam, jumlahOrang);
    }

    @WebMethod(operationName = "checkoutOrder")
    public String checkoutOrder(
            @WebParam(name = "idReservasi") String idReservasi,
            @WebParam(name = "totalHarga") String totalHarga,
            @WebParam(name = "detailItems") String detailItems) {

        com.foodreservation.model.Reservation resModel = new com.foodreservation.model.Reservation();
        return resModel.insertOrder(idReservasi, totalHarga, detailItems);
    }

    @WebMethod(operationName = "cekReservasiAktif")
    public String cekReservasiAktif(@WebParam(name = "username") String username) {
        com.foodreservation.model.Reservation resModel = new com.foodreservation.model.Reservation();
        return resModel.cekReservasiAktif(username);
    }

    @WebMethod(operationName = "cancelReservation")
    public String cancelReservation(@WebParam(name = "idReservasi") String idReservasi) {
        com.foodreservation.model.Reservation resModel = new com.foodreservation.model.Reservation();
        return resModel.cancelReservation(idReservasi);
    }

    @WebMethod(operationName = "getHistoryReservasi")
    public String getHistoryReservasi(@WebParam(name = "username") String username) {
        com.foodreservation.model.Reservation resModel = new com.foodreservation.model.Reservation();
        return resModel.getHistoryReservasi(username);
    }
    
    
    @WebMethod(operationName = "getAntreanDapur")
    public String getAntreanDapur() {
        com.foodreservation.model.Reservation resModel = new com.foodreservation.model.Reservation();
        return resModel.getAntreanDapur();
    }

    @WebMethod(operationName = "updateStatusPesanan")
    public String updateStatusPesanan(
            @WebParam(name = "idOrders") String idOrders, 
            @WebParam(name = "statusBaru") String statusBaru) {
        
        com.foodreservation.model.Reservation resModel = new com.foodreservation.model.Reservation();
        return resModel.updateStatusPesanan(idOrders, statusBaru);
    }
    
    @WebMethod(operationName = "getAllReservations")
    public String getAllReservations() {
        com.foodreservation.model.Reservation resModel = new com.foodreservation.model.Reservation();
        return resModel.getAllReservations();
    }
}
