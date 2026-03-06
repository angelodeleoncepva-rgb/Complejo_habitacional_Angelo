import java.util.Random;
import java.util.Scanner;

public class Complejo_Habitacional_Angelo {

    static final int TORRES = 7;
    static final int PISOS = 20;
    static final int APTOS = 6;

    static int[][][] habitantes = new int[TORRES][PISOS][APTOS];
    static boolean[][][] disponible = new boolean[TORRES][PISOS][APTOS];

    static Random random = new Random();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion;

        generarDatos();

        do {
            mostrarMenu();
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    mostrarPromedioPorPiso();
                    break;
                case 2:
                    mostrarTotalHabitantes();
                    break;
                case 3:
                    mostrarPromedioPorTorre();
                    break;
                case 4:
                    mostrarDisponibles();
                    break;
                case 5:
                    System.out.println("Ha salido del sistema, pase buenas.");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 5);

        sc.close();
    }

    public static void generarDatos() {

        for (int t = 0; t < TORRES; t++) {
            for (int p = 0; p < PISOS; p++) {
                for (int a = 0; a < APTOS; a++) {

                    habitantes[t][p][a] = random.nextInt(6);
                    disponible[t][p][a] = random.nextBoolean();
                }
            }
        }
    }

    public static void mostrarMenu() {

        System.out.println("\n==================================");
        System.out.println("   SISTEMA COMPLEJO HABITACIONAL  ");
        System.out.println("==================================");
        System.out.println("1. Promedio por piso");
        System.out.println("2. Total habitantes");
        System.out.println("3. Promedio por torre");
        System.out.println("4. Apartamentos disponibles");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");
    }

    public static void mostrarPromedioPorPiso() {

        System.out.println("\nPROMEDIO POR PISO (Redondeado)");

        for (int t = 0; t < TORRES; t++) {
            for (int p = 0; p < PISOS; p++) {

                int suma = 0;

                for (int a = 0; a < APTOS; a++) {
                    suma += habitantes[t][p][a];
                }

                double promedio = (double) suma / APTOS;
                int promedioFinal = (int) Math.round(promedio);

                System.out.println("Torre " + (t+1) +
                        " Piso " + (p+1) +
                        " Promedio: " + promedioFinal);
            }
        }
    }

    public static void mostrarTotalHabitantes() {

        int total = 0;

        for (int t = 0; t < TORRES; t++) {
            for (int p = 0; p < PISOS; p++) {
                for (int a = 0; a < APTOS; a++) {
                    total += habitantes[t][p][a];
                }
            }
        }

        System.out.println("Total de habitantes: " + total);
    }

    public static void mostrarPromedioPorTorre() {

        System.out.println("\n========================================");
        System.out.println("         PROMEDIO POR TORRE ");
        System.out.println("========================================");
        System.out.println("| Torre | Total Habitantes  | Promedio |");
        System.out.println("----------------------------------------");

        for (int t = 0; t < TORRES; t++) {

            int suma = 0;

            for (int p = 0; p < PISOS; p++) {
                for (int a = 0; a < APTOS; a++) {
                    suma += habitantes[t][p][a];
                }
            }

            double promedio = (double) suma / (PISOS * APTOS);
            int promedioFinal = (int) Math.round(promedio);

            System.out.printf("|  %3d  |       %3d        |    %3d    |\n",
                    (t + 1), suma, promedioFinal);
        }

        System.out.println("----------------------------------------");
    }

    public static void mostrarDisponibles() {

        int contador = 0;

        for (int t = 0; t < TORRES; t++) {
            for (int p = 0; p < PISOS; p++) {
                for (int a = 0; a < APTOS; a++) {

                    if (disponible[t][p][a]) {
                        contador++;
                        System.out.println("Torre " + (t+1) +
                                " Piso " + (p+1) +
                                " Apto " + (a+1));
                    }
                }
            }
        }

        System.out.println("Total disponibles: " + contador);
    }
}