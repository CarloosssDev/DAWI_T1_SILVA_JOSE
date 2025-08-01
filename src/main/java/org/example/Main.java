package org.example;

import jakarta.persistence.*;
import org.example.entity.Inscripcion;
import org.example.service.ReporteService;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = null;
        EntityManager em = null;

        try {
            emf = Persistence.createEntityManagerFactory("Examen_T1_SILVA");
            em = emf.createEntityManager();
            DataSeeder seeder = new DataSeeder(em);
            seeder.cargarDatosIniciales();
            ReporteService service = new ReporteService(em);
            Scanner scanner = new Scanner(System.in);
            int opcion;

            do {
                System.out.println("\n--- Menú de Reportes ---");
                System.out.println("1. Cursos con inscripciones y promedio de créditos");
                System.out.println("2. Estudiantes con más de 2 cursos");
                System.out.println("3. Buscar inscripciones (filtros dinámicos)");
                System.out.println("4. Profesores con carga académica");
                System.out.println("0. Salir");
                System.out.print("Seleccione una opción: ");
                opcion = scanner.nextInt();
                scanner.nextLine(); // limpiar buffer

                switch (opcion) {
                    case 1 -> service.consultaJoinYAgregacion();
                    case 2 -> service.estudiantesConMasDeDosCursos();
                    case 3 -> {
                        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                        System.out.print("Desde (yyyy-MM-dd): ");
                        LocalDate desde = LocalDate.parse(scanner.nextLine());
                        System.out.print("Hasta (yyyy-MM-dd): ");
                        LocalDate hasta = LocalDate.parse(scanner.nextLine());
                        System.out.print("Estado: ");
                        Inscripcion.EstadoInscripcion estado = Inscripcion.EstadoInscripcion.valueOf(scanner.nextLine());
                        System.out.print("Nombre estudiante (opcional): ");
                        String nombreEst = scanner.nextLine();
                        System.out.print("Código curso (opcional): ");
                        String codCurso = scanner.nextLine();
                        service.buscarInscripciones(desde, hasta, estado, nombreEst, codCurso);
                    }
                    case 4 -> service.profesoresConCargaAcademica();
                    case 0 -> System.out.println("Saliendo...");
                    default -> System.out.println("Opción inválida.");
                }
            } while (opcion != 0);

        } catch (Exception ex) {
            System.err.println("❌ Error general: " + ex.getMessage());
            ex.printStackTrace();
        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
    }
}