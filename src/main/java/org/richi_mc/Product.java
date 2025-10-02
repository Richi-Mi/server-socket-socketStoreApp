package org.richi_mc;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.util.ArrayList;
import java.util.List;

public class Product {

    private String name;
    private String description;
    private float price;
    private int stock;

    private int quantity;

    public int getStock() {
        return stock;
    }


    public String getName() {
        return name;
    }


    public String getDescription() {
        return description;
    }


    public float getPrice() {
        return price;
    }

    public int getQuantity() { return  quantity; }

    public void setQuantity(int quantity) { this.quantity = quantity; }

    public Product(String name, String description, float price,  int stock) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
    }

    public static List<Product> fromJson(String json) {
        List<Product> products = new ArrayList<>();
        JSONParser parser = new JSONParser();
        try {
            JSONArray jsonArray = (JSONArray) parser.parse(json);
            for (Object obj : jsonArray) {
                JSONObject item = (JSONObject) obj;

                Product product = new Product(
                  item.get("name").toString(),
                  item.get("description").toString(),
                  Float.parseFloat(item.get("price").toString()),
                  Integer.parseInt(item.get("stock").toString())
                );
                product.setQuantity(Integer.parseInt(item.get("quantity").toString()));

                products.add(product);
            }
            return products;
        } catch (ParseException e) {
            System.out.println("Error parsing JSON: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
    public static JSONArray toJson(List<Product> products) {
        JSONArray jsonArray = new JSONArray();
        products.forEach( product -> {

            JSONObject producto = new JSONObject();

            producto.put("stock",   product.getStock());
            producto.put("name",    product.getName());
            producto.put("price",   product.getPrice());
            producto.put("description", product.getDescription());

            jsonArray.add(producto);

        });
        return jsonArray;
    }
}
