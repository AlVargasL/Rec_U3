package mx.edu.utez.Musica_Recupera.dto;

import mx.edu.utez.Musica_Recupera.model.Canciones;

public class CancionesDto {
    private Long id;
    private String nombre;
    private String cantante;
    private String autor;
    private String duracion;
    private Long IdGenero;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCantante() {
        return cantante;
    }

    public void setCantante(String cantante) {
        this.cantante = cantante;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getDuracion() {
        return duracion;
    }

    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }

    public Long getIdGenero() {
        return IdGenero;
    }

    public void setIdGenero(Long idGenero) {
        IdGenero = idGenero;
    }

    public Canciones getGenerosMusicales() {
        return null;
    }
}
