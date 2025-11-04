package lk.ijse.javaFX;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class ChatServer {
    public static void main(String[] args) throws IOException {
        try (ServerSocket serverSocket = new ServerSocket(8070)) {
            System.out.println("Server started. Waiting for client...");

            Socket socket = serverSocket.accept();
            System.out.println("Client connected!");

            DataInputStream input = new DataInputStream(socket.getInputStream());
            DataOutputStream output = new DataOutputStream(socket.getOutputStream());

            Scanner scanner = new Scanner(System.in);


            Thread readThread = new Thread(() -> {
                try {
                    while (true) {
                        String msgFromClient = input.readUTF();
                        System.out.println("Client: " + msgFromClient);
                    }
                } catch (IOException e) {
                    System.out.println("Client disconnected.");
                }
            });

            readThread.start();

            while (true) {
                System.out.print("Server: ");
                String msg = scanner.nextLine();
                output.writeUTF(msg);
                output.flush();
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
