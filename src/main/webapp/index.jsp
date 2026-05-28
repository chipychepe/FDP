<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>FDP</title>

<link rel="stylesheet"
href="estilos/style.css">

</head>

<body>

<nav>

    <h1>Feria de Platos</h1>

    <div>

        <a href="<%= request.getContextPath() %>/listar">

            Productos

        </a>

        <a href="<%= request.getContextPath() %>/vistas/formProducto.jsp">

            Agregar Producto

        </a>

        <a href="<%= request.getContextPath() %>/vistas/carrito.jsp">

            Carrito

        </a>

    </div>

</nav>

<section class="inicio">

    <div class="contenido">

        <h2>

            FDP

        </h2>

     
        <a class="btn"

        href="<%= request.getContextPath() %>/listar">

            Ver Productos

        </a>

    </div>

</section>

</body>

</html>