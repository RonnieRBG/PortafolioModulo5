package com.biblioteca.web.dao;

import java.sql.*;
import java.util.*;
import com.biblioteca.web.models.Libro;
import com.biblioteca.web.util.ConexionDB;

public class LibroDAO {
    private Connection conn;

    public LibroDAO() {
        conn = ConexionDB.getInstancia().getConexion();
    }

    public List<Libro> obtenerTodos() {
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libros";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Libro(
                    rs.getInt("id"),
                    rs.getString("titulo"),
                    rs.getString("autor"),
                    rs.getBoolean("disponible")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return lista;
    }
}