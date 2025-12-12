package com.biblioteca.web.controllers;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.biblioteca.web.dao.SolicitudDAO;
import com.biblioteca.web.models.Solicitud;

public class AdminController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        SolicitudDAO dao = new SolicitudDAO();
        List<Solicitud> lista = dao.obtenerTodas();
        req.setAttribute("listaSolicitudes", lista);
        req.getRequestDispatcher("admin.jsp").forward(req, resp);
    }
}