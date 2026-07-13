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
@WebService(serviceName = "OrderWS")
public class OrderWS {

    /**
     * This is a sample web service operation
     */
    @WebMethod(operationName = "hello")
    public String hello(@WebParam(name = "name") String txt) {
        return "Hello " + txt + " !";
    }

    @WebMethod(operationName = "checkoutOrder")
    public String checkoutOrder(
            @WebParam(name = "idReservasi") String idReservasi,
            @WebParam(name = "totalHarga") String totalHarga,
            @WebParam(name = "detailItems") String detailItems) {

        com.foodreservation.model.Order orderModel = new com.foodreservation.model.Order();
        return orderModel.insertOrder(idReservasi, totalHarga, detailItems);
    }

    @WebMethod(operationName = "prosesPembayaran")
    public String prosesPembayaran(
            @WebParam(name = "idOrders") String idOrders,
            @WebParam(name = "uangBayar") String uangBayar,
            @WebParam(name = "kembalian") String kembalian) {
        
        com.foodreservation.model.Order orderModel = new com.foodreservation.model.Order();
        return orderModel.prosesPembayaran(idOrders, uangBayar, kembalian);
    }

    @WebMethod(operationName = "getOrdersKasir")
    public String getOrdersKasir() {
        com.foodreservation.model.Order orderModel = new com.foodreservation.model.Order();
        return orderModel.getOrdersKasir();
    }

    @WebMethod(operationName = "getAntreanDapur")
    public String getAntreanDapur() {
        com.foodreservation.model.Order orderModel = new com.foodreservation.model.Order();
        return orderModel.getAntreanDapur();
    }

    @WebMethod(operationName = "updateStatusPesanan")
    public String updateStatusPesanan(
            @WebParam(name = "idOrders") String idOrders,
            @WebParam(name = "statusBaru") String statusBaru) {

        com.foodreservation.model.Order orderModel = new com.foodreservation.model.Order();
        return orderModel.updateStatusPesanan(idOrders, statusBaru);
    }

    @WebMethod(operationName = "getAntreanStaff")
    public String getAntreanStaff() {
        com.foodreservation.model.Order orderModel = new com.foodreservation.model.Order();
        return orderModel.getAntreanStaff();
    }

    @WebMethod(operationName = "getOrdersAll")
    public String getOrdersAll() {
        com.foodreservation.model.Order orderModel = new com.foodreservation.model.Order();
        return orderModel.getOrdersAll();
    }

    @WebMethod(operationName = "updateStatusPembayaran")
    public String updateStatusPembayaran(
            @WebParam(name = "idOrders") String idOrders,
            @WebParam(name = "statusBaru") String statusBaru) {

        com.foodreservation.model.Order orderModel = new com.foodreservation.model.Order();
        return orderModel.updateStatusPembayaran(idOrders, statusBaru);
    }
}
