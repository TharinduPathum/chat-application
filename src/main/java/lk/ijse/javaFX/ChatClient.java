package lk.ijse.javaFX;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.*;
import java.net.Socket;
import java.util.Objects;
import java.util.Scanner;

public class ChatClient extends Application {
    public static void main(String[] args) throws IOException {
      launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        stage.setScene(new Scene(FXMLLoader
                .load(getClass().getResource("view/ChatClient.fxml"))));
        stage.setTitle("Client");
        stage.show();
    }
}





