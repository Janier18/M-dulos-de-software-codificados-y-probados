<%-- 
    Document   : compraForm
    Created on : 8/09/2025, 9:06:12 p. m.
    Author     : suare
--%>

<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Nueva Compra</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow-lg">
        <div class="card-header bg-primary text-white">
            <h4 class="mb-0">Registrar Nueva Compra</h4>
        </div>
        <div class="card-body">
            <form action="CompraServlet" method="post">
                <input type="hidden" name="accion" value="insertar">

                <div class="mb-3">
                    <label class="form-label">Código Producto</label>
                    <input type="number" name="codigo_producto" class="form-control" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Cantidad</label>
                    <input type="number" name="cantidad" class="form-control" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Precio</label>
                    <input type="text" name="precio" class="form-control" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Total</label>
                    <input type="text" name="total" class="form-control" required>
                </div>

                <button type="submit" class="btn btn-success">💾 Guardar</button>
                <a href="CompraServlet?accion=listar" class="btn btn-secondary">⬅ Volver</a>
            </form>
        </div>
    </div>
</div>

</body>
</html>
