package com.example.entity;

import com.example.core.DB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CustomerDAO implements DAO<Customer> {

    /* -------------------------------------------------
       Ensure table exists (safe for class project)
       ------------------------------------------------- */
    public void ensureTable() {
        String sql =
                "CREATE TABLE HD_Customer (" +
                        "Customer_ID INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY, " +
                        "Customer_First_Name VARCHAR(100), " +
                        "Customer_Last_Name VARCHAR(100), " +
                        "Customer_Email VARCHAR(150)" +
                        ")";

        try (Connection c = DB.getConnection();
             Statement s = c.createStatement()) {

            s.executeUpdate(sql);

        } catch (SQLException e) {
            // Table already exists → ignore
        }
    }

    @Override
    public Optional<Customer> get(int id) {
        ensureTable();

        String sql = "SELECT * FROM HD_Customer WHERE Customer_ID=?";

        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Customer customer = new Customer(
                        rs.getInt("Customer_ID"),
                        rs.getString("Customer_First_Name"),
                        rs.getString("Customer_Last_Name"),
                        rs.getString("email")
                );
                return Optional.of(customer);
            }

            return Optional.empty();

        } catch (SQLException ex) {
            System.err.println(ex.toString());
            return Optional.empty();
        }
    }

    @Override
    public List<Customer> getAll() {
        ensureTable();
        List<Customer> customers = new ArrayList<>();

        String sql = "SELECT * FROM HD_Customer";

        try (Connection c = DB.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery(sql)) {

            while (rs.next()) {
                customers.add(new Customer(
                        rs.getInt("Customer_ID"),
                        rs.getString("Customer_First_Name"),
                        rs.getString("Customer_Last_Name"),
                        rs.getString("email")
                ));
            }

        } catch (SQLException ex) {
            System.err.println(ex.toString());
        }

        return customers;
    }

    // ✅ INSERT — NO ID, DERBY HANDLES IT
    @Override
    public void insert(Customer customer) {
        ensureTable();

        String sql =
                "INSERT INTO HD_Customer " +
                        "(Customer_First_Name, Customer_Last_Name, email) " +
                        "VALUES (?, ?, ?)";

        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, customer.getFirstName());
            ps.setString(2, customer.getLastName());
            ps.setString(3, customer.getEmail());

            ps.executeUpdate();

        } catch (SQLException ex) {
            System.err.println(ex.toString());
        }
    }

    @Override
    public void update(Customer customer) {
        ensureTable();

        String sql =
                "UPDATE HD_Customer SET " +
                        "Customer_First_Name=?, Customer_Last_Name=?, Customer_Email=? " +
                        "WHERE Customer_ID=?";

        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, customer.getFirstName());
            ps.setString(2, customer.getLastName());
            ps.setString(3, customer.getEmail());
            ps.setInt(4, customer.getID());

            ps.executeUpdate();

        } catch (SQLException ex) {
            System.err.println(ex.toString());
        }
    }

    @Override
    public void delete(Customer customer) {
        ensureTable();

        String sql = "DELETE FROM HD_Customer WHERE Customer_ID=?";

        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, customer.getID());
            ps.executeUpdate();

        } catch (SQLException ex) {
            System.err.println(ex.toString());
        }
    }
    @Override
    public List<String> getColumnNames() {
        ensureTable();
        List<String> headers = new ArrayList<>();

        String sql = "SELECT * FROM HD_Customer WHERE Customer_ID = -1";

        try (Connection c = DB.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery(sql)) {

            ResultSetMetaData meta = rs.getMetaData();

            for (int i = 1; i <= meta.getColumnCount(); i++) {
                headers.add(meta.getColumnLabel(i));
            }

        } catch (SQLException ex) {
            System.err.println(ex.toString());
        }

        return headers;
    }

}
