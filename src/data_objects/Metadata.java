package data_objects;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import utils.*;

public class Metadata {
    public static ArrayList<CarCategory> carCategories = new ArrayList<>();

    public static void load() {
        try (Connection conn = Db.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM carCategory");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                CarCategory c = getDbCarCategory(rs);
                if (c != null) {
                    carCategories.add(c);
                }
            }
        } catch (SQLException e) {
            System.out.println("DB not available. Will not continue!");
        }
    }

    private static CarCategory getDbCarCategory(ResultSet dbCarCategory) {
        try {
            return new CarCategory(
                    dbCarCategory.getInt("id"),
                    dbCarCategory.getString("name")
            );
        } catch (Exception e) {
            return null;
        }
    }

    public static CarCategory findCarCategoryByName(String name) {
        for (CarCategory c : carCategories) {
            if (c.name.equalsIgnoreCase(name)) return c;
        }
        return null;
    }
}
