<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="com.feria.mod.Producto" %>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Carrito</title>

<link rel="stylesheet"
href="<%= request.getContextPath() %>/estilos/style.css">

</head>

<body>

<!-- NAVBAR -->

<nav>

    <h1>🍔 Feria de Platos</h1>

    <div>

        <a href="<%= request.getContextPath() %>/index.jsp">
            Inicio
        </a>

        <a href="<%= request.getContextPath() %>/listar">
            Productos
        </a>

    </div>

</nav>

<!-- TITULO -->

<h2>
    🛒 Mi Carrito
</h2>

<!-- CONTENEDOR -->

<div class="contenedor-carrito">

<%

ArrayList<Producto> carrito =
(ArrayList<Producto>) session.getAttribute("carrito");

double total = 0;

if(carrito != null && !carrito.isEmpty()){

    for(Producto p : carrito){

        total += p.getPrecio() * p.getCantidad();

%>

<!-- CARD -->

<div class="card-carrito">

    <!-- IMAGEN -->

    <img
    src="<%= p.getImagen() %>"
    alt=""
    width="300"
    height="180"
    style="
    object-fit:cover;
    border-radius:15px;
    display:block;
    margin:auto;
    margin-top:10px;
    ">

    <!-- INFO -->

    <div
    style="
    text-align:center;
    padding:20px;
    ">

        <!-- NOMBRE -->

        <h3
        style="
        color:#d6001c;
        font-size:30px;
        margin-bottom:15px;
        ">

            <%= p.getNombre() %>

        </h3>

        <!-- PRECIO -->

        <p
        style="
        color:#ff9500;
        font-size:22px;
        font-weight:bold;
        line-height:1.7;
        ">

            Cantidad:
            <%= p.getCantidad() %>

            <br><br>

            Total:
            $<%= p.getPrecio() * p.getCantidad() %>

        </p>

        <!-- BOTONES -->

        <div
        style="
        display:flex;
        justify-content:center;
        margin-top:20px;
        ">

            <a
            href="<%= request.getContextPath() %>/eliminarCarrito?id=<%= p.getId() %>"

            style="
            background:#d6001c;
            color:white;
            text-decoration:none;
            padding:12px 24px;
            border-radius:12px;
            font-weight:bold;
            ">

                Eliminar

            </a>

        </div>

    </div>

</div>

<%
    }

}else{
%>

<h3
style="
text-align:center;
width:100%;
margin-top:50px;
font-size:30px;
">

    El carrito está vacío 🛒

</h3>

<%
}
%>

</div>

<!-- TOTAL FINAL -->

<h2>

Total General:
$<%= total %>

</h2>

<!-- BOTON VACIAR -->

<div
style="
text-align:center;
margin-bottom:40px;
">

    <a
    class="btn"

    href="<%= request.getContextPath() %>/vaciarCarrito">

        Vaciar Carrito

    </a>

</div>

</body>

</html>