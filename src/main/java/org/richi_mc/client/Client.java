package org.richi_mc.client;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("127.0.0.1", 8090);

            System.out.println("Connected to " + socket.getInetAddress().getHostName());
            PrintWriter pw  = new PrintWriter(new OutputStreamWriter(socket.getOutputStream()));
            Scanner scanner = new Scanner(new InputStreamReader(socket.getInputStream()));

            System.out.println("Recibiendo productos");
            String productos = scanner.nextLine();

            System.out.println(productos);

            scanner.close();
            pw.close();
            socket.close();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
