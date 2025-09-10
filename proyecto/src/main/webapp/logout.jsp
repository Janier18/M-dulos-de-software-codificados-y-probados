<%-- 
    Document   : logout
    Created on : 6/09/2025, 11:03:41 a. m.
    Author     : suare
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    session.invalidate();
    response.sendRedirect("login.jsp");
%>
