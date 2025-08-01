package org.example;

import jakarta.persistence.*;
import org.example.entity.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DataSeeder {
    private EntityManager em;
    //Usamos AI para ingresar los datos y no demorar mucho creando instancias de clases por cada tabla.
    //Ya que son 15.
    public DataSeeder(EntityManager em) {
        this.em = em;
    }

    public void cargarDatosIniciales() {
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        // Cursos
        List<Curso> cursos = List.of(
                new Curso(null, "Matemática Básica", "MAT101", 4, new ArrayList<>(), new ArrayList<>()),
                new Curso(null, "Programación I", "PROG101", 5, new ArrayList<>(), new ArrayList<>()),
                new Curso(null, "Física I", "FIS101", 4, new ArrayList<>(), new ArrayList<>()),
                new Curso(null, "Química General", "QUI101", 4, new ArrayList<>(), new ArrayList<>()),
                new Curso(null, "Algebra Lineal", "ALG201", 4, new ArrayList<>(), new ArrayList<>()),
                new Curso(null, "Estadística I", "EST101", 3, new ArrayList<>(), new ArrayList<>()),
                new Curso(null, "Base de Datos", "BD101", 5, new ArrayList<>(), new ArrayList<>()),
                new Curso(null, "Sistemas Operativos", "SO101", 5, new ArrayList<>(), new ArrayList<>()),
                new Curso(null, "Estructuras de Datos", "ED102", 4, new ArrayList<>(), new ArrayList<>()),
                new Curso(null, "Programación Web", "WEB201", 5, new ArrayList<>(), new ArrayList<>()),
                new Curso(null, "Inteligencia Artificial", "IA301", 4, new ArrayList<>(), new ArrayList<>()),
                new Curso(null, "Redes de Computadoras", "RED201", 4, new ArrayList<>(), new ArrayList<>()),
                new Curso(null, "Ingeniería de Software", "IS301", 5, new ArrayList<>(), new ArrayList<>()),
                new Curso(null, "Arquitectura de Computadoras", "ARQ201", 4, new ArrayList<>(), new ArrayList<>()),
                new Curso(null, "Desarrollo Móvil", "MOV301", 5, new ArrayList<>(), new ArrayList<>())
        );
        cursos.forEach(em::persist);

        // Estudiantes
        List<Estudiante> estudiantes = List.of(
                new Estudiante(null, "Ana Torres", "ana.torres@mail.com", "MAT0001", new ArrayList<>()),
                new Estudiante(null, "Luis Pérez", "luis.perez@mail.com", "MAT0002", new ArrayList<>()),
                new Estudiante(null, "Carla Ramírez", "carla.ramirez@mail.com", "MAT0003", new ArrayList<>()),
                new Estudiante(null, "José Gómez", "jose.gomez@mail.com", "MAT0004", new ArrayList<>()),
                new Estudiante(null, "María Santos", "maria.santos@mail.com", "MAT0005", new ArrayList<>()),
                new Estudiante(null, "Pedro Vargas", "pedro.vargas@mail.com", "MAT0006", new ArrayList<>()),
                new Estudiante(null, "Lucía Huamán", "lucia.huaman@mail.com", "MAT0007", new ArrayList<>()),
                new Estudiante(null, "Ricardo Silva", "ricardo.silva@mail.com", "MAT0008", new ArrayList<>()),
                new Estudiante(null, "Verónica León", "veronica.leon@mail.com", "MAT0009", new ArrayList<>()),
                new Estudiante(null, "Diego Flores", "diego.flores@mail.com", "MAT0010", new ArrayList<>()),
                new Estudiante(null, "Elena Castro", "elena.castro@mail.com", "MAT0011", new ArrayList<>()),
                new Estudiante(null, "Marco Rojas", "marco.rojas@mail.com", "MAT0012", new ArrayList<>()),
                new Estudiante(null, "Sofía Gutiérrez", "sofia.gutierrez@mail.com", "MAT0013", new ArrayList<>()),
                new Estudiante(null, "Javier Díaz", "javier.diaz@mail.com", "MAT0014", new ArrayList<>()),
                new Estudiante(null, "Gabriela Chávez", "gabriela.chavez@mail.com", "MAT0015", new ArrayList<>())
        );
        estudiantes.forEach(em::persist);

        // Profesores
        List<Profesor> profesores = List.of(
                new Profesor(null, "Dr. Juan Pérez", "Matemáticas", new ArrayList<>()),
                new Profesor(null, "Lic. Rosa Díaz", "Física", new ArrayList<>()),
                new Profesor(null, "Ing. Carlos Rojas", "Programación", new ArrayList<>()),
                new Profesor(null, "Mg. Teresa López", "Química", new ArrayList<>()),
                new Profesor(null, "Ing. Javier Medina", "Base de Datos", new ArrayList<>()),
                new Profesor(null, "Dra. Ana Herrera", "Estadística", new ArrayList<>()),
                new Profesor(null, "Ing. Martín Salas", "Sistemas Operativos", new ArrayList<>()),
                new Profesor(null, "Lic. Karla Núñez", "Estructuras de Datos", new ArrayList<>()),
                new Profesor(null, "Dr. Enrique Campos", "Redes", new ArrayList<>()),
                new Profesor(null, "Ing. Carmen Zúñiga", "Software", new ArrayList<>()),
                new Profesor(null, "Ing. Mario Bravo", "Web", new ArrayList<>()),
                new Profesor(null, "Mg. Lourdes Quiroz", "Arquitectura", new ArrayList<>()),
                new Profesor(null, "Dra. Natalia Vega", "Inteligencia Artificial", new ArrayList<>()),
                new Profesor(null, "Ing. Pablo Farfán", "Móviles", new ArrayList<>()),
                new Profesor(null, "Lic. Fátima Oré", "Ingeniería de Requisitos", new ArrayList<>())
        );
        profesores.forEach(em::persist);

        // Inscripciones aleatorias
        Random random = new Random();
        List<Inscripcion> inscripciones = new ArrayList<>();
        for (Estudiante estudiante : estudiantes) {
            // Cada estudiante se inscribe en 3 cursos al azar
            for (int i = 0; i < 3; i++) {
                Curso curso = cursos.get(random.nextInt(cursos.size()));
                Inscripcion inscripcion = new Inscripcion();
                inscripcion.setFechaInscripcion(LocalDate.now().minusDays(random.nextInt(30)));
                inscripcion.setEstado(Inscripcion.EstadoInscripcion.CONFIRMADA); // Estado por defecto
                inscripcion.setCurso(curso);
                inscripcion.setEstudiante(estudiante);
                em.persist(inscripcion);
                inscripciones.add(inscripcion);

                // Opcionalmente actualiza listas internas
                curso.getInscripcions().add(inscripcion);
                estudiante.getInscripcions().add(inscripcion);
            }
        }

        tx.commit();
        System.out.println("✔ Datos iniciales insertados correctamente, incluidas inscripciones.");
    }
}
