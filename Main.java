package org.Omar;

import java.util.Scanner;

public class Main {

    // ===== VARIABLE GLOBAL =====
    static Scanner sc = new Scanner(System.in);

    static String[] alumnos;
    static String[] materias;
    static double[][] calificaciones;
    static double[] promedios;
    static boolean[] materiasCapturadas;

    static boolean alumnosCapturados = false;

    public static void main(String[] args) {

        // ===== VARIABLES LOCALES =====
        String nombre;
        String boleta;
        String grupo;

        System.out.println("========================================");
        System.out.println("       TERCER EXAMEN DEPARTAMENTAL");
        System.out.println("========================================");

        System.out.print("Nombre completo del alumno: ");
        nombre = sc.nextLine();

        System.out.print("Numero de boleta: ");
        boleta = sc.nextLine();

        System.out.print("Grupo: ");
        grupo = sc.nextLine();

        System.out.println("\nAlumno: " + nombre);
        System.out.println("Boleta: " + boleta);
        System.out.println("Grupo: " + grupo);
        System.out.println("Proyecto: Sistema de control de calificaciones escolares");

        configurarSistema();

        int opcion;

        // ===== CICLO DO WHILE =====
        do {

            mostrarMenu();

            System.out.print("\nSelecciona una opcion: ");
            opcion = sc.nextInt();

            // ===== ESTRUCTURA SWITCH =====
            switch (opcion) {

                case 1:
                    capturarAlumnos();
                    break;

                case 0:
                    break;

                default:

                    if (opcion >= 2 && opcion < materias.length + 2) {

                        int materia = opcion - 2;

                        if (alumnosCapturados) {
                            capturarCalificaciones(materia);
                        } else {
                            System.out.println("Primero debes capturar los alumnos.");
                        }

                    } else if (opcion == materias.length + 2) {

                        mostrarCalificaciones();

                    } else if (opcion == materias.length + 3) {

                        mostrarPromedios();

                    } else if (opcion == materias.length + 4) {

                        ordenarAlumnos();

                    } else if (opcion == materias.length + 5) {

                        System.out.println("Saliendo del sistema...");

                    } else {

                        System.out.println("Opcion no valida.");

                    }

                    break;
            }

        } while (opcion != materias.length + 5);

        sc.close();
    }

    // ===== CONFIGURACION INICIAL =====
    static void configurarSistema() {

        int numAlumnos;
        int numMaterias;

        System.out.println("\n========================================");
        System.out.println("       CONFIGURACION DEL SISTEMA");
        System.out.println("========================================");

        // ===== CICLO WHILE =====
        System.out.print("Numero de alumnos: ");
        numAlumnos = sc.nextInt();

        while (numAlumnos <= 0) {
            System.out.print("Debe ser mayor que cero. Intenta nuevamente: ");
            numAlumnos = sc.nextInt();
        }

        System.out.print("Numero de materias: ");
        numMaterias = sc.nextInt();

        while (numMaterias <= 0) {
            System.out.print("Debe ser mayor que cero. Intenta nuevamente: ");
            numMaterias = sc.nextInt();
        }

        sc.nextLine();

        // ===== ARREGLOS UNIDIMENSIONALES =====
        alumnos = new String[numAlumnos];
        materias = new String[numMaterias];
        promedios = new double[numAlumnos];

        // ===== MATRIZ BIDIMENSIONAL =====
        calificaciones = new double[numAlumnos][numMaterias];

        materiasCapturadas = new boolean[numMaterias];

        // ===== CICLO FOR =====
        for (int i = 0; i < numMaterias; i++) {

            System.out.print("Nombre de la materia " + (i + 1) + ": ");
            materias[i] = sc.nextLine();

        }

        System.out.println("\nConfiguracion realizada correctamente.");
    }

    // ===== METODO PARA MOSTRAR MENU =====
    static void mostrarMenu() {

        System.out.println("\n========================================");
        System.out.println("        SISTEMA DE CALIFICACIONES");
        System.out.println("========================================");

        System.out.println("1. Capturar alumnos");

        // ===== CICLO FOR PARA MENU DINAMICO =====
        for (int i = 0; i < materias.length; i++) {

            System.out.println((i + 2) + ". Capturar calificaciones de " + materias[i]);

        }

        System.out.println((materias.length + 2) + ". Mostrar calificaciones");
        System.out.println((materias.length + 3) + ". Mostrar promedios por alumno");
        System.out.println((materias.length + 4) + ". Ordenar alumnos por promedio");
        System.out.println((materias.length + 5) + ". Salir");

        System.out.println("========================================");
    }

    // ===== METODO PARA CAPTURAR ALUMNOS =====
    static void capturarAlumnos() {

        System.out.println("\n========================================");
        System.out.println("           CAPTURA DE ALUMNOS");
        System.out.println("========================================");

        sc.nextLine();

        // ===== CICLO FOR =====
        for (int i = 0; i < alumnos.length; i++) {

            System.out.print("Nombre del alumno " + (i + 1) + ": ");
            alumnos[i] = sc.nextLine();

        }

        // ===== VARIABLE LOCAL =====
        alumnosCapturados = true;

        for (int i = 0; i < materiasCapturadas.length; i++) {
            materiasCapturadas[i] = false;
        }

        System.out.println("\nAlumnos registrados correctamente.");
    }

    // ===== METODO PARA CAPTURAR CALIFICACIONES =====
    // ===== PASO DE PARAMETROS =====
    static void capturarCalificaciones(int columna) {

        System.out.println("\n========================================");
        System.out.println("       CAPTURA DE CALIFICACIONES");
        System.out.println("              " + materias[columna]);
        System.out.println("========================================");

        // ===== CICLO FOR =====
        for (int i = 0; i < alumnos.length; i++) {

            double calificacion;

            System.out.print("Calificacion de " + alumnos[i] + ": ");
            calificacion = sc.nextDouble();

            // ===== CICLO WHILE =====
            while (calificacion < 0 || calificacion > 10) {

                System.out.print("Calificacion invalida. Ingresa de 0 a 10: ");
                calificacion = sc.nextDouble();

            }

            // ===== MATRIZ BIDIMENSIONAL =====
            calificaciones[i][columna] = calificacion;

        }

        materiasCapturadas[columna] = true;

        System.out.println("\nCalificaciones registradas correctamente.");
    }

    // ===== METODO PARA VERIFICAR CAPTURAS =====
    static boolean verificarCalificaciones() {

        if (!alumnosCapturados) {
            System.out.println("Primero debes capturar los alumnos.");
            return false;
        }

        // ===== CICLO FOR =====
        for (int i = 0; i < materiasCapturadas.length; i++) {

            if (!materiasCapturadas[i]) {
                System.out.println("Faltan calificaciones de: " + materias[i]);
                return false;
            }

        }

        return true;
    }

    // ===== METODO PARA MOSTRAR CALIFICACIONES =====
    static void mostrarCalificaciones() {

        if (!verificarCalificaciones()) {
            return;
        }

        System.out.println("\n=====================================================");
        System.out.println("                 CALIFICACIONES");
        System.out.println("=====================================================");

        System.out.printf("%-15s", "Alumno");

        // ===== CICLO FOR =====
        for (int i = 0; i < materias.length; i++) {

            System.out.printf("%-15s", materias[i]);

        }

        System.out.println();

        // ===== CICLO FOR ANIDADO =====
        for (int i = 0; i < alumnos.length; i++) {

            System.out.printf("%-15s", alumnos[i]);

            for (int j = 0; j < materias.length; j++) {

                System.out.printf("%-15.2f", calificaciones[i][j]);

            }

            System.out.println();
        }

        System.out.println("=====================================================");
    }

    // ===== METODO PARA CALCULAR PROMEDIOS =====
    static void calcularPromedios() {

        // ===== CICLO FOR =====
        for (int i = 0; i < alumnos.length; i++) {

            double suma = 0;

            // ===== CICLO FOR ANIDADO =====
            for (int j = 0; j < materias.length; j++) {

                suma = suma + calificaciones[i][j];

            }

            // ===== OPERACIONES ARITMETICAS =====
            promedios[i] = suma / materias.length;

        }
    }

    // ===== METODO PARA MOSTRAR PROMEDIOS =====
    static void mostrarPromedios() {

        if (!verificarCalificaciones()) {
            return;
        }

        calcularPromedios();

        System.out.println("\n========================================");
        System.out.println("          PROMEDIOS POR ALUMNO");
        System.out.println("========================================");

        System.out.printf("%-20s %s\n", "Alumno", "Promedio");

        // ===== CICLO FOR =====
        for (int i = 0; i < alumnos.length; i++) {

            System.out.printf("%-20s %.2f\n", alumnos[i], promedios[i]);

        }

        System.out.println("========================================");
    }

    // ===== METODO PARA ORDENAR ALUMNOS =====
    // ===== ORDENAMIENTO BURBUJA =====
    static void ordenarAlumnos() {

        if (!verificarCalificaciones()) {
            return;
        }

        calcularPromedios();

        String auxNombre;
        double auxPromedio;
        double auxCalificacion;

        // ===== CICLOS FOR ANIDADOS =====
        for (int i = 0; i < alumnos.length - 1; i++) {

            for (int j = 0; j < alumnos.length - 1 - i; j++) {

                // ===== ESTRUCTURA IF =====
                if (promedios[j] < promedios[j + 1]) {

                    // ===== INTERCAMBIO DE NOMBRES =====
                    auxNombre = alumnos[j];
                    alumnos[j] = alumnos[j + 1];
                    alumnos[j + 1] = auxNombre;

                    // ===== INTERCAMBIO DE PROMEDIOS =====
                    auxPromedio = promedios[j];
                    promedios[j] = promedios[j + 1];
                    promedios[j + 1] = auxPromedio;

                    // ===== INTERCAMBIO DE CALIFICACIONES =====
                    for (int k = 0; k < materias.length; k++) {

                        auxCalificacion = calificaciones[j][k];

                        calificaciones[j][k] = calificaciones[j + 1][k];

                        calificaciones[j + 1][k] = auxCalificacion;

                    }

                }

            }

        }

        System.out.println("\n===============================================================");
        System.out.println("              ALUMNOS ORDENADOS POR PROMEDIO");
        System.out.println("===============================================================");

        System.out.printf("%-15s", "Alumno");

        // ===== CICLO FOR =====
        for (int i = 0; i < materias.length; i++) {

            System.out.printf("%-15s", materias[i]);

        }

        System.out.printf("%-12s\n", "Promedio");

        System.out.println("---------------------------------------------------------------");

        // ===== CICLO FOR PARA MOSTRAR RESULTADOS =====
        for (int i = 0; i < alumnos.length; i++) {

            System.out.printf("%-15s", alumnos[i]);

            for (int j = 0; j < materias.length; j++) {

                System.out.printf("%-15.2f", calificaciones[i][j]);

            }

            System.out.printf("%-12.2f\n", promedios[i]);

        }

        System.out.println("===============================================================");

        System.out.println("Alumnos ordenados correctamente.");
    }
}