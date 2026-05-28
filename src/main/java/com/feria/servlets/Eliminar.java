package com.feria.servlets;

import com.feria.db.ConexionDB;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/eliminar")
public class Eliminar extends HttpServlet {

    protected void doGet(HttpServletRequest req,
    HttpServletResponse res)
    throws IOException{

        int id = Integer.parseInt(
            req.getParameter("id")
        );

        try{

            Connection con = ConexionDB.conectar();

            PreparedStatement ps = con.prepareStatement(
            "DELETE FROM productos WHERE id=?"
            );

            ps.setInt(1, id);

            ps.executeUpdate();

        }catch(Exception e){
            System.out.println(e);
        }

        res.sendRedirect("listar");
    }
}