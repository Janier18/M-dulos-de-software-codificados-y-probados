<%-- 
    Document   : ventaForm
    Created on : 6/09/2025, 4:42:47 p. m.
    Author     : suare
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Nueva Venta</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-4">
    <h2 class="mb-3">➕ Registrar Venta</h2>

    <form action="VentaServlet" method="post">
        <input type="hidden" name="accion" value="insertar">

        <div class="mb-3">
            <label class="form-label">Código Producto</label>
            <input type="number" class="form-control" name="codigo_producto" required>
        </div>

        <div class="mb-3">
            <label class="form-label">ID Usuario</label>
            <input type="number" class="form-control" name="id_usuario" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Cantidad</label>
            <input type="number" class="form-control" name="cantidad" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Valor Total</label>
            <input type="number" step="0.01" class="form-control" name="valor_total" required>
        </div>

        <button type="submit" class="btn btn-success">Guardar</button>
        <a href="VentaServlet?accion=listar" class="btn btn-secondary">Cancelar</a>
    </form>
</div>
</body>
</html>
