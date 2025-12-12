package com.biblioteca.web.dao;

import java.sql.*;
import java.util.*;
import com.biblioteca.web.models.Solicitud;
import com.biblioteca.web.util.ConexionDB;

public class SolicitudDAO {
    private Connection conn;

    public SolicitudDAO() {
        conn = ConexionDB.getInstancia().getConexion();
    }

    public boolean insertar(Solicitud solicitud) {
        String sql = "INSERT INTO solicitudes (nombre_usuario, correo, id_libro, fecha_solicitud) VALUES (?, ?, ?, CURDATE())";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, solicitud.getNombreUsuario());
            ps.setString(2, solicitud.getCorreo());
            ps.setInt(3, solicitud.getIdLibro());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Solicitud> obtenerTodas() {
        List<Solicitud> lista = new ArrayList<>();
        // Hacemos un JOIN para traer el nombre del libro también
        String sql = "SELECT s.*, l.titulo FROM solicitudes s JOIN libros l ON s.id_libro = l.id";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Solicitud s = new Solicitud();
                s.setId(rs.getInt("id"));
                s.setNombreUsuario(rs.getString("nombre_usuario"));
                s.setCorreo(rs.getString("correo"));
                s.setTituloLibro(rs.getString("titulo")); // Del JOIN
                s.setFecha(rs.getDate("fecha_solicitud"));
                lista.add(s);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }
}