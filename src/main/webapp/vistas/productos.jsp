<%@ page import="java.util.ArrayList" %>
<%@ page import="com.feria.mod.Producto" %>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Productos</title>

<link rel="stylesheet"
href="<%= request.getContextPath() %>/estilos/style.css">

</head>

<body>

<nav>

    <h1>Feria de Platos</h1>

    <div>

        <a href="<%= request.getContextPath() %>/index.jsp">
            Inicio
        </a>

        <a href="<%= request.getContextPath() %>/vistas/formProducto.jsp">
            Agregar Producto
        </a>

        <a href="<%= request.getContextPath() %>/vistas/carrito.jsp">
            Carrito
        </a>

    </div>

</nav>

<h2 class="titulo">
    Lista de Productos
</h2>

<ul class="contenedor-productos">

<%

ArrayList<Producto> lista =
(ArrayList<Producto>) request.getAttribute("lista");

if(lista != null){

    for(Producto p : lista){

%>

<li class="card-producto">

    <img class="img-producto"
    src="<%= p.getImagen() %>"
    alt="producto">

    <div class="info-producto">

        <h3>
            <%= p.getNombre() %>
        </h3>

        <p class="precio">
            $<%= p.getPrecio() %>
        </p>

        <div class="botones">

            <a class="editar"
            href="<%= request.getContextPath() %>/editar?id=<%= p.getId() %>">

                Editar

            </a>

            <a class="eliminar"
            href="<%= request.getContextPath() %>/eliminar?id=<%= p.getId() %>">

                Eliminar

            </a>

            <a class="carrito-btn"
            href="<%= request.getContextPath() %>/carrito?id=<%= p.getId() %>">

                Agregar

            </a>

        </div>

    </div>

</li>

<%
    }
}
%>

</ul>

</body>

</html>