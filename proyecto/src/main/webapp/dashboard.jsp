<%-- 
    Document   : dashboard
    Created on : 6/09/2025, 11:03:20 a. m.
    Author     : suare
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="modelo.Usuario" %>
<%
    Usuario usuario = (Usuario) session.getAttribute("usuario");
    if (usuario == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Dashboard</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-4">
    <h2 class="mb-3">Bienvenido, <%= usuario.getNombre() %> <%= usuario.getApellidos() %> 👋</h2>
    <p>Has iniciado sesión correctamente.</p>

    <div class="d-flex gap-2 mt-3">
        <a href="UsuarioServlet?accion=listar" class="btn btn-primary">Gestión de Usuarios</a>
        <a href="ProductoServlet?accion=listar" class="btn btn-success">Gestión de Productos</a>
        <a href="InventarioServlet?accion=listar" class="btn btn-warning">Gestión de Inventario</a>
        <a href="logout.jsp" class="btn btn-danger">Cerrar sesión</a>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
