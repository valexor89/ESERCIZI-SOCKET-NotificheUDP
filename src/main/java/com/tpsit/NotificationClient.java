package com.tpsit;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class NotificationClient {
    private static final int PORT = 9876;

    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket(PORT)) {
            System.out.println("Client in ascolto sulla porta " + PORT);

            byte[] buffer = new byte[1024];
            while (true) {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);

                String message = new String(packet.getData(), 0, packet.getLength());
                System.out.println("Notifica ricevuta: " + message);
            }
        } catch (Exception e) {
            System.err.println("Errore nel client: " + e.getMessage());
        }
    }
}