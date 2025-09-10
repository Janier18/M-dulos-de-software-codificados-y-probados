<%-- 
    Document   : error
    Created on : 6/09/2025, 10:38:35 a. m.
    Author     : suare
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String error = (String) request.getAttribute("error");
    if (error == null) error = "Ocurrió un error inesperado.";
%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Error</title></head>
<body>
    <h2>Error ❌</h2>
    <p><%= error %></p>
    <a href="registro.jsp">Volver al formulario</a>
</body>
</html>
