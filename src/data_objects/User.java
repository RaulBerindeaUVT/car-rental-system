package data_objects;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import managers.*;
import utils.*;

public class User {

    public int id;
    public String name;
    public String email;
    public String password;
    public int role;

    public User(int id, String name, String email, String password, int role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public static void loadUsers(UserManager um) {
        try (Connection conn = Db.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("SELECT * from user");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                User u = getDbUser(rs);
                um.users.add(u);
            }
        } catch (SQLException e) {
            System.out.println("DB not available. Will not continue!");
        }


    }

    private static User getDbUser(ResultSet dbUser) {
        try {
            return new User(
                    dbUser.getInt("id"),
                    dbUser.getString("name"),
                    dbUser.getString("email"),
                    dbUser.getString("password"),
                    dbUser.getInt("role")
            );
        } catch (Exception e) {
            return null;
        }
    }
}