<%-- 
    Document   : inventario
    Created on : 6/09/2025, 4:16:29 p. m.
    Author     : suare
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="modelo.Inventario" %>
<%
    List<Inventario> listaInventario = (List<Inventario>) request.getAttribute("listaInventario");
%>
<html>
<head>
    <title>Inventario</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="container mt-4">
    <h2>Gestión de Inventario</h2>
    <a href="InventarioServlet?accion=nuevo" class="btn btn-primary mb-3">Nuevo Inventario</a>

    <table class="table table-bordered">
        <thead>
            <tr>
                <th>ID</th>
                <th>Cantidad Producto</th>
                <th>Atributo</th>
                <th>Acciones</th>
            </tr>
        </thead>
        <tbody>
        <%
            if (listaInventario != null && !listaInventario.isEmpty()) {
                for (Inventario inv : listaInventario) {
        %>
            <tr>
                <td><%= inv.getId_inventario() %></td>
                <td><%= inv.getCantidad_producto() %></td>
                <td><%= inv.getAtributo() %></td>
                <td>
                    <a href="InventarioServlet?accion=editar&id=<%= inv.getId_inventario() %>" class="btn btn-warning btn-sm">Editar</a>
                    <a href="InventarioServlet?accion=eliminar&id=<%= inv.getId_inventario() %>" class="btn btn-danger btn-sm" onclick="return confirm('¿Eliminar este inventario?');">Eliminar</a>
                </td>
            </tr>
        <%
                }
            } else {
        %>
            <tr>
                <td colspan="4" class="text-center">No hay registros</td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>
</body>
</html>
