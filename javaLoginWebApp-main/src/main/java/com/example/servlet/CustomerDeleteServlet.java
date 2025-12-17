package com.example.servlet;

import com.example.entity.Customer;
import com.example.entity.CustomerDAO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/deleteCustomer")
public class CustomerDeleteServlet extends HttpServlet {

    private CustomerDAO customerDAO;

    @Override
    public void init() throws ServletException {
        customerDAO = new CustomerDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Get all customers and extract IDs for dropdown
        List<Customer> customers = customerDAO.getAll();
        List<Integer> customerIds = customers.stream()
                .map(Customer::getID)
                .collect(Collectors.toList());

        request.setAttribute("customerIds", customerIds);

        // Forward to JSP
        RequestDispatcher rd = request.getRequestDispatcher("/customer_delete.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        // Extract customer ID
        int id = Integer.parseInt(request.getParameter("id"));

        // Create customer object with ID (delete method only uses ID)
        Customer customer = new Customer(id, "", "", "");

        // Delete from database
        customerDAO.delete(customer);

        // Redirect back to customer list
        response.sendRedirect(request.getContextPath() + "/customers");
    }
}
