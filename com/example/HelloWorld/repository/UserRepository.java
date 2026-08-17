package com.example.HelloWorld.repository;

import com.example.HelloWorld.model.UserStatus;
import org.springframework.stereotype.Repository;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;
import com.example.HelloWorld.model.User;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

@Repository
public class UserRepository {
    private static final String url = "jdbc:postgresql://localhost:5432/spring";
    private static final String user = "lovanjatovo";
    private static final String password = "jaune";

    public static List<User> allUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users";
        try (Connection connection = DriverManager.getConnection(url, user, password);
             Statement statement = connection.createStatement();  // select irery ihany no ataon'ny executeQuery
             ResultSet rs = statement.executeQuery(sql)) {
            while(rs.next()){
                var u = new User();
            u.setId(rs.getInt("id"));
            u.setFirstName(rs.getString("firstname"));
            u.setLastName(rs.getString("lastname"));
            u.setUserName(rs.getString("username"));
            u.setEmail(rs.getString("email"));
            // rs.getString(UserStatus.ACTIVE.toString());

            users.add(u);
            }
        } catch (SQLException err) {
        err.getSQLState();
        }
        return users;
    }

    public static boolean addUser(){
        String sql = "INSERT INTO users () VALUES ()";
        public Connection getConnection(){
        try{
            Connection connection;
            return DriverManager.getConnection(
            "jdbc:postgresql://localhost:5432/spring"
            ,"lovanjatovo","jaune");
        }catch(SQLException e){
        System.out.println("Error with the connection " + e);
    }
    }
}

