package Duoc.Curso.dto;

import jakarta.validation.constraints.NotBlank;

public class CursoRequest {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;
    private Long profesorId;

    public CursoRequest() {}

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Long getProfesorId() { return profesorId; }
    public void setProfesorId(Long profesorId) { this.profesorId = profesorId; }
}
