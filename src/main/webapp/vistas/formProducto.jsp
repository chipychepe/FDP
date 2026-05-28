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

<title>Formulario</title>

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

<h2>

<%= (p == null)
?
"Agregar Producto"
:
"Editar Producto"
%>

</h2>

<form

action="<%= (p == null)
?
request.getContextPath()+"/agregar"
:
request.getContextPath()+"/actualizar"
%>"

method="post">

<input type="hidden"

name="id"

value="<%= (p != null)
?
p.getId()
:
""
%>">

<input type="text"

name="nombre"

placeholder="Nombre"

required

value="<%= (p != null)
?
p.getNombre()
:
""
%>">

<input type="number"

step="0.01"

name="precio"

placeholder="Precio"

required

value="<%= (p != null)
?
p.getPrecio()
:
""
%>">

<input type="text"

name="imagen"

placeholder="URL imagen"

required

value="<%= (p != null)
?
p.getImagen()
:
""
%>">

<button>

Guardar

</button>

</form>

</body>
</html>