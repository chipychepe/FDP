package com.feria.servlets;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/vaciarCarrito")
public class VaciarCarrito extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        HttpSession session = req.getSession();
        session.removeAttribute("carrito");

        res.sendRedirect("vistas/carrito.jsp");
    }
}