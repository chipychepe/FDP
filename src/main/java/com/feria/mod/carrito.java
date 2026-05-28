package com.feria.mod;

import com.feria.db.ConexionDB;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;

@WebServlet("/carrito")
public class carrito extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int id =
        Integer.parseInt(req.getParameter("id"));

        HttpSession session =
        req.getSession();

        ArrayList<Producto> carrito =
        (ArrayList<Producto>)
        session.getAttribute("carrito");

        if(carrito == null){
            carrito = new ArrayList<>();
        }

        boolean existe = false;

        for(Producto p : carrito){

            if(p.getId() == id){

                p.setCantidad(
                p.getCantidad() + 1);

                existe = true;

                break;
            }
        }

        if(!existe){

            try{

                Connection con =
                ConexionDB.conectar();

                PreparedStatement ps =
                con.prepareStatement(
                "SELECT * FROM productos WHERE id=?");

                ps.setInt(1, id);

                ResultSet rs =
                ps.executeQuery();

                if(rs.next()){

                    Producto p =
                    new Producto(

                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDouble("precio"),
                        rs.getString("imagen")

                    );

                    carrito.add(p);
                }

            }catch(Exception e){
                e.printStackTrace();
            }
        }

        session.setAttribute("carrito", carrito);

        res.sendRedirect("listar");
    }
}