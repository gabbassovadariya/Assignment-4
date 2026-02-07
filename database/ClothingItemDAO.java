package database;

import model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClothingItemDAO {
    private Connection getConnection() throws SQLException {
        return DatabaseConnection.getConnection();
    }
    public void insertClothingItem(ClothingItem item) {
        String sql = "INSERT INTO clothes (brand, color, price, stock, is_winter, size) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, item.getBrand());
            pstmt.setString(2, item.getColor());
            pstmt.setDouble(3, item.getPrice());
            pstmt.setInt(4, item.getStock());

            if (item instanceof Jacket) {
                pstmt.setBoolean(5, ((Jacket) item).isWinter());
                pstmt.setNull(6, Types.VARCHAR);
            } else if (item instanceof Shirt) {
                pstmt.setBoolean(5, false);
                pstmt.setString(6, ((Shirt) item).getSize());
            }
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public List<ClothingItem> getAllItems() {
        List<ClothingItem> items = new ArrayList<>();
        String sql = "SELECT * FROM clothes";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                items.add(mapResultSetToEntity(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return items;
    }


    public List<ClothingItem> searchByName(String name) {
        List<ClothingItem> items = new ArrayList<>();
        String sql = "SELECT * FROM clothes WHERE brand ILIKE ?";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "%" + name + "%"); // Wildcards для частичного совпадения
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                items.add(mapResultSetToEntity(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return items;
    }


    public List<ClothingItem> searchByPriceRange(double min, double max) {
        List<ClothingItem> items = new ArrayList<>();
        String sql = "SELECT * FROM clothes WHERE price BETWEEN ? AND ?";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, min);
            pstmt.setDouble(2, max);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                items.add(mapResultSetToEntity(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return items;
    }


    public boolean updateStock(int id, int newStock) {
        String sql = "UPDATE clothes SET stock = ? WHERE id = ?";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, newStock);
            pstmt.setInt(2, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public boolean deleteItem(int id) {
        String sql = "DELETE FROM clothes WHERE id = ?";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    private ClothingItem mapResultSetToEntity(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String brand = rs.getString("brand");
        String color = rs.getString("color");
        double price = rs.getDouble("price");
        int stock = rs.getInt("stock");
        String size = rs.getString("size");

        if (size != null) {
            return new Shirt(id, brand, color, price, stock, size);
        } else {
            return new Jacket(id, brand, color, price, stock, rs.getBoolean("is_winter"));
        }
    }
}