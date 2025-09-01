package org.example.ayajavatec;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.example.ayajavatec.Objects.Product;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;

public class DB {
    private static final String jdbcUrl = "jdbc:mysql://localhost:3306/aya_db";
    private static final String username = "root";
    private static final String password = "rootroot";

    private static OkHttpClient client = new OkHttpClient();

    public static void updateProduct(Product product) {
        JSONObject json = new JSONObject();
        json.put("productId", product.getProductId());
        json.put("productName", product.getProductName());
        json.put("productPrice", product.getProductPrice());
        json.put("productQuantity", product.getProductQuantity());
        json.put("productImage", product.getProductImage());
        json.put("productDescription", product.getProductDescription());
        json.put("productCategory", product.getProductCategory());

        RequestBody body = RequestBody.create(json.toString(),
                okhttp3.MediaType.parse("application/json"));

        Request request = new Request.Builder()
                .url("http://localhost:8080/api/v1/products/"+ product.getProductId())
                .put(body)
                .build();

        try (okhttp3.Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) throw new IOException("Unexpected code " + response);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static boolean insertUser(String email, String password, String firstName, String
            lastName, String address, String phone) {
        JSONObject json = new JSONObject();
        json.put("userEmail", email);
        json.put("userPassword", password);
        json.put("userFirst", firstName);
        json.put("userLast", lastName);
        json.put("userAddress", address);
        json.put("userPhone", phone);

        RequestBody body = RequestBody.create(json.toString(),
                okhttp3.MediaType.parse("application/json"));

        Request request = new Request.Builder()
                .url("http://localhost:8080/api/v1/users")
                .post(body)
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) throw new IOException("Unexpected code " + response);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }

    }

    public static boolean validate(String email, String password) {
        JSONObject json = new JSONObject();
        json.put("userEmail", email);
        json.put("userPassword", password);

        RequestBody body = RequestBody.create(json.toString(),
                okhttp3.MediaType.parse("application/json"));

        Request request = new Request.Builder()
                .url("http://localhost:8080/api/v1/users/login")
                .post(body)
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) throw new IOException("Unexpected code " + response);
            return Boolean.parseBoolean(response.body().string());
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static UserData getUserData(String email, String password) {
        JSONObject json = new JSONObject();
        json.put("userEmail", email);
        json.put("userPassword", password);

        RequestBody body = RequestBody.create(json.toString(),
                okhttp3.MediaType.parse("application/json"));

        Request request = new Request.Builder()
                .url("http://localhost:8080/api/v1/users/getInfo")
                .post(body)
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) throw new IOException("Unexpected code " + response);
            String responseBody = response.body().string();
            JSONObject jsonObject = new JSONObject(responseBody);
            return new UserData(jsonObject.getInt("userId"), jsonObject.getString("userEmail"),
                    jsonObject.getString("userPassword"), jsonObject.getString("userFirst"),
                    jsonObject.getString("userLast"), jsonObject.getString("userAddress"),
                    jsonObject.getString("userPhone"));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static ArrayList<Product> getItems(String category) {
        Request request = new Request.Builder()
                .url("http://localhost:8080/api/v1/products")
                .get()
                .build();

        ArrayList<Product> products = new ArrayList<>();
        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) throw new IOException("Unexpected code " + response);
            String responseBody = response.body().string();
            System.out.println("Response Body: " + responseBody);

            JSONArray jsonArray = new JSONArray(responseBody);  // Directly create JSONArray from the response body

            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject product = jsonArray.getJSONObject(i);
                products.add(new Product(
                        product.getInt("productId"),
                        product.getString("productName"),
                        product.getString("productCategory"),
                        product.getInt("productQuantity"),
                        product.getDouble("productPrice"),
                        product.getString("productDescription"),
                        product.getString("productImage")
                ));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return products;


    }


}
