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
@WebService(serviceName = "UserServices")
public class UserServices {

    /**
     * This is a sample web service operation
     */
    @WebMethod(operationName = "hello")
    public String hello(@WebParam(name = "name") String txt) {
        return "Hello " + txt + " !";
    }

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
}
