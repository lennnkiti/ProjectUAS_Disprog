/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foodreservation_servertcp;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

/**
 *
 * @author Valent
 */
public class HandleSocket extends Thread {

    FormServer parent;
    Socket client;
    DataOutputStream out;
    BufferedReader in;

    public HandleSocket(FormServer _parent, Socket _client) {
        this.parent = _parent;
        this.client = _client;
        try {
            this.out = new DataOutputStream(client.getOutputStream());
            this.in = new BufferedReader(new InputStreamReader(client.getInputStream()));
        } catch (Exception e) {
            System.out.println("Error setup stream: " + e.getMessage());
        }
    }

    // Method kirim balasan ke client pakai DataOutputStream
    public void sendChat(String tmp) {
        try {
            out.writeBytes(tmp + "\n");
        } catch (IOException ex) {
            System.out.println("Error sendChat: " + ex.getMessage());
        }
    }

    @Override
    public void run() {
        while (true) {
            try {
                String msg = in.readLine();
                if (msg == null) {
                    break;
                }

                parent.txtLog.append("Request masuk: " + msg + "\n");
                String[] data = msg.split(";");
                String command = data[0];

                // ==========================================
                // BLOK USER SERVICES (Login, Register, Profil)
                // ==========================================
                if (command.equals("LOGIN")) {
                    try {
                        com.foodreservation.services.UserServices_Service service = new com.foodreservation.services.UserServices_Service();
                        com.foodreservation.services.UserServices port = service.getUserServicesPort();
                        sendChat(port.login(data[1], data[2]));
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                    }
                } else if (command.equals("REGISTER")) {
                    try {
                        com.foodreservation.services.UserServices_Service service = new com.foodreservation.services.UserServices_Service();
                        com.foodreservation.services.UserServices port = service.getUserServicesPort();
                        sendChat(port.register(data[1], data[2], data[3], data[4], data[5]));
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                    }
                } else if (command.equals("GET_PROFILE")) {
                    try {
                        com.foodreservation.services.UserServices_Service service = new com.foodreservation.services.UserServices_Service();
                        com.foodreservation.services.UserServices port = service.getUserServicesPort();
                        sendChat(port.getProfile(data[1]));
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                    }
                } else if (command.equals("UPDATE_PROFILE")) {
                    try {
                        com.foodreservation.services.UserServices_Service service = new com.foodreservation.services.UserServices_Service();
                        com.foodreservation.services.UserServices port = service.getUserServicesPort();
                        sendChat(port.updateProfile(data[1], data[2], data[3], data[4], data[5]));
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                    }
                } else if (command.equals("DELETE_ACCOUNT")) {
                    try {
                        com.foodreservation.services.UserServices_Service service = new com.foodreservation.services.UserServices_Service();
                        com.foodreservation.services.UserServices port = service.getUserServicesPort();
                        sendChat(port.deleteAccount(data[1]));
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                    }
                } // ==========================================
                // BLOK MENU SERVICES (CRUD Menu & Cari)
                // ==========================================
                else if (command.equals("ADD_MENU")) {
                    try {
                        com.foodreservation.services.MenuServices_Service service = new com.foodreservation.services.MenuServices_Service();
                        com.foodreservation.services.MenuServices port = service.getMenuServicesPort();
                        sendChat(port.addMenu(data[1], Integer.parseInt(data[2]), data[3], Integer.parseInt(data[4])));
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                    }
                } else if (command.equals("VIEW_MENU")) {
                    try {
                        com.foodreservation.services.MenuServices_Service service = new com.foodreservation.services.MenuServices_Service();
                        com.foodreservation.services.MenuServices port = service.getMenuServicesPort();
                        sendChat(port.viewMenu());
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                    }
                } else if (command.equals("UPDATE_MENU")) {
                    try {
                        com.foodreservation.services.MenuServices_Service service = new com.foodreservation.services.MenuServices_Service();
                        com.foodreservation.services.MenuServices port = service.getMenuServicesPort();
                        sendChat(port.updateMenu(Integer.parseInt(data[1]), data[2], Integer.parseInt(data[3]), data[4], Integer.parseInt(data[5])));
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                    }
                } else if (command.equals("DELETE_MENU")) {
                    try {
                        com.foodreservation.services.MenuServices_Service service = new com.foodreservation.services.MenuServices_Service();
                        com.foodreservation.services.MenuServices port = service.getMenuServicesPort();
                        sendChat(port.deleteMenu(Integer.parseInt(data[1])));
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                    }
                } else if (command.equals("SEARCH_MENU")) {
                    String keyword = data.length > 1 ? data[1] : "";
                    String kategori = data.length > 2 ? data[2] : "Semua";
                    try {
                        com.foodreservation.services.MenuServices_Service service = new com.foodreservation.services.MenuServices_Service();
                        com.foodreservation.services.MenuServices port = service.getMenuServicesPort();
                        sendChat(port.searchMenu(keyword, kategori));
                    } catch (Exception e) {
                        sendChat("ERROR_DB: " + e.getMessage());
                    }
                } // ==========================================
                // BLOK TABLE SERVICES (CRUD Meja)
                // ==========================================
                else if (command.equals("ADD_TABLE")) {
                    try {
                        com.foodreservation.services.TableServices_Service service = new com.foodreservation.services.TableServices_Service();
                        com.foodreservation.services.TableServices port = service.getTableServicesPort();
                        sendChat(port.addTable(Integer.parseInt(data[1]), Integer.parseInt(data[2]), data[3]));
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                    }
                } else if (command.equals("VIEW_TABLE")) {
                    try {
                        com.foodreservation.services.TableServices_Service service = new com.foodreservation.services.TableServices_Service();
                        com.foodreservation.services.TableServices port = service.getTableServicesPort();
                        sendChat(port.viewTable());
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                    }
                } else if (command.equals("UPDATE_TABLE")) {
                    try {
                        com.foodreservation.services.TableServices_Service service = new com.foodreservation.services.TableServices_Service();
                        com.foodreservation.services.TableServices port = service.getTableServicesPort();
                        sendChat(port.updateTable(Integer.parseInt(data[1]), Integer.parseInt(data[2]), Integer.parseInt(data[3]), data[4]));
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                    }
                } else if (command.equals("DELETE_TABLE")) {
                    try {
                        com.foodreservation.services.TableServices_Service service = new com.foodreservation.services.TableServices_Service();
                        com.foodreservation.services.TableServices port = service.getTableServicesPort();
                        sendChat(port.deleteTable(Integer.parseInt(data[1])));
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                    }
                } else if (command.equals("BOOKING")) {
                    try {
                        // Panggil nama file yang benar: Reservation_Service
                        com.foodreservation.services.Reservation_Service service = new com.foodreservation.services.Reservation_Service();
                        com.foodreservation.services.Reservation port = service.getReservationPort();

                        // data[1]=username, data[2]=nomorMeja, data[3]=tanggal, data[4]=jam, data[5]=jumlahOrang
                        String result = port.addReservation(data[1], data[2], data[3], data[4], data[5], data[6]);
                        sendChat(result);
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                }
            } catch (Exception ex) {
                parent.txtLog.append("Seorang client terputus.\n");
                break;
            }
        }
    }
}
