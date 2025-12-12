package com.biblioteca.web.controllers;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.biblioteca.web.dao.SolicitudDAO;
import com.biblioteca.web.models.Solicitud;

public class SolicitudController extends HttpServlet {
    
    // GET: Para mostrar el formulario (recibiendo el ID del libro)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String idLibro = request.getParameter("idLibro");
        String titulo = request.getParameter("titulo"); // Opcional, para mostrarlo
        
        request.setAttribute("idLibro", idLibro);
        request.setAttribute("tituloLibro", titulo);
        request.getRequestDispatcher("solicitud.jsp").forward(request, response);
    }

    // POST: Para guardar el formulario
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        int idLibro = Integer.parseInt(request.getParameter("idLibro"));
        
        // Validación simple requerida por la tarea
        if (nombre == null || nombre.isEmpty() || correo == null || correo.isEmpty()) {
            request.setAttribute("error", "Todos los campos son obligatorios");
            request.getRequestDispatcher("solicitud.jsp").forward(request, response);
            return;
        }

        Solicitud solicitud = new Solicitud(nombre, correo, idLibro);
        SolicitudDAO dao = new SolicitudDAO();
        
        if(dao.insertar(solicitud)) {
            // Éxito -> Redirigir a confirmación
            response.sendRedirect("confirmacion.jsp");
        } else {
            // Fallo
            request.setAttribute("error", "Error al guardar en base de datos");
            request.getRequestDispatcher("solicitud.jsp").forward(request, response);
        }
    }
}