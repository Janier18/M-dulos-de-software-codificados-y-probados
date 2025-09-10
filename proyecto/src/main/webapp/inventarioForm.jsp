<%-- 
    Document   : inventarioForm
    Created on : 6/09/2025, 4:16:48 p. m.
    Author     : suare
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="modelo.Inventario" %>
<%
    Inventario inv = (Inventario) request.getAttribute("inventario");
    boolean edit = (inv != null);
%>
<html>
<head>
    <title>Inventario Form</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="container mt-4">
    <h2><%= edit ? "Editar Inventario" : "Nuevo Inventario" %></h2>

    <form action="InventarioServlet" method="post">
        <% if (edit) { %>
            <input type="hidden" name="id_inventario" value="<%= inv.getId_inventario() %>">
        <% } %>

        <div class="mb-3">
            <label class="form-label">Cantidad Producto</label>
            <input type="number" class="form-control" name="cantidad_producto" required
                   value="<%= edit ? inv.getCantidad_producto() : "" %>">
        </div>

        <div class="mb-3">
            <label class="form-label">Atributo</label>
            <input type="text" class="form-control" name="atributo"
                   value="<%= edit ? inv.getAtributo() : "" %>">
        </div>

        <button type="submit" class="btn btn-success">Guardar</button>
        <a href="InventarioServlet?accion=listar" class="btn btn-secondary">Cancelar</a>
    </form>
</body>
</html>
