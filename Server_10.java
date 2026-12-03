package LabExp;

import java.io.*;
import java.net.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Server_10 {
    private static final AtomicInteger clientCount = new AtomicInteger(0);

    public static void main(String[] args) {
        try {
            InetAddress local = InetAddress.getLocalHost();
            System.out.println("  Host Name : " + local.getHostName());
            
        } catch (UnknownHostException e) {
            System.out.println("  Unable to resolve local host info.");
        }

        try (ServerSocket serverSocket = new ServerSocket()) {
            serverSocket.setReuseAddress(false);
            serverSocket.bind(new InetSocketAddress(5000));
            System.out.println("  Server started on port 5000. Waiting for clients...");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                int id = clientCount.incrementAndGet();
                new Thread(() -> handleClient(clientSocket, id)).start();
            }
        } catch (BindException e) {
            System.out.println("  Error: Port 5000 is already in use.");
        } catch (IOException e) {
            System.out.println("  Server error: " + e.getMessage());
        }
    }

    private static void handleClient(Socket clientSocket, int clientId) {
        System.out.println("  Client-" + clientId + " Connected (" + clientSocket.getInetAddress().getHostAddress() + ")");
        try (Socket socket = clientSocket;
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

            String msg = in.readLine();
            if (msg == null || msg.isEmpty()) {
                System.out.println("  Received from Client-" + clientId + ": (blank)");
            } else {
                System.out.println("  Received from Client-" + clientId + ": " + msg);
            }
            out.println("  Reply: Welcome Client-" + clientId);
        } catch (IOException e) {
            System.out.println("  Client-" + clientId + " session error: " + e.getMessage());
        }
        System.out.println("  Server: Client-" + clientId + " Connection Closed");
        System.out.println("  +==================================+");
        System.out.printf("  | %-32s |\n", "Name: Kamalesh S");
        System.out.printf("  | %-32s |\n", "Reg no: 2117250020182");
        System.out.println("  +==================================+");
    }
}
