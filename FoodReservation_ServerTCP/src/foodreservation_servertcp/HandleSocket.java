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

                        // SINKRONISASI 5 PARAMETER:
                        // data[1] = username
                        // data[2] = namaPemesan
                        // data[3] = tanggal
                        // data[4] = jam
                        // data[5] = jumlahOrang
                        // (data[6] dihapus karena nomorMeja sudah otomatis diurus database!)
                        String result = port.addReservation(data[1], data[2], data[3], data[4], data[5]);
                        sendChat(result);
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                } else if (command.equals("CHECKOUT")) {
                    try {
                        com.foodreservation.services.Reservation_Service service = new com.foodreservation.services.Reservation_Service();
                        com.foodreservation.services.Reservation port = service.getReservationPort();

                        // data[1]=idReservasi, data[2]=totalHarga, data[3]=detailItems(teks panjang)
                        String result = port.checkoutOrder(data[1], data[2], data[3]);
                        sendChat(result);
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP: " + e.getMessage());
                    }
                } else if (command.equals("CEK_RESERVASI")) {
                    try {
                        com.foodreservation.services.Reservation_Service service = new com.foodreservation.services.Reservation_Service();
                        com.foodreservation.services.Reservation port = service.getReservationPort();

                        // data[1] = username
                        sendChat(port.cekReservasiAktif(data[1]));
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                } else if (command.equals("BOOKING")) {
                    try {
                        com.foodreservation.services.Reservation_Service service = new com.foodreservation.services.Reservation_Service();
                        com.foodreservation.services.Reservation port = service.getReservationPort();

                        // Kirim 5 parameter tanpa nomor meja karena sudah otomatis diatur DB
                        // data[1]=username, data[2]=namaPemesan, data[3]=tanggal, data[4]=jam, data[5]=jumlahOrang
                        String result = port.addReservation(data[1], data[2], data[3], data[4], data[5]);
                        sendChat(result);
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                } else if (command.equals("CANCEL_RESERVASI")) {
                    try {
                        com.foodreservation.services.Reservation_Service service = new com.foodreservation.services.Reservation_Service();
                        com.foodreservation.services.Reservation port = service.getReservationPort();

                        // data[1] = idReservasi
                        String result = port.cancelReservation(data[1]);
                        sendChat(result);
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                } else if (command.equals("HISTORY_RESERVASI")) {
                    try {
                        com.foodreservation.services.Reservation_Service service = new com.foodreservation.services.Reservation_Service();
                        com.foodreservation.services.Reservation port = service.getReservationPort();

                        // data[1] = username
                        String result = port.getHistoryReservasi(data[1]);
                        sendChat(result);
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                } else if (command.equals("GET_ANTREAN")) {
                    try {
                        com.foodreservation.services.Reservation_Service service = new com.foodreservation.services.Reservation_Service();
                        com.foodreservation.services.Reservation port = service.getReservationPort();

                        String result = port.getAntreanDapur();
                        sendChat(result);
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                } else if (command.equals("UPDATE_STATUS_PESANAN")) {
                    try {
                        com.foodreservation.services.Reservation_Service service = new com.foodreservation.services.Reservation_Service();
                        com.foodreservation.services.Reservation port = service.getReservationPort();

                        // data[1] = idOrders, data[2] = statusBaru
                        String result = port.updateStatusPesanan(data[1], data[2]);
                        sendChat(result);
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                } else if (command.equals("GET_ALL_RESERVASI")) {
                    try {
                        com.foodreservation.services.Reservation_Service service = new com.foodreservation.services.Reservation_Service();
                        com.foodreservation.services.Reservation port = service.getReservationPort();

                        String result = port.getAllReservations();
                        sendChat(result);
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                } else if (command.equals("GET_LAPORAN")) {
                    try {
                        com.foodreservation.services.Reservation_Service service = new com.foodreservation.services.Reservation_Service();
                        com.foodreservation.services.Reservation port = service.getReservationPort();

                        // data[1] = tglAwal, data[2] = tglAkhir
                        String result = port.getLaporanPeriode(data[1], data[2]);
                        sendChat(result);
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                } else if (command.equals("BAYAR_PESANAN")) {
                    try {
                        com.foodreservation.services.Reservation_Service service = new com.foodreservation.services.Reservation_Service();
                        com.foodreservation.services.Reservation port = service.getReservationPort();

                        // data[1] = idOrders
                        String result = port.prosesPembayaran(data[1]);
                        sendChat(result);
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                } else if (command.equals("GET_KASIR")) {
                    try {
                        com.foodreservation.services.Reservation_Service service = new com.foodreservation.services.Reservation_Service();
                        com.foodreservation.services.Reservation port = service.getReservationPort();

                        String result = port.getOrdersKasir();
                        sendChat(result);
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                } else if (command.equals("GET_KASIR_DETAIL")) {
                    try {
                        com.foodreservation.services.Reservation_Service service = new com.foodreservation.services.Reservation_Service();
                        com.foodreservation.services.Reservation port = service.getReservationPort();

                        String result = port.getDetailPesananKasir(data[1]); // data[1] = idOrders
                        sendChat(result);
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                }
                else if (command.equals("GET_ANTREAN_STAFF")) {
                    try {
                        com.foodreservation.services.Reservation_Service service = new com.foodreservation.services.Reservation_Service();
                        com.foodreservation.services.Reservation port = service.getReservationPort();
                        
                        sendChat(port.getAntreanStaff());
                    } catch (Exception e) { 
                        sendChat("ERROR_SERVER_TCP"); 
                    }
                }
                else if (command.equals("GET_ANTREAN_DAPUR")) {
                    try {
                        com.foodreservation.services.Reservation_Service service = new com.foodreservation.services.Reservation_Service();
                        com.foodreservation.services.Reservation port = service.getReservationPort();
                        
                        // Menarik data antrean dapur dari Web Service
                        sendChat(port.getAntreanDapur());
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
