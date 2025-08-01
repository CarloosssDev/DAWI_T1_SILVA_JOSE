package org.example.entity;
import jakarta.persistence.*;
import java.util.*;

//Estudiante
@Entity
@Table(name ="estudiante")
public class Estudiante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nombre", length = 100, nullable = false)
    private String nombre;
    @Column(name = "email", length = 100, nullable = false)
    private String email;
    @Column(name = "matricula", length = 100, nullable = false)
    private String matricula;
    @OneToMany(mappedBy="estudiante",cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Inscripcion> inscripcions = new ArrayList<>();

    public Estudiante() {}

    public Estudiante(Long id, String nombre, String email, String matricula, List<Inscripcion> inscripcions) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.matricula = matricula;
        this.inscripcions = inscripcions;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public List<Inscripcion> getInscripcions() {
        return inscripcions;
    }

    public void setInscripcions(List<Inscripcion> inscripcions) {
        this.inscripcions = inscripcions;
    }
}