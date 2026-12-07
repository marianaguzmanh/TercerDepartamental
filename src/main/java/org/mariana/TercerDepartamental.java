package org.mariana;
import java.util.Scanner;

public class TercerDepartamental {

    private static final String NOMBRE_ALUMNO = "Guzmán Hernández Mariana";
    private static final String BOLETA = "2026090276";
    private static final String GRUPO = "3IM10";
    private static final String PROYECTO = "Sistema de control de calificaciones escolares";

    private static String[] alumnos;
    private static String[] materias;
    private static double[][] calificaciones;
    private static double[] promedios;
    private static boolean promediosActualizados = false;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        mostrarEncabezado();
        configurarSistema(scanner);
        ejecutarMenu(scanner);

        scanner.close();
    }

    private static void mostrarEncabezado() {
        System.out.println("========================================");
        System.out.println("TERCER EXAMEN DEPARTAMENTAL");
        System.out.println("Alumno: " + NOMBRE_ALUMNO);
        System.out.println("Boleta: " + BOLETA);
        System.out.println("Grupo: " + GRUPO);
        System.out.println("Proyecto: " + PROYECTO);
        System.out.println("========================================");
    }

    private static void configurarSistema(Scanner scanner) {
        System.out.println("\n========================================");
        System.out.println("CONFIGURACIÓN DEL SISTEMA");
        System.out.println("========================================");

        int numAlumnos = leerEnteroPositivo(scanner, "Número de alumnos: ");
        int numMaterias = leerEnteroPositivo(scanner, "Número de materias: ");

        alumnos = new String[numAlumnos];
        materias = new String[numMaterias];
        calificaciones = new double[numAlumnos][numMaterias];
        promedios = new double[numAlumnos];

        for (int i = 0; i < numMaterias; i++) {
            System.out.print("Nombre de la materia " + (i + 1) + ": ");
            materias[i] = leerLineaNoVacia(scanner);
        }

        System.out.println("========================================");
        System.out.println("Configuración realizada correctamente.");
        System.out.println("========================================");
    }

    private static void ejecutarMenu(Scanner scanner) {
        int opcion;
        int totalOpcionesCalificar = materias.length;
        int opcionMostrarCalif = 2 + totalOpcionesCalificar;
        int opcionMostrarProm = 3 + totalOpcionesCalificar;
        int opcionOrdenar = 4 + totalOpcionesCalificar;
        int opcionSalir = 5 + totalOpcionesCalificar;

        do {
            System.out.println("\n========================================");
            System.out.println("SISTEMA DE CALIFICACIONES");
            System.out.println("1. Capturar alumnos");

            for (int i = 0; i < totalOpcionesCalificar; i++) {
                System.out.println((2 + i) + ". Capturar calificaciones de " + materias[i]);
            }

            System.out.println(opcionMostrarCalif + ". Mostrar calificaciones");
            System.out.println(opcionMostrarProm + ". Mostrar promedios por alumno");
            System.out.println(opcionOrdenar + ". Ordenar alumnos por promedio");
            System.out.println(opcionSalir + ". Salir");
            System.out.println("========================================");
            System.out.print("Selecciona una opción: ");

            opcion = leerEntero(scanner);

            if (opcion == 1) {
                capturarAlumnos(scanner);
            } else if (opcion >= 2 && opcion < 2 + totalOpcionesCalificar) {
                int indiceMateria = opcion - 2;
                capturarCalificacionesPorMateria(scanner, indiceMateria);
            } else if (opcion == opcionMostrarCalif) {
                mostrarCalificaciones();
            } else if (opcion == opcionMostrarProm) {
                mostrarPromedios();
            } else if (opcion == opcionOrdenar) {
                ordenarPorPromedioBurbuja();
                mostrarAlumnosOrdenados();
            } else if (opcion == opcionSalir) {
                System.out.println("Saliendo del sistema...");
            } else {
                System.out.println("Opción no válida. Intenta de nuevo.");
            }

        } while (opcion != opcionSalir);
    }

    private static void capturarAlumnos(Scanner scanner) {
        System.out.println("\n========================================");
        System.out.println("CAPTURA DE ALUMNOS");
        System.out.println("========================================");

        for (int i = 0; i < alumnos.length; i++) {
            System.out.print("Nombre del alumno " + (i + 1) + ": ");
            alumnos[i] = leerLineaNoVacia(scanner);
        }

        promediosActualizados = false;
        System.out.println("Alumnos registrados correctamente.");
    }

    private static void capturarCalificacionesPorMateria(Scanner scanner, int indiceMateria) {
        System.out.println("\n========================================");
        System.out.println("CAPTURA DE CALIFICACIONES");
        System.out.println(materias[indiceMateria].toUpperCase());
        System.out.println("========================================");

        for (int i = 0; i < alumnos.length; i++) {
            String nombreAlumno = (alumnos[i] != null && !alumnos[i].isBlank())
                    ? alumnos[i]
                    : "Alumno " + (i + 1);
            System.out.print("Calificación de " + nombreAlumno + ": ");
            calificaciones[i][indiceMateria] = leerCalificacion(scanner);
        }

        promediosActualizados = false;
        System.out.println("Calificaciones registradas correctamente.");
    }

    private static void mostrarCalificaciones() {
        System.out.println("\n========================================");
        System.out.println("CALIFICACIONES");
        System.out.println("========================================");

        System.out.printf("%-15s", "Alumno");
        for (String materia : materias) {
            System.out.printf("%-16s", materia);
        }
        System.out.println();

        for (int i = 0; i < alumnos.length; i++) {
            String nombreAlumno = (alumnos[i] != null && !alumnos[i].isBlank())
                    ? alumnos[i]
                    : "Alumno " + (i + 1);
            System.out.printf("%-15s", nombreAlumno);

            for (int j = 0; j < materias.length; j++) {
                double calif = calificaciones[i][j];
                if (calif == Math.rint(calif)) {
                    System.out.printf("%-16d", (int) calif);
                } else {
                    System.out.printf("%-16.2f", calif);
                }
            }
            System.out.println();
        }
        System.out.println("========================================");
    }

    private static double calcularPromedioAlumno(int indiceAlumno) {
        if (materias.length == 0) {
            return 0.0;
        }
        double suma = 0.0;
        for (int j = 0; j < materias.length; j++) {
            suma += calificaciones[indiceAlumno][j];
        }
        return suma / materias.length;
    }

    private static void actualizarPromedios() {
        for (int i = 0; i < alumnos.length; i++) {
            promedios[i] = calcularPromedioAlumno(i);
        }
        promediosActualizados = true;
    }

    private static void mostrarPromedios() {
        actualizarPromedios();

        System.out.println("\n========================================");
        System.out.println("PROMEDIOS POR ALUMNO");
        System.out.println("========================================");
        System.out.printf("%-15s %-10s%n", "Alumno", "Promedio");

        for (int i = 0; i < alumnos.length; i++) {
            String nombreAlumno = (alumnos[i] != null && !alumnos[i].isBlank())
                    ? alumnos[i]
                    : "Alumno " + (i + 1);
            System.out.printf("%-15s %.2f%n", nombreAlumno, promedios[i]);
        }
        System.out.println("========================================");
    }

    private static void ordenarPorPromedioBurbuja() {
        if (!promediosActualizados) {
            actualizarPromedios();
        }

        int n = alumnos.length;
        for (int i = 0; i < n - 1; i++) {
            boolean huboIntercambio = false;

            for (int j = 0; j < n - 1 - i; j++) {
                if (promedios[j] < promedios[j + 1]) {
                    double tempProm = promedios[j];
                    promedios[j] = promedios[j + 1];
                    promedios[j + 1] = tempProm;

                    String tempAlumno = alumnos[j];
                    alumnos[j] = alumnos[j + 1];
                    alumnos[j + 1] = tempAlumno;

                    double[] tempFila = calificaciones[j];
                    calificaciones[j] = calificaciones[j + 1];
                    calificaciones[j + 1] = tempFila;

                    huboIntercambio = true;
                }
            }

            if (!huboIntercambio) {
                break;
            }
        }
    }

    private static void mostrarAlumnosOrdenados() {
        System.out.println("\n========================================");
        System.out.println("ALUMNOS ORDENADOS POR PROMEDIO");
        System.out.println("========================================");

        System.out.printf("%-15s", "Alumno");
        for (String materia : materias) {
            System.out.printf("%-16s", materia);
        }
        System.out.printf("%-10s%n", "Promedio");

        for (int i = 0; i < alumnos.length; i++) {
            String nombreAlumno = (alumnos[i] != null && !alumnos[i].isBlank())
                    ? alumnos[i]
                    : "Alumno " + (i + 1);
            System.out.printf("%-15s", nombreAlumno);

            for (int j = 0; j < materias.length; j++) {
                double calif = calificaciones[i][j];
                if (calif == Math.rint(calif)) {
                    System.out.printf("%-16d", (int) calif);
                } else {
                    System.out.printf("%-16.2f", calif);
                }
            }
            System.out.printf("%.2f%n", promedios[i]);
        }
        System.out.println("========================================");
    }

    private static int leerEntero(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Ingresa un número entero válido: ");
            scanner.next();
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    private static int leerEnteroPositivo(Scanner scanner, String mensaje) {
        int valor;
        do {
            System.out.print(mensaje);
            valor = leerEntero(scanner);
            if (valor <= 0) {
                System.out.println("El valor debe ser mayor que cero.");
            }
        } while (valor <= 0);
        return valor;
    }

    private static double leerCalificacion(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            System.out.print("Ingresa una calificación numérica válida: ");
            scanner.next();
        }
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;
    }

    private static String leerLineaNoVacia(Scanner scanner) {
        String texto = scanner.nextLine().trim();
        while (texto.isEmpty()) {
            System.out.print("El campo no puede estar vacío. Intenta de nuevo: ");
            texto = scanner.nextLine().trim();
        }
        return texto;
    }
}