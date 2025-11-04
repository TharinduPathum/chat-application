package lk.ijse.javaFX.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Scanner;

public class ClientController  implements Initializable {

    @FXML
    private Label labelStatus;

    @FXML
    private TextArea txtArea;

    @FXML
    private TextField txtMessage;

    @FXML
    private TextField txtUserName;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            Socket socket = new Socket("localhost", 8070);
            System.out.println("Connected to server.");

            DataOutputStream output = new DataOutputStream(socket.getOutputStream());
            DataInputStream input = new DataInputStream(socket.getInputStream());
            Scanner scanner = new Scanner(System.in);

            Thread readThread = new Thread(() -> {
                try {
                    while (true) {
                        String msgFromServer = input.readUTF();
                        System.out.println("Server: " + msgFromServer);
                    }
                } catch (IOException e) {
                    System.out.println("Server disconnected.");
                }
            });
            readThread.start();

            while (true) {
                System.out.print("Client: ");
                String msg = scanner.nextLine();
                output.writeUTF(msg);
                output.flush();
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    @FXML
    void btnSendOnAction(ActionEvent event) {
      txtMessage.setText(txtArea.getText());
      txtUserName.setText(txtUserName.getText());

    }

    @FXML
    void btnConnectOnAction(ActionEvent event) {
        labelStatus.setText("Connected");


    }

    @FXML
    void btnDisconnectOnAction(ActionEvent event) {
        labelStatus.setText("Disconnected");
        txtArea.clear();

    }
}
