package com.feria.servlets;

import com.feria.db.ConexionDB;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/actualizar")
public class Actualizar extends HttpServlet {

    protected void doPost(HttpServletRequest req,
    HttpServletResponse res)
    throws IOException{

        int id = Integer.parseInt(req.getParameter("id"));

        String nombre = req.getParameter("nombre");

        double precio = Double.parseDouble(
            req.getParameter("precio")
        );

        String imagen = req.getParameter("imagen");

        try{

            Connection con = ConexionDB.conectar();

            PreparedStatement ps = con.prepareStatement(
            "UPDATE productos SET nombre=?, precio=?, imagen=? WHERE id=?"
            );

            ps.setString(1, nombre);
            ps.setDouble(2, precio);
            ps.setString(3, imagen);
            ps.setInt(4, id);

            ps.executeUpdate();

        }catch(Exception e){
            System.out.println(e);
        }

        res.sendRedirect("listar");
    }
}