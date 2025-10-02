package org.richi_mc.data;

import org.richi_mc.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class PostgresDataSource {

    private static final String DB_URL = "jdbc:postgresql://localhost/db_socket_store";
    private static final String DB_USER = "richi_mc";
    private static final String DB_PASSWORD = "richi_mc";

    private final Statement stmt;
    private final Connection con;

    public PostgresDataSource() {

        try {

            Properties props = new Properties();
            props.setProperty("user", DB_USER);
            props.setProperty("password", DB_PASSWORD);

            con = DriverManager.getConnection(DB_URL, props);
            stmt = con.createStatement();

        } catch (SQLException e) {
            System.out.println("Error connecting to database");
            throw new RuntimeException(e);
        }
    }


    public List<Product> getProducts() {
        List<Product> products = new ArrayList<>();
        try {
            ResultSet result = stmt.executeQuery("SELECT nombre, descripcion, precio, cantidad FROM producto;");
            while (result.next()) {

                String name = result.getString("nombre");
                String desc = result.getString("descripcion");
                float price = result.getFloat("precio");
                int stock = result.getInt("cantidad");

                Product product = new Product(name, desc, price, stock);
                products.add(product);
            }
            return products;
        } catch (SQLException e) {
            System.out.println("Error obteniendo datos");
            throw new RuntimeException(e);
        }

    }

    public void updateProducts(List<Product> products) {
        products.forEach(product -> {
            int newQuantity = product.getStock() - product.getQuantity();
            try {
                stmt.execute("UPDATE producto set cantidad = " + newQuantity + " WHERE nombre='" + product.getName() + "';");
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });

    }

    public void disconnect() {
        try {
            stmt.close();
            con.close();
        } catch (SQLException e) {
            System.out.println("Error closing database");
            throw new RuntimeException(e);
        }
    }
}
