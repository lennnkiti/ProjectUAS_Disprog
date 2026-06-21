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
public class HandleSocket extends Thread{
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
                if (msg == null) break;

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
                }
            } catch (Exception ex) {
                parent.txtLog.append("Seorang client terputus.\n");
                break;
            }
        }
    }
}
