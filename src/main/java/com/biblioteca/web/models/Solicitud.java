package com.biblioteca.web.models;
import java.sql.Date;

public class Solicitud {
    private int id;
    private String nombreUsuario;
    private String correo;
    private int idLibro;
    private String tituloLibro; // Campo auxiliar para mostrar el nombre en Admin
    private Date fecha;

    public Solicitud() {}

    
    public Solicitud(String nombreUsuario, String correo, int idLibro) {
        this.nombreUsuario = nombreUsuario;
        this.correo = correo;
        this.idLibro = idLibro;
    }

    // Getters y Setters...
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String nombreUsuario) { this.nombreUsuario = nombreUsuario; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public int getIdLibro() { return idLibro; }
    public void setIdLibro(int idLibro) { this.idLibro = idLibro; }
    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }
    public String getTituloLibro() { return tituloLibro; }
    public void setTituloLibro(String tituloLibro) { this.tituloLibro = tituloLibro; }
}