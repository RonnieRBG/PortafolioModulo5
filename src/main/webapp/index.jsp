<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.List, com.biblioteca.web.models.Libro" %>
<!DOCTYPE html>
<html>
<head><title>Biblioteca</title></head>
<body>
    <h1>📚 Catálogo de Libros</h1>
    <table border="1">
        <tr><th>Título</th><th>Autor</th><th>Acción</th></tr>
        <%
            List<Libro> libros = (List<Libro>) request.getAttribute("listaLibros");
            if (libros != null) {
                for (Libro l : libros) {
        %>
        <tr>
            <td><%= l.getTitulo() %></td>
            <td><%= l.getAutor() %></td>
            <td>
                <% if(l.isDisponible()) { %>
                    <a href="Solicitud?idLibro=<%= l.getId() %>&titulo=<%= l.getTitulo() %>">Solicitar Préstamo</a>
                <% } else { %>
                    <span style="color:red">No disponible</span>
                <% } %>
            </td>
        </tr>
        <% }} %>
    </table>
    <br><a href="Admin">Ir a Administración</a>
</body>
</html>