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
@WebService(serviceName = "OrderDetailsWS")
public class OrderDetailsWS {

    /**
     * This is a sample web service operation
     */
    @WebMethod(operationName = "hello")
    public String hello(@WebParam(name = "name") String txt) {
        return "Hello " + txt + " !";
    }
    
    @WebMethod(operationName = "getDetailPesananKasir")
    public String getDetailPesananKasir(@WebParam(name = "idOrders") String idOrders) {
        com.foodreservation.model.OrderDetails odModel = new com.foodreservation.model.OrderDetails();
        return odModel.getDetailPesananKasir(idOrders);
    }
}
