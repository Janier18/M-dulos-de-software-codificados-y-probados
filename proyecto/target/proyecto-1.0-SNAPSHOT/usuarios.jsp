<%-- 
    Document   : usuarios
    Created on : 6/09/2025, 11:35:51 a. m.
    Author     : suare
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, modelo.Usuario" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Lista de Usuarios</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h2>Usuarios</h2>
        <a href="UsuarioServlet?accion=nuevo" class="btn btn-success">+ Nuevo usuario</a>
    </div>

    <%
        List<Usuario> usuarios = (List<Usuario>) request.getAttribute("usuarios");
    %>

    <table class="table table-striped table-bordered bg-white">
        <thead>
            <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Apellidos</th>
                <th>Email</th>
                <th style="width:180px">Acciones</th>
            </tr>
        </thead>
        <tbody>
        <%
            if (usuarios != null && !usuarios.isEmpty()) {
                for (Usuario u : usuarios) {
        %>
            <tr>
                <td><%= u.getId_usuario() %></td>
                <td><%= u.getNombre() %></td>
                <td><%= u.getApellidos() %></td>
                <td><%= u.getEmail() %></td>
                <td>
                    <a href="UsuarioServlet?accion=editar&id=<%=u.getId_usuario()%>" class="btn btn-sm btn-primary">Editar</a>
                    <a href="UsuarioServlet?accion=eliminar&id=<%=u.getId_usuario()%>" 
                       class="btn btn-sm btn-danger" 
                       onclick="return confirm('¿Eliminar este usuario?');">Eliminar</a>
                </td>
            </tr>
        <%
                }
            } else {
        %>
            <tr>
                <td colspan="5" class="text-center">No hay usuarios registrados.</td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>

    <a href="dashboard.jsp" class="btn btn-secondary mt-3">Volver al dashboard</a>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
