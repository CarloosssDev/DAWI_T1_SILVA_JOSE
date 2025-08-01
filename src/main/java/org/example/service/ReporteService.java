package org.example.service;
import jakarta.persistence.*;
import org.example.entity.Inscripcion;

import java.time.LocalDate;
import java.util.*;

public class ReporteService {
    EntityManager em;
    public ReporteService(EntityManager em) {
    this.em = em;
    }

    public void consultaJoinYAgregacion() {
        String hql = """
            SELECT c.nombre, COUNT(i.id), AVG(c.creditos)
            FROM Curso c JOIN c.inscripcions i
            GROUP BY c.id
            HAVING COUNT(i.id) >= 2
            """;
        List<Object[]> resultados = em.createQuery(hql, Object[].class).getResultList();

        if (resultados.isEmpty()) {
            System.out.println("No hay cursos con al menos 2 inscripciones.");
            return;
        }

        System.out.println("Curso\t\tInscripciones\tPromedio Créditos");
        for (Object[] r : resultados) {
            System.out.printf("%s\t\t%d\t\t%.2f\n", r[0], r[1], r[2]);
        }
    }
    public void estudiantesConMasDeDosCursos() {
        String hql = """
            SELECT e.nombre, e.email, COUNT(i.id)
            FROM Estudiante e JOIN e.inscripcions i
            GROUP BY e.id
            HAVING COUNT(DISTINCT i.curso.id) > 2
            """;

        List<Object[]> resultados = em.createQuery(hql, Object[].class).getResultList();
        if (resultados.isEmpty()) {
            System.out.println("No hay estudiantes inscritos en más de 2 cursos.");
            return;
        }

        System.out.println("Estudiante\tEmail\t\t\tCursos Inscritos");
        for (Object[] r : resultados) {
            System.out.printf("%s\t%s\t%d\n", r[0], r[1], r[2]);
        }
    }
    public void buscarInscripciones(LocalDate desde, LocalDate hasta, Inscripcion.EstadoInscripcion estado, String nombreEstudiante, String codigoCurso) {
        StringBuilder hql = new StringBuilder("""
            SELECT i FROM Inscripcion i 
            WHERE i.fechaInscripcion BETWEEN :desde AND :hasta AND i.estado = :estado
            """);

        if (nombreEstudiante != null && !nombreEstudiante.isEmpty()) {
            hql.append(" AND i.estudiante.nombre LIKE :nombreEstudiante");
        }
        if (codigoCurso != null && !codigoCurso.isEmpty()) {
            hql.append(" AND i.curso.codigo = :codigoCurso");
        }

        hql.append(" ORDER BY i.fechaInscripcion DESC");

        TypedQuery<Inscripcion> query = em.createQuery(hql.toString(), Inscripcion.class)
                .setParameter("desde", desde)
                .setParameter("hasta", hasta)
                .setParameter("estado", estado);

        if (nombreEstudiante != null && !nombreEstudiante.isEmpty()) {
            query.setParameter("nombreEstudiante", "%" + nombreEstudiante + "%");
        }
        if (codigoCurso != null && !codigoCurso.isEmpty()) {
            query.setParameter("codigoCurso", codigoCurso);
        }

        List<Inscripcion> resultados = query.getResultList();
        if (resultados.isEmpty()) {
            System.out.println("No se encontraron inscripciones con los filtros aplicados.");
            return;
        }

        resultados.forEach(i -> System.out.printf("ID: %d | Estudiante: %s | Curso: %s | Estado: %s | Fecha: %s\n",
                i.getId(), i.getEstudiante().getNombre(), i.getCurso().getNombre(), i.getEstado(), i.getFechaInscripcion()));
    }

    // d) Reporte complejo
    public void profesoresConCargaAcademica() {
        String hql = """
            SELECT p.nombre, SUM(c.creditos)
            FROM Profesor p JOIN p.cursos c
            GROUP BY p.id
            HAVING COUNT(c.id) > 0
            """;

        List<Object[]> resultados = em.createQuery(hql, Object[].class).getResultList();
        if (resultados.isEmpty()) {
            System.out.println("No hay profesores con cursos asignados.");
            return;
        }

        System.out.println("Profesor\t\tCarga Académica Total");
        for (Object[] r : resultados) {
            System.out.printf("%s\t\t%d créditos\n", r[0], r[1]);
        }
    }
}
