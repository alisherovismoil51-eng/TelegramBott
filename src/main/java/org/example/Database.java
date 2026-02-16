package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {

    String url = "jdbc:postgresql://localhost:5432/sinf9b";
    String username = "postgres";
    String password = "root";

    public void create(Users users) {
        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();
            String query = "insert into users(chatid , firstname , lastname , username) values(" +
                    users.getChatid() + ",'"
                    + users.getFirstname() + "','"
                    + users.getLastname() + "','"
                    + users.getUsername() + "');";

            statement.execute(query);
            System.out.println("saqlandi");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
