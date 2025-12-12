<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.List, com.biblioteca.web.models.Solicitud" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h1>👮 Panel de Administración</h1>
<table border="1">
    <tr><th>Usuario</th><th>Libro</th><th>Fecha</th></tr>
    <%
        List<Solicitud> lista = (List<Solicitud>) request.getAttribute("listaSolicitudes");
        if (lista != null) {
            for (Solicitud s : lista) {
    %>
    <tr>
        <td><%= s.getNombreUsuario() %></td>
        <td><%= s.getTituloLibro() %></td>
        <td><%= s.getFecha() %></td>
    </tr>
    <% }} %>
</table>
</body>
</html>