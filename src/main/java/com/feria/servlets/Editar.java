package com.feria.servlets;

import com.feria.db.ConexionDB;
import com.feria.mod.Producto;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;

@WebServlet("/editar")
public class Editar extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));

        try {
            Connection con = ConexionDB.conectar();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM productos WHERE id=?");
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Producto p = new Producto(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getDouble("precio"),
                    rs.getString("imagen")
                );

                req.setAttribute("producto", p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        req.getRequestDispatcher("/vistas/editar.jsp").forward(req, res);
    }
}