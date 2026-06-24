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
                // Menerima payload dari Client
                String msg = in.readLine();
                if (msg == null) {
                    break;
                }

                // Tampilkan log di UI Server
                parent.txtLog.append("Request masuk: " + msg + "\n");

                // Pecah pesan menggunakan titik koma (;)
                String[] data = msg.split(";");
                String command = data[0];

                if (command.equals("LOGIN")) {
                    String username = data[1];
                    String password = data[2];

                    try {
                        // Memanggil Web Service Login
                        com.foodreservation.services.FoodReservationServices_Service service = new com.foodreservation.services.FoodReservationServices_Service();
                        com.foodreservation.services.FoodReservationServices port = service.getFoodReservationServicesPort();

                        // Eksekusi fungsi login asli ke database
                        String result = port.login(username, password);

                        sendChat(result); // Balas "Admin", "Customer", atau "NONE" ke Client
                        parent.txtLog.append("Respon DB dikirim: " + result + "\n");
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                        parent.txtLog.append("Gagal konek DB: " + e.getMessage() + "\n");
                    }

                } else if (command.equals("REGISTER")) {
                    String nama = data[1];
                    String email = data[2];
                    String username = data[3];
                    String password = data[4];
                    String role = data[5];

                    try {
                        // Memanggil Web Service Register
                        com.foodreservation.services.FoodReservationServices_Service service = new com.foodreservation.services.FoodReservationServices_Service();
                        com.foodreservation.services.FoodReservationServices port = service.getFoodReservationServicesPort();

                        // Eksekusi fungsi register asli ke database
                        String result = port.register(nama, email, username, password, role);

                        sendChat(result); // Balas "REGISTER_SUCCESS" atau "FAILED" ke Client
                        parent.txtLog.append("Respon DB dikirim: " + result + "\n");
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                        parent.txtLog.append("Gagal konek DB: " + e.getMessage() + "\n");
                    }

                } else if (command.equals("ADD_MENU")) {
                    // Format dari client: ADD_MENU;Nasi Goreng;15000;Makanan
                    String namaMenu = data[1];
                    int harga = Integer.parseInt(data[2]); // Konversi ke integer untuk harga
                    String kategori = data[3];
                    int stok = Integer.parseInt(data[4]);

                    try {
                        com.foodreservation.services.FoodReservationServices_Service service = new com.foodreservation.services.FoodReservationServices_Service();
                        com.foodreservation.services.FoodReservationServices port = service.getFoodReservationServicesPort();

                        // Eksekusi fungsi addMenu ke Web Service
                        String result = port.addMenu(namaMenu, harga, kategori, stok);

                        sendChat(result);
                        parent.txtLog.append("Respon DB dikirim: " + result + "\n");
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                        parent.txtLog.append("Gagal konek DB: " + e.getMessage() + "\n");
                    }

                } else if (command.equals("VIEW_MENU")) {
                    // Format dari client: VIEW_MENU
                    try {
                        com.foodreservation.services.FoodReservationServices_Service service = new com.foodreservation.services.FoodReservationServices_Service();
                        com.foodreservation.services.FoodReservationServices port = service.getFoodReservationServicesPort();

                        // Eksekusi fungsi viewMenu ke Web Service
                        String result = port.viewMenu();

                        sendChat(result); // Balas string panjang berisi data menu ke Client
                        parent.txtLog.append("Respon DB dikirim: Sukses ambil data menu\n");
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                        parent.txtLog.append("Gagal konek DB: " + e.getMessage() + "\n");
                    }
                } else if (command.equals("UPDATE_MENU")) {
                    // Format dari client: UPDATE_MENU;idMenu;namaMenu;harga;kategori
                    int idMenu = Integer.parseInt(data[1]);
                    String namaMenu = data[2];
                    int harga = Integer.parseInt(data[3]);
                    String kategori = data[4];
                    int stok = Integer.parseInt(data[5]);

                    try {
                        com.foodreservation.services.FoodReservationServices_Service service = new com.foodreservation.services.FoodReservationServices_Service();
                        com.foodreservation.services.FoodReservationServices port = service.getFoodReservationServicesPort();

                        String result = port.updateMenu(idMenu, namaMenu, harga, kategori, stok);

                        sendChat(result);
                        parent.txtLog.append("Respon DB dikirim: " + result + "\n");
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                        parent.txtLog.append("Gagal konek DB: " + e.getMessage() + "\n");
                    }

                } else if (command.equals("DELETE_MENU")) {
                    // Format dari client: DELETE_MENU;idMenu
                    int idMenu = Integer.parseInt(data[1]);

                    try {
                        com.foodreservation.services.FoodReservationServices_Service service = new com.foodreservation.services.FoodReservationServices_Service();
                        com.foodreservation.services.FoodReservationServices port = service.getFoodReservationServicesPort();

                        String result = port.deleteMenu(idMenu);

                        sendChat(result);
                        parent.txtLog.append("Respon DB dikirim: " + result + "\n");
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                        parent.txtLog.append("Gagal konek DB: " + e.getMessage() + "\n");
                    }

                } else if (command.equals("SEARCH_MENU")) {
                    // Payload dari client nanti formatnya: SEARCH_MENU;keyword;kategori
                    String keyword = "";
                    String kategori = "Semua"; // Default jika kosong

                    // Kita pakai pengamanan length supaya tidak error kalau keyword dikosongin
                    if (data.length > 1) keyword = data[1];
                    if (data.length > 2) kategori = data[2];

                    try {
                        com.foodreservation.services.FoodReservationServices_Service service = new com.foodreservation.services.FoodReservationServices_Service();
                        com.foodreservation.services.FoodReservationServices port = service.getFoodReservationServicesPort();
                        
                        String result = port.searchMenu(keyword, kategori);
                        sendChat(result);
                    } catch (Exception e) { 
                        sendChat("ERROR_DB: " + e.getMessage()); 
                    }
                } else if (command.equals("GET_PROFILE")) {
                    String username = data[1];
                    try {
                        com.foodreservation.services.FoodReservationServices_Service service = new com.foodreservation.services.FoodReservationServices_Service();
                        com.foodreservation.services.FoodReservationServices port = service.getFoodReservationServicesPort();
                        String result = port.getProfile(username);
                        sendChat(result);
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                    }

                } else if (command.equals("UPDATE_PROFILE")) {
                    // Format Payload: UPDATE_PROFILE;nama;email;oldUsername;newUsername;password
                    String nama = data[1];
                    String email = data[2];
                    String oldUsername = data[3];
                    String newUsername = data[4];
                    String password = data[5];
                    try {
                        com.foodreservation.services.FoodReservationServices_Service service = new com.foodreservation.services.FoodReservationServices_Service();
                        com.foodreservation.services.FoodReservationServices port = service.getFoodReservationServicesPort();

                        String result = port.updateProfile(nama, email, oldUsername, newUsername, password);
                        sendChat(result);
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                    }

                } else if (command.equals("DELETE_ACCOUNT")) {
                    String username = data[1];
                    try {
                        com.foodreservation.services.FoodReservationServices_Service service = new com.foodreservation.services.FoodReservationServices_Service();
                        com.foodreservation.services.FoodReservationServices port = service.getFoodReservationServicesPort();
                        String result = port.deleteAccount(username);
                        sendChat(result);
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                    }
                } else if (command.equals("ADD_TABLE")) {
                    int nomorMeja = Integer.parseInt(data[1]);
                    int kapasitas = Integer.parseInt(data[2]);
                    String status = data[3];

                    try {
                        com.foodreservation.services.FoodReservationServices_Service service = new com.foodreservation.services.FoodReservationServices_Service();
                        com.foodreservation.services.FoodReservationServices port = service.getFoodReservationServicesPort();
                        String result = port.addTable(nomorMeja, kapasitas, status);
                        sendChat(result);
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                    }

                } else if (command.equals("VIEW_TABLE")) {
                    try {
                        com.foodreservation.services.FoodReservationServices_Service service = new com.foodreservation.services.FoodReservationServices_Service();
                        com.foodreservation.services.FoodReservationServices port = service.getFoodReservationServicesPort();
                        String result = port.viewTable();
                        sendChat(result);
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                    }

                } else if (command.equals("UPDATE_TABLE")) {
                    int idMeja = Integer.parseInt(data[1]);
                    int nomorMeja = Integer.parseInt(data[2]);
                    int kapasitas = Integer.parseInt(data[3]);
                    String status = data[4];

                    try {
                        com.foodreservation.services.FoodReservationServices_Service service = new com.foodreservation.services.FoodReservationServices_Service();
                        com.foodreservation.services.FoodReservationServices port = service.getFoodReservationServicesPort();
                        String result = port.updateTable(idMeja, nomorMeja, kapasitas, status);
                        sendChat(result);
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                    }

                } else if (command.equals("DELETE_TABLE")) {
                    int idMeja = Integer.parseInt(data[1]);

                    try {
                        com.foodreservation.services.FoodReservationServices_Service service = new com.foodreservation.services.FoodReservationServices_Service();
                        com.foodreservation.services.FoodReservationServices port = service.getFoodReservationServicesPort();
                        String result = port.deleteTable(idMeja); // Ganti nama method sesuaikan yang kamu buat tadi (deleteTable / deleteMeja)
                        sendChat(result);
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                    }
                }

            } catch (Exception ex) {
                parent.txtLog.append("Seorang client terputus.\n");
                break;
            }
        }
    }
}
