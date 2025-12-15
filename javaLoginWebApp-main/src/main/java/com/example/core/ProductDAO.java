package com.example.core;

import com.example.core.DB;
import com.example.entity.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    /* -------------------------------------------------
       Ensure table exists (safe for class project)
       ------------------------------------------------- */
    public void ensureTable() {
        String sql =
                "CREATE TABLE product (" +
                        "product_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY, " +
                        "product_name VARCHAR(100), " +
                        "product_description VARCHAR(255), " +
                        "product_color VARCHAR(50), " +
                        "product_size VARCHAR(20), " +
                        "product_price DOUBLE" +
                        ")";

        try (Connection c = DB.getConnection();
             Statement s = c.createStatement()) {

            s.executeUpdate(sql);

        } catch (SQLException e) {
            // Table already exists → ignore
        }
    }

    /* -------------------------------------------------
       CREATE
       ------------------------------------------------- */
    public void save(Product p) {
        ensureTable();

        String sql =
                "INSERT INTO product " +
                        "(product_name, product_description, product_color, product_size, product_price) " +
                        "VALUES (?, ?, ?, ?, ?)";

        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, p.getName());
            ps.setString(2, p.getDescription());
            ps.setString(3, p.getColor());
            ps.setString(4, p.getSize());
            ps.setDouble(5, p.getPrice());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /* -------------------------------------------------
       READ ALL
       ------------------------------------------------- */
    public List<Product> getAll() {
        ensureTable();
        List<Product> list = new ArrayList<>();

        String sql = "SELECT * FROM product ORDER BY product_id";

        try (Connection c = DB.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Product(
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getString("product_description"),
                        rs.getString("product_color"),
                        rs.getString("product_size"),
                        rs.getDouble("product_price")
                ));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return list;
    }

    /* -------------------------------------------------
       READ BY ID (for Update)
       ------------------------------------------------- */
    public Product getById(int id) {
        ensureTable();

        String sql = "SELECT * FROM product WHERE product_id=?";

        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Product(
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getString("product_description"),
                        rs.getString("product_color"),
                        rs.getString("product_size"),
                        rs.getDouble("product_price")
                );
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    /* -------------------------------------------------
       GET ALL PRODUCT IDs (for dropdowns)
       ------------------------------------------------- */
    public List<Integer> getAllIds() {
        ensureTable();
        List<Integer> ids = new ArrayList<>();

        String sql = "SELECT product_id FROM product ORDER BY product_id";

        try (Connection c = DB.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery(sql)) {

            while (rs.next()) {
                ids.add(rs.getInt("product_id"));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return ids;
    }

    /* -------------------------------------------------
       UPDATE
       ------------------------------------------------- */
    public void update(Product p) {
        String sql =
                "UPDATE product SET product_name=?, product_description=?, " +
                        "product_color=?, product_size=?, product_price=? " +
                        "WHERE product_id=?";

        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, p.getName());
            ps.setString(2, p.getDescription());
            ps.setString(3, p.getColor());
            ps.setString(4, p.getSize());
            ps.setDouble(5, p.getPrice());
            ps.setInt(6, p.getProductId());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /* -------------------------------------------------
       DELETE
       ------------------------------------------------- */
    public void delete(int id) {
        String sql = "DELETE FROM product WHERE product_id=?";

        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
