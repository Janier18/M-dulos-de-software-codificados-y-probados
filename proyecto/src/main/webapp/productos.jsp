<%-- 
    Document   : productos
    Created on : 6/09/2025, 12:13:17 p. m.
    Author     : suare
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="modelo.Producto" %>

<%
    List<Producto> lista = (List<Producto>) request.getAttribute("listaProductos");
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Gestión de Productos</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <h3 class="mb-4">
        <img src="https://img.icons8.com/ios/30/000000/box.png"/>
        Gestión de Productos
    </h3>

    <!-- Botón para nuevo producto -->
    <a href="ProductoServlet?accion=nuevo" class="btn btn-primary mb-3">
        <i class="bi bi-plus-circle"></i> Nuevo Producto
    </a>

    <!-- Tabla de productos -->
    <table class="table table-bordered table-striped">
        <thead class="table-dark">
            <tr>
                <th>Código</th>
                <th>Nombre</th>
                <th>Categoría</th>
                <th>Precio</th>
                <th>Acciones</th>
            </tr>
        </thead>
        <tbody>
        <%
            if (lista != null && !lista.isEmpty()) {
                for (Producto p : lista) {
        %>
            <tr>
                <td><%= p.getCodigo_producto() %></td>
                <td><%= p.getNombre() %></td>
                <td><%= p.getCategoria() %></td>
                <td>$<%= p.getPrecio() %></td>
                <td>
                    <a href="ProductoServlet?accion=editar&id=<%= p.getCodigo_producto() %>" 
                       class="btn btn-sm btn-warning">Editar</a>
                    <a href="ProductoServlet?accion=eliminar&id=<%= p.getCodigo_producto() %>" 
                       class="btn btn-sm btn-danger"
                       onclick="return confirm('¿Seguro que deseas eliminar este producto?');">Eliminar</a>
                </td>
            </tr>
        <%
                }
            } else {
        %>
            <tr>
                <td colspan="5" class="text-center">No hay productos registrados</td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>
</div>

</body>
</html>
