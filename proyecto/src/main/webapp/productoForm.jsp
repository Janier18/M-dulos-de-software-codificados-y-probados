<%-- 
    Document   : productoForm
    Created on : 6/09/2025, 12:13:39 p. m.
    Author     : suare
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="modelo.Producto" %>
<%
    Producto p = (Producto) request.getAttribute("producto");
    boolean edit = (p != null);
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title><%= edit ? "Editar Producto" : "Nuevo Producto" %></title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-4">
    <h2><%= edit ? "Editar Producto" : "Nuevo Producto" %></h2>
    <form action="ProductoServlet" method="post">

        <% if (edit) { %>
            <!-- ID oculto solo si es edición -->
            <input type="hidden" name="codigo_producto" value="<%= p.getCodigo_producto() %>">
        <% } %>

        <div class="mb-3">
            <label class="form-label">Nombre</label>
            <input type="text" class="form-control" name="nombre" required
                   value="<%= (edit ? p.getNombre() : "") %>">
        </div>

        <div class="mb-3">
            <label class="form-label">Categoría</label>
            <input type="text" class="form-control" name="categoria" required
                   value="<%= (edit ? p.getCategoria() : "") %>">
        </div>

        <div class="mb-3">
            <label class="form-label">Precio</label>
            <input type="number" class="form-control" name="precio" step="0.01" min="0" required
                   value="<%= (edit ? p.getPrecio() : "") %>">
        </div>

        <div class="d-flex gap-2">
            <button type="submit" name="accion" value="<%= edit ? "actualizar" : "agregar" %>" 
                    class="btn btn-primary">
                <%= edit ? "Actualizar" : "Guardar" %>
            </button>
            <a href="ProductoServlet?accion=listar" class="btn btn-secondary">Cancelar</a>
        </div>
    </form>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
