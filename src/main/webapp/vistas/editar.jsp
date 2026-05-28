<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="com.feria.mod.Producto" %>

<%

Producto p =
(Producto) request.getAttribute("producto");

%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Editar Producto</title>

<link rel="stylesheet"
href="<%= request.getContextPath() %>/estilos/style.css">

</head>

<body>

<nav>

    <h1>Feria de Platos Fátima</h1>

    <div>

        <a href="<%= request.getContextPath() %>/index.jsp">

            Inicio

        </a>

        <a href="<%= request.getContextPath() %>/listar">

            Productos

        </a>

        <a href="<%= request.getContextPath() %>/vistas/carrito.jsp">

            Carrito

        </a>

    </div>

</nav>

<section>

<h2>

Editar Producto

</h2>

<form class="form-flowpro"

action="<%= request.getContextPath() %>/actualizar"

method="post">

    <input type="hidden"

    name="id"

    value="<%= p.getId() %>">

    <input type="text"

    name="nombre"

    value="<%= p.getNombre() %>"

    required>

    <input type="number"

    step="0.01"

    name="precio"

    value="<%= p.getPrecio() %>"

    required>

    <input type="text"

    name="imagen"

    value="<%= p.getImagen() %>"

    required>

    <button type="submit">

        Actualizar

    </button>

</form>

</section>

</body>
</html>