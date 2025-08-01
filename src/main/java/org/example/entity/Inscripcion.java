package org.example.entity;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.*;

@Entity
@Table(name ="inscripcion")
public class Inscripcion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    @Column(name = "estado")
    private EstadoInscripcion estado;
    @Column(name = "fechaInscripcion", nullable = false)
    private LocalDate fechaInscripcion;
    @ManyToOne
    @JoinColumn(name="curso_id")
    private Curso curso;
    @ManyToOne
    @JoinColumn(name="estudiante_id")
    private Estudiante estudiante;

    public enum EstadoInscripcion {
        PENDIENTE, CONFIRMADA, CANCELADA
    }

    public Inscripcion() {}

    public Inscripcion(Long id, EstadoInscripcion estado, LocalDate fechaInscripcion, Curso curso, Estudiante estudiante) {
        this.id = id;
        this.estado = estado;
        this.fechaInscripcion = fechaInscripcion;
        this.curso = curso;
        this.estudiante = estudiante;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public EstadoInscripcion getEstado() {
        return estado;
    }

    public void setEstado(EstadoInscripcion estado) {
        this.estado = estado;
    }

    public LocalDate getFechaInscripcion() {
        return fechaInscripcion;
    }

    public void setFechaInscripcion(LocalDate fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }
}
