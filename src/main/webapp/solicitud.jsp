<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <!DOCTYPE html>
<html>
<body>
    <h2>📝 Solicitar Libro: <%= request.getAttribute("tituloLibro") %></h2>
    
    <% String error = (String) request.getAttribute("error");
       if(error != null) { %> <p style="color:red"><%= error %></p> <% } %>

    <form action="Solicitud" method="post">
        <input type="hidden" name="idLibro" value="<%= request.getAttribute("idLibro") %>">
        
        <label>Tu Nombre:</label><br>
        <input type="text" name="nombre"><br><br>
        
        <label>Tu Correo:</label><br>
        <input type="email" name="correo"><br><br>
        
        <button type="submit">Enviar Solicitud</button>
    </form>
</body>
</html>