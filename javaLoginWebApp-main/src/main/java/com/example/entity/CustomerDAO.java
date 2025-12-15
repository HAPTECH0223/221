package com.example.entity;

import com.example.core.DB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CustomerDAO implements DAO<Customer> {

    @Override
    public Optional<Customer> get(int id) {
        DB db = DB.getInstance();

        try {
            String sql = "SELECT * FROM HD_Customer WHERE Customer_ID=?";
            PreparedStatement stmt = db.getPreparedStatement(sql);
            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();
            Customer customer = null;

            if (rs.next()) {
                customer = new Customer(
                        rs.getInt("Customer_ID"),
                        rs.getString("Customer_First_Name"),
                        rs.getString("Customer_Last_Name"),
                        rs.getString("Customer_Email")
                );
            }

            rs.close();
            stmt.close();
            return Optional.ofNullable(customer);

        } catch (SQLException ex) {
            System.err.println(ex.toString());
            return Optional.empty();
        }
    }

    @Override
    public List<Customer> getAll() {
        DB db = DB.getInstance();
        List<Customer> customers = new ArrayList<>();

        try {
            String sql = "SELECT * FROM HD_Customer";
            ResultSet rs = db.executeQuery(sql);

            while (rs.next()) {
                customers.add(new Customer(
                        rs.getInt("Customer_ID"),
                        rs.getString("Customer_First_Name"),
                        rs.getString("Customer_Last_Name"),
                        rs.getString("Customer_Email")
                ));
            }

            rs.close();
            return customers;

        } catch (SQLException ex) {
            System.err.println(ex.toString());
            return customers;
        }
    }

    // ✅ INSERT — NO ID, DERBY HANDLES IT
    @Override
    public void insert(Customer customer) {
        DB db = DB.getInstance();

        try {
            String sql =
                    "INSERT INTO HD_Customer " +
                            "(Customer_First_Name, Customer_Last_Name, Customer_Email) " +
                            "VALUES (?, ?, ?)";

            PreparedStatement stmt = db.getPreparedStatement(sql);
            stmt.setString(1, customer.getFirstName());
            stmt.setString(2, customer.getLastName());
            stmt.setString(3, customer.getEmail());

            stmt.executeUpdate();
            stmt.close();

        } catch (SQLException ex) {
            System.err.println(ex.toString());
        }
    }

    @Override
    public void update(Customer customer) {
        DB db = DB.getInstance();

        try {
            String sql =
                    "UPDATE HD_Customer SET " +
                            "Customer_First_Name=?, Customer_Last_Name=?, Customer_Email=? " +
                            "WHERE Customer_ID=?";

            PreparedStatement stmt = db.getPreparedStatement(sql);
            stmt.setString(1, customer.getFirstName());
            stmt.setString(2, customer.getLastName());
            stmt.setString(3, customer.getEmail());
            stmt.setInt(4, customer.getID());

            stmt.executeUpdate();
            stmt.close();

        } catch (SQLException ex) {
            System.err.println(ex.toString());
        }
    }

    @Override
    public void delete(Customer customer) {
        DB db = DB.getInstance();

        try {
            String sql = "DELETE FROM HD_Customer WHERE Customer_ID=?";
            PreparedStatement stmt = db.getPreparedStatement(sql);
            stmt.setInt(1, customer.getID());

            stmt.executeUpdate();
            stmt.close();

        } catch (SQLException ex) {
            System.err.println(ex.toString());
        }
    }
    @Override
    public List<String> getColumnNames() {
        DB db = DB.getInstance();
        List<String> headers = new ArrayList<>();

        try {
            String sql = "SELECT * FROM HD_Customer WHERE Customer_ID = -1";
            ResultSet rs = db.executeQuery(sql);
            ResultSetMetaData meta = rs.getMetaData();

            for (int i = 1; i <= meta.getColumnCount(); i++) {
                headers.add(meta.getColumnLabel(i));
            }

            rs.close();
        } catch (SQLException ex) {
            System.err.println(ex.toString());
        }

        return headers;
    }

}
