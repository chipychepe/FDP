package com.feria.servlets;

import com.feria.db.ConexionDB;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/agregar")
public class Agregar extends HttpServlet {

    protected void doPost(HttpServletRequest req,
    HttpServletResponse res)
    throws IOException{

        String nombre = req.getParameter("nombre");

        double precio = Double.parseDouble(
            req.getParameter("precio")
        );

        String imagen = req.getParameter("imagen");

        try{

            Connection con = ConexionDB.conectar();

            PreparedStatement ps = con.prepareStatement(
            "INSERT INTO productos(nombre,precio,imagen) VALUES(?,?,?)"
            );

            ps.setString(1, nombre);
            ps.setDouble(2, precio);
            ps.setString(3, imagen);

            ps.executeUpdate();

        }catch(Exception e){
            System.out.println(e);
        }

        res.sendRedirect("listar");
    }
}