package com.example.servlet;

import com.example.core.ProductDAO;
import com.example.entity.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/product/update")
public class ProductUpdateServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        ProductDAO dao = new ProductDAO();

        // populate dropdown with product IDs
        req.setAttribute("productIds", dao.getAllIds());

        String idParam = req.getParameter("id");
        if (idParam != null && !idParam.isBlank()) {
            try {
                int id = Integer.parseInt(idParam);
                Product p = dao.getById(id);
                req.setAttribute("selectedProduct", p);
                req.setAttribute("selectedId", id);
            } catch (NumberFormatException ignored) {
            }
        }

        req.getRequestDispatcher("/product_update.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        Product p = new Product();

        p.setProductId(Integer.parseInt(req.getParameter("id")));
        p.setName(req.getParameter("name"));
        p.setDescription(req.getParameter("description"));
        p.setColor(req.getParameter("color"));
        p.setSize(req.getParameter("size"));
        p.setPrice(Double.parseDouble(req.getParameter("price")));

        new ProductDAO().update(p);

        resp.sendRedirect(req.getContextPath() + "/product/read");
    }
}
