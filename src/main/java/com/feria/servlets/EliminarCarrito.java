package com.feria.servlets;

import com.feria.mod.Producto;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.ArrayList;

@WebServlet("/eliminarCarrito")
public class EliminarCarrito extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
            throws IOException {

        int id =
        Integer.parseInt(
        req.getParameter("id"));

        HttpSession session =
        req.getSession();

        ArrayList<Producto> carrito =
        (ArrayList<Producto>)
        session.getAttribute("carrito");

        if(carrito != null){

            for(int i = 0; i < carrito.size(); i++){

                Producto p =
                carrito.get(i);

                if(p.getId() == id){

                    if(p.getCantidad() > 1){

                        p.setCantidad(
                        p.getCantidad() - 1);

                    }else{

                        carrito.remove(i);
                    }

                    break;
                }
            }

            session.setAttribute(
            "carrito",
            carrito);
        }

        res.sendRedirect(
        "vistas/carrito.jsp");
    }
}