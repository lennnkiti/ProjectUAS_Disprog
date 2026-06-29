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
            @WebParam(name = "nomorMeja") String nomorMeja,
            @WebParam(name = "tanggal") String tanggal, 
            @WebParam(name = "jam") String jam,
            @WebParam(name = "jumlahOrang") String jumlahOrang) {
        
        // Panggil model yang barusan kita buat
        com.foodreservation.model.Reservation resModel = new com.foodreservation.model.Reservation();
        return resModel.insertBooking(username, namaPemesan, nomorMeja, tanggal, jam, jumlahOrang);
    }
}
