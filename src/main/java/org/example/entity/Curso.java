package org.example.entity;
import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name ="Curso")
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nombre", length = 100, nullable = false)
    private String nombre;
    @Column(name = "codigo", length = 20, nullable = false)
    private String codigo;
    @Column(name = "creditos", nullable = false)
    private int creditos;
    @OneToMany(mappedBy="curso",cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Inscripcion> inscripcions = new ArrayList<>();
    @ManyToMany
    @JoinTable(name = "curso_profesor",
            joinColumns = @JoinColumn(name = "curso_id"),
    inverseJoinColumns = @JoinColumn(name = "profesor_id"))
    private List<Profesor> profesors = new ArrayList<>();

    public Curso() {}

    public Curso(Long id, String nombre, String codigo, int creditos, List<Inscripcion> inscripcions, List<Profesor> profesors) {
        this.id = id;
        this.nombre = nombre;
        this.codigo = codigo;
        this.creditos = creditos;
        this.inscripcions = inscripcions;
        this.profesors = profesors;
    }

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

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public List<Inscripcion> getInscripcions() {
        return inscripcions;
    }

    public void setInscripcions(List<Inscripcion> inscripcions) {
        this.inscripcions = inscripcions;
    }

    public List<Profesor> getProfesors() {
        return profesors;
    }

    public void setProfesors(List<Profesor> profesors) {
        this.profesors = profesors;
    }
}