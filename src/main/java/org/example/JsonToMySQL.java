package org.example;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.FileReader;
import java.io.IOException;
import java.sql.*;

class User{
    private final String email;
    private final String name;
    private final String password;

    public User(String email, String name, String password) {
        this.email = email;
        this.name = name;
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }
}

class JsonReader {
    public static JsonArray readJsonFromFile(String filePath) throws IOException {
        try (FileReader reader = new FileReader(filePath)) {
            return JsonParser.parseReader(reader).getAsJsonArray();
        }
    }

    public static User parseUser(JsonElement element) {
        JsonObject userObj = element.getAsJsonObject();
        String email = userObj.get("email").getAsString();
        String name = userObj.get("name").getAsString();
        String password = userObj.get("password").getAsString();
        return new User(email, name, password);
    }
}

class DatabaseHandler {
    private final Connection connection;

    public DatabaseHandler(String url, String user, String password) throws SQLException {
        this.connection = DriverManager.getConnection(url, user, password);
    }

    public void insertUsers(JsonArray usersData) throws SQLException {
        String query = "INSERT INTO users (email, name, password) VALUES (?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE name = VALUES(name), password = VALUES(password)";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            for (JsonElement element : usersData) {
                User user = JsonReader.parseUser(element);
                stmt.setString(1, user.getEmail());
                stmt.setString(2, user.getName());
                stmt.setString(3, user.getPassword());
                stmt.addBatch();
            }
            stmt.executeBatch();
        }
    }

    public void close() throws SQLException {
        if (connection != null) {
            connection.close();
        }
    }
}

public class JsonToMySQL{
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/moto_shop";
        String user = "root";
        String password = "12022006";
        String filePath = "C:/Учеба/ООПиП/Курсач/data.json";

        try {
            JsonArray usersData = JsonReader.readJsonFromFile(filePath);

            DatabaseHandler dbHandler = new DatabaseHandler(url, user, password);
            try {
                dbHandler.insertUsers(usersData);
                System.out.println("Данные успешно обработаны.");
            } finally {
                dbHandler.close();
            }
        } catch (IOException e) {
            System.err.println("Ошибка чтения JSON файла.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Ошибка взаимодействия с базой данных.");
            e.printStackTrace();
        }
    }
}
