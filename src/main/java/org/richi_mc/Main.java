package org.richi_mc;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.richi_mc.data.PostgresDataSource;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;
import java.util.Scanner;

// Before.
// ifconfig | grep "inet" para saber nuestra IP.
// Configurarla en android studio SocketClient, y correr el server -> app

public class Main {

    public static void main(String[] args) {

        try {

            ServerSocket serverSocket = new ServerSocket(8090);
            System.out.println("Server running on " + serverSocket.getInetAddress());

            do {
                PostgresDataSource ds   = new PostgresDataSource();

                Socket client = serverSocket.accept();
                System.out.println("Conexión aceptada desde " + client.getInetAddress());

                PrintWriter pw  = new PrintWriter(new OutputStreamWriter(client.getOutputStream()));
                Scanner scanner = new Scanner(new InputStreamReader(client.getInputStream()));

                JSONArray jsonArray = Product.toJson( ds.getProducts() );

                pw.println(jsonArray.toJSONString());
                pw.flush();

                String data = scanner.nextLine();
                List<Product> products = Product.fromJson(data);

                ds.updateProducts(products);
                ds.disconnect();
            } while (true);

        } catch (IOException e) {
            System.out.println("IOException:  " + e.getMessage());
        }
    }
}