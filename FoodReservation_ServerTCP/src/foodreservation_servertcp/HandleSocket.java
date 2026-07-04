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
import java.util.ArrayList;

/**
 *
 * @author Valent
 */
public class HandleSocket extends Thread {

    FormServer parent;
    Socket client;
    DataOutputStream out;
    BufferedReader in;
    // LIST GLOBAL: Nyimpen semua client yang lagi konek (Biar gampang di-refresh massal)
    public static ArrayList<HandleSocket> allClients = new ArrayList<>();

    public HandleSocket(FormServer _parent, Socket _client) {
        this.parent = _parent;
        this.client = _client;
        try {
            this.out = new DataOutputStream(client.getOutputStream());
            this.in = new BufferedReader(new InputStreamReader(client.getInputStream()));

            allClients.add(this);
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

    public static void broadcastRefresh(String signal) {
        for (HandleSocket hs : allClients) {
            hs.sendChat(signal);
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
                // BLOK USER SERVICES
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
                // BLOK MENU SERVICES
                // ==========================================
                else if (command.equals("ADD_MENU")) {
                    try {
                        com.foodreservation.services.MenuServices_Service service = new com.foodreservation.services.MenuServices_Service();
                        com.foodreservation.services.MenuServices port = service.getMenuServicesPort();
                        String res = port.addMenu(data[1], Integer.parseInt(data[2]), data[3], Integer.parseInt(data[4]));
                        sendChat(res);
                        if (res.equals("ADD_MENU_SUCCESS")) {
                            broadcastRefresh("REFRESH_MENU");
                        }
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
                        String res = port.updateMenu(Integer.parseInt(data[1]), data[2], Integer.parseInt(data[3]), data[4], Integer.parseInt(data[5]));
                        sendChat(res);
                        if (res.equals("UPDATE_MENU_SUCCESS")) {
                            broadcastRefresh("REFRESH_MENU");
                        }
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                    }
                } else if (command.equals("DELETE_MENU")) {
                    try {
                        com.foodreservation.services.MenuServices_Service service = new com.foodreservation.services.MenuServices_Service();
                        com.foodreservation.services.MenuServices port = service.getMenuServicesPort();
                        String res = port.deleteMenu(Integer.parseInt(data[1]));
                        sendChat(res);
                        if (res.equals("DELETE_MENU_SUCCESS")) {
                            broadcastRefresh("REFRESH_MENU");
                        }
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
                // BLOK TABLE SERVICES 
                // ==========================================
                else if (command.equals("ADD_TABLE")) {
                    try {
                        com.foodreservation.services.TableServices_Service service = new com.foodreservation.services.TableServices_Service();
                        com.foodreservation.services.TableServices port = service.getTableServicesPort();
                        String res = port.addTable(Integer.parseInt(data[1]), Integer.parseInt(data[2]), data[3]);
                        sendChat(res);
                        if (res.equals("ADD_TABLE_SUCCESS")) {
                            broadcastRefresh("REFRESH_TABLE");
                        }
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
                        String res = port.updateTable(Integer.parseInt(data[1]), Integer.parseInt(data[2]), Integer.parseInt(data[3]), data[4]);
                        sendChat(res);
                        if (res.equals("UPDATE_TABLE_SUCCESS")) {
                            broadcastRefresh("REFRESH_TABLE");
                        }
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                    }
                } else if (command.equals("DELETE_TABLE")) {
                    try {
                        com.foodreservation.services.TableServices_Service service = new com.foodreservation.services.TableServices_Service();
                        com.foodreservation.services.TableServices port = service.getTableServicesPort();
                        String res = port.deleteTable(Integer.parseInt(data[1]));
                        sendChat(res);
                        if (res.equals("DELETE_TABLE_SUCCESS")) {
                            broadcastRefresh("REFRESH_TABLE");
                        }
                    } catch (Exception e) {
                        sendChat("ERROR_DB");
                    }
                } // ==========================================
                // BLOK RESERVATION SERVICES 
                // ==========================================
                else if (command.equals("BOOKING")) {
                    try {
                        com.foodreservation.services.Reservation_Service service = new com.foodreservation.services.Reservation_Service();
                        com.foodreservation.services.Reservation port = service.getReservationPort();
                        String result = port.addReservation(data[1], data[2], data[3], data[4], data[5]);
                        sendChat(result);

                        // TERIAK! Biar layar Admin & Customer lain auto-refresh meja
                        if (result.startsWith("SUCCESS")) {
                            broadcastRefresh("REFRESH_TABLE");
                            broadcastRefresh("REFRESH_RESERVASI");
                        }
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                } else if (command.equals("CEK_RESERVASI")) {
                    try {
                        com.foodreservation.services.Reservation_Service service = new com.foodreservation.services.Reservation_Service();
                        com.foodreservation.services.Reservation port = service.getReservationPort();
                        sendChat(port.cekReservasiAktif(data[1]));
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                } else if (command.equals("CANCEL_RESERVASI")) {
                    try {
                        com.foodreservation.services.Reservation_Service service = new com.foodreservation.services.Reservation_Service();
                        com.foodreservation.services.Reservation port = service.getReservationPort();
                        String result = port.cancelReservation(data[1]);
                        sendChat(result);

                        // TERIAK! Biar meja dilepas secara massal
                        if (result.equals("SUCCESS")) {
                            broadcastRefresh("REFRESH_TABLE");
                            broadcastRefresh("REFRESH_RESERVASI");
                        }
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                } else if (command.equals("HISTORY_RESERVASI")) {
                    try {
                        com.foodreservation.services.Reservation_Service service = new com.foodreservation.services.Reservation_Service();
                        com.foodreservation.services.Reservation port = service.getReservationPort();
                        sendChat(port.getHistoryReservasi(data[1]));
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                } else if (command.equals("GET_ALL_RESERVASI")) {
                    try {
                        com.foodreservation.services.Reservation_Service service = new com.foodreservation.services.Reservation_Service();
                        com.foodreservation.services.Reservation port = service.getReservationPort();
                        sendChat(port.getAllReservations());
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                } else if (command.equals("GET_LAPORAN")) {
                    try {
                        com.foodreservation.services.Reservation_Service service = new com.foodreservation.services.Reservation_Service();
                        com.foodreservation.services.Reservation port = service.getReservationPort();
                        sendChat(port.getLaporanPeriode(data[1], data[2]));
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                } // ==========================================
                // BLOK ORDER SERVICES 
                // ==========================================
                else if (command.equals("CHECKOUT")) {
                    try {
                        com.foodreservation.services.OrderWS_Service service = new com.foodreservation.services.OrderWS_Service();
                        com.foodreservation.services.OrderWS port = service.getOrderWSPort();
                        String result = port.checkoutOrder(data[1], data[2], data[3]);
                        sendChat(result);

                        // TERIAK! Checkout berhasil -> layar dapur, staff, & kasir harus kedip!
                        if (result.equals("SUCCESS")) {
                            broadcastRefresh("REFRESH_ORDER");
                            broadcastRefresh("REFRESH_TABLE");
                        }
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP: " + e.getMessage());
                    }
                } else if (command.equals("BAYAR_PESANAN")) {
                    try {
                        com.foodreservation.services.OrderWS_Service service = new com.foodreservation.services.OrderWS_Service();
                        com.foodreservation.services.OrderWS port = service.getOrderWSPort();
                        String result = port.prosesPembayaran(data[1]);
                        sendChat(result);

                        // TERIAK! Pembayaran lunas = Meja kembali tersedia!
                        if (result.equals("SUCCESS")) {
                            broadcastRefresh("REFRESH_TABLE");
                            broadcastRefresh("REFRESH_ORDER");
                        }
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                } else if (command.equals("GET_KASIR")) {
                    try {
                        com.foodreservation.services.OrderWS_Service service = new com.foodreservation.services.OrderWS_Service();
                        com.foodreservation.services.OrderWS port = service.getOrderWSPort();
                        sendChat(port.getOrdersKasir());
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                } else if (command.equals("UPDATE_STATUS_PESANAN")) {
                    try {
                        com.foodreservation.services.OrderWS_Service service = new com.foodreservation.services.OrderWS_Service();
                        com.foodreservation.services.OrderWS port = service.getOrderWSPort();
                        String result = port.updateStatusPesanan(data[1], data[2]);
                        sendChat(result);

                        // TERIAK! Status update -> Refresh semua orderan dapur/staff/kasir
                        if (result.equals("SUCCESS")) {
                            broadcastRefresh("REFRESH_ORDER");
                        }
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                } else if (command.equals("GET_ANTREAN_STAFF")) {
                    try {
                        com.foodreservation.services.OrderWS_Service service = new com.foodreservation.services.OrderWS_Service();
                        com.foodreservation.services.OrderWS port = service.getOrderWSPort();
                        sendChat(port.getAntreanStaff());
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                } else if (command.equals("GET_ANTREAN_DAPUR")) {
                    try {
                        com.foodreservation.services.OrderWS_Service service = new com.foodreservation.services.OrderWS_Service();
                        com.foodreservation.services.OrderWS port = service.getOrderWSPort();
                        sendChat(port.getAntreanDapur());
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                } // ==========================================
                // BLOK ORDER DETAILS SERVICES
                // ==========================================
                else if (command.equals("GET_KASIR_DETAIL")) {
                    try {
                        com.foodreservation.services.OrderDetailsWS_Service service = new com.foodreservation.services.OrderDetailsWS_Service();
                        com.foodreservation.services.OrderDetailsWS port = service.getOrderDetailsWSPort();
                        sendChat(port.getDetailPesananKasir(data[1]));
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                } else if (command.equals("GET_ALL_ORDERS")) {
                    try {
                        com.foodreservation.services.OrderWS_Service service = new com.foodreservation.services.OrderWS_Service();
                        com.foodreservation.services.OrderWS port = service.getOrderWSPort();
                        // Asumsi di Web Service OrderWS lu udah bikin method getAllOrders()
                        sendChat(port.getOrdersAll());
                    } catch (Exception e) {
                        sendChat("ERROR_SERVER_TCP");
                    }
                } else if (command.equals("UPDATE_STATUS_PEMBAYARAN")) {
                    try {
                        com.foodreservation.services.OrderWS_Service service = new com.foodreservation.services.OrderWS_Service();
                        com.foodreservation.services.OrderWS port = service.getOrderWSPort();
                        // Asumsi di Web Service OrderWS lu udah bikin method getAllOrders()
                        String res = port.updateStatusPembayaran(data[1], data[2]);
                        sendChat(res);
                        // --- TAMBAHAN PENTING ---
                        if (res.equals("SUCCESS")) {
                            broadcastRefresh("REFRESH_ORDER");

                            if (data[2].equals("Lunas")) {
                                broadcastRefresh("REFRESH_TABLE");
                            }
                        }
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
