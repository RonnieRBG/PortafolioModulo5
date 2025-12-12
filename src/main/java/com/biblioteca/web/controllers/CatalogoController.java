package com.biblioteca.web.controllers;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.biblioteca.web.dao.LibroDAO;
import com.biblioteca.web.models.Libro;

public class CatalogoController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        LibroDAO dao = new LibroDAO();
        List<Libro> libros = dao.obtenerTodos();
        
        request.setAttribute("listaLibros", libros);
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}