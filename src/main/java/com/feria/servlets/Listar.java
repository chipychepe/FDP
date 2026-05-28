package com.feria.servlets;

import com.feria.db.ConexionDB;
import com.feria.mod.Producto;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;

@WebServlet("/listar")
public class Listar extends HttpServlet {

    protected void doGet(HttpServletRequest req,
    HttpServletResponse res)
    throws ServletException, IOException{

        ArrayList<Producto> lista = new ArrayList<>();

        try{

            Connection con = ConexionDB.conectar();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT * FROM productos"
            );

            while(rs.next()){

                Producto p = new Producto(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getDouble("precio"),
                    rs.getString("imagen")
                );

                lista.add(p);
            }

        }catch(Exception e){
            System.out.println(e);
        }

        req.setAttribute("lista", lista);

        RequestDispatcher rd =
        req.getRequestDispatcher("vistas/productos.jsp");

        rd.forward(req, res);
    }
}