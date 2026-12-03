
package LabExp;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("  Enter host (press Enter for localhost): ");
        String host = sc.nextLine().trim();
        if (host.isEmpty()) {
            host = "localhost";
        }

        System.out.print("  Enter message to send: ");
        String message = sc.nextLine();

        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(host, 5000), 3000);
            try (PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                 BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

                System.out.println("  Client: Connected Successfully");
                out.println(message);
                String reply = in.readLine();
                if (reply != null) {
                    System.out.println("  Client: " + reply);
                }
            }
            System.out.println("  Client: Socket Closed");
        } catch (UnknownHostException e) {
            System.out.println("  Error: Unreachable or invalid host name.");
        } catch (ConnectException e) {
            System.out.println("  Unable to connect to the server.");
        } catch (SocketTimeoutException e) {
            System.out.println("  Error: Connection timed out (unreachable host).");
        } catch (IOException e) {
            System.out.println("  Communication error: " + e.getMessage());
        } finally {
            sc.close();
            System.out.println("  +==================================+");
            System.out.printf("  | %-32s |\n", "Name: Kamalesh S");
            System.out.printf("  | %-32s |\n", "Reg no: 2117250020182");
            System.out.println("  +==================================+");
        }
    }
}

