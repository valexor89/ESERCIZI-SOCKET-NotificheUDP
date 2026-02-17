package com.tpsit;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class NotificationServer {
    private static final int PORT = 9876;
    private static final String MESSAGE = "NOTIFICA: Sistema operativo aggiornato";

    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket()) {
            System.out.println("Server avviato. Inviando notifiche...");

            while (true) {
                byte[] buffer = MESSAGE.getBytes();
                InetAddress broadcastAddress = InetAddress.getByName("255.255.255.255");
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length, broadcastAddress, PORT);

                socket.send(packet);
                System.out.println("Notifica inviata: " + MESSAGE);

                Thread.sleep(5000); // Invia una notifica ogni 5 secondi
            }
        } catch (Exception e) {
            System.err.println("Errore nel server: " + e.getMessage());
        }
    }
}