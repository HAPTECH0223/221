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
import java.util.Optional;
import java.util.stream.Collectors;

@WebServlet("/customer/update")
public class CustomerUpdateServlet extends HttpServlet {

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

        // If an ID parameter is provided, load that customer
        String idParam = request.getParameter("id");
        if (idParam != null && !idParam.isBlank()) {
            try {
                int id = Integer.parseInt(idParam);
                Optional<Customer> customerOpt = customerDAO.get(id);

                if (customerOpt.isPresent()) {
                    request.setAttribute("selectedCustomer", customerOpt.get());
                    request.setAttribute("selectedId", id);
                } else {
                    request.setAttribute("selectedId", id);
                }
            } catch (NumberFormatException ignored) {
                // Invalid ID format - just show empty form
            }
        }

        // Forward to JSP
        RequestDispatcher rd = request.getRequestDispatcher("/customer_update.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        // Extract form parameters
        int id = Integer.parseInt(request.getParameter("id"));
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String email = request.getParameter("email");

        // Create customer object with updated values
        Customer customer = new Customer(id, firstName, lastName, email);

        // Update in database
        customerDAO.update(customer);

        // Redirect back to customer list
        response.sendRedirect(request.getContextPath() + "/customers");
    }
}
