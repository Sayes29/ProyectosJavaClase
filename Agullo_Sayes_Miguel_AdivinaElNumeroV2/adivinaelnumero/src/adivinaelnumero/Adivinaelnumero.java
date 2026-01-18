package adivinaelnumero;

import java.util.Random;
import java.util.Scanner;

public class Adivinaelnumero {

    static int intentos;
    static int numeroDeCifras;
    static int partidasJugadas = 0;
    static int partidasGanadas = 0;
    static int partidasPerdidas = 0;

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        establecerValoresIniciales();

        do {
            opcion = menu();
            switch (opcion) {
                case 1:
                    configurar();
                    break;
                case 2:
                    jugar();
                    break;
                case 3:
                    mostrarEstadisticas();
                    break;
                case 4:
                    mostrarReglas();
                    break;
                case 0:
                    System.out.println("FIN DE PROGRAMA");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } while (opcion != 0);
    }

    static void establecerValoresIniciales() {
        Random rand = new Random();

        if (rand.nextInt(2) == 0) {
            numeroDeCifras = 3;
            intentos = 5;
        } else {
            numeroDeCifras = 4;
            intentos = 7;
        }
    }

    static int menu() {
        System.out.println("\n1 -> Configurar");
        System.out.println("2 -> Jugar");
        System.out.println("3 -> Estadísticas");
        System.out.println("4 -> Reglas del juego");
        System.out.println("0 -> FIN");
        System.out.print("Opción: ");

        return sc.nextInt();
    }

    static void configurar() {
        System.out.println("\n***** Configuración del Juego *****");

        do {
            System.out.print("Introduce número máximo de cifras (>= 3 y <= 6): ");
            numeroDeCifras = sc.nextInt();

            if (numeroDeCifras < 3 || numeroDeCifras > 6) {
                System.out.println("Error. Debe estar entre 3 y 6.");
            }
        } while (numeroDeCifras < 3 || numeroDeCifras > 6);

        do {
            System.out.print("Introduce número de intentos (>= 2): ");
            intentos = sc.nextInt();

            if (intentos < 2) {
                System.out.println("Error. Debe ser al menos 2.");
            }
        } while (intentos < 2);
    }

    static int generarNumeroSecreto() {
        int max = (int) Math.pow(10, numeroDeCifras) - 1;
        int min = (int) Math.pow(10, numeroDeCifras - 1);

        return (int) (Math.random() * (max - min + 1)) + min;
    }

    static void jugar() {
        int numeroSecreto = generarNumeroSecreto();

        System.out.println("\nDebes adivinar un número de " + numeroDeCifras +
                " cifras en un máximo de " + intentos + " intentos");

        boolean acertado = false;

        for (int i = 1; i <= intentos && !acertado; i++) {
            if (i == intentos) {
                System.out.print("Último intento: ");
            } else {
                System.out.print("Intento " + i + ": ");
            }

            int numeroUsuario = sc.nextInt();

            int cantidadCifras = contarCifras(numeroUsuario);
            if (cantidadCifras != numeroDeCifras) {
                System.out.print("-->> Debe introducir un número de " + numeroDeCifras + " cifras: ");
                i--;
                continue;
            }

            if (numeroUsuario == numeroSecreto) {
                System.out.println("Lo has acertado!!!");
                acertado = true;
                partidasGanadas++;
            } else {
                compararCifras(numeroUsuario, numeroSecreto);
            }
        }

        if (!acertado) {
            System.out.println("Has perdido!! El número era el " + numeroSecreto);
            partidasPerdidas++;
        }

        partidasJugadas++;
    }

    static int contarCifras(int numero) {
        if (numero == 0) return 1;

        int contador = 0;
        while (numero > 0) {
            numero /= 10;
            contador++;
        }
        return contador;
    }


    static void compararCifras(int numeroUsuario, int numeroSecreto) {
        int divisor = (int) Math.pow(10, numeroDeCifras - 1);

        for (int i = 0; i < numeroDeCifras; i++) {
            int cifraUsuario = numeroUsuario / divisor;
            int cifraSecreta = numeroSecreto / divisor;

            if (cifraUsuario == cifraSecreta) {
                System.out.print(cifraUsuario);
            } else if (cifraUsuario > cifraSecreta) {
                System.out.print("<"); 
            } else {
                System.out.print(">"); 
            }

            numeroUsuario %= divisor;
            numeroSecreto %= divisor;
            divisor /= 10;
        }
        System.out.println();
    }

    static void mostrarEstadisticas() {
        System.out.println("\n===== STATS ====");
        System.out.println("Partidas jugadas: " + partidasJugadas);
        System.out.println("Partidas ganadas: " + partidasGanadas);
        System.out.println("Partidas perdidas: " + partidasPerdidas);

        if (partidasJugadas > 0) {
            double porcentajeGanadas = (partidasGanadas * 100.0) / partidasJugadas;
            double porcentajePerdidas = (partidasPerdidas * 100.0) / partidasJugadas;
            System.out.printf("Porcentaje de aciertos: %.2f%%\n", porcentajeGanadas);
            System.out.printf("Porcentaje de fallos: %.2f%%\n", porcentajePerdidas);
        } else {
            System.out.println("Aún no has jugado ninguna partida.");
        }
    }

    static void mostrarReglas() {
        System.out.println("\n===== REGLAS DEL JUEGO =====");
        System.out.println("El ordenador piensa un número de " + numeroDeCifras + " cifras.");
        System.out.println("Tienes " + intentos + " intentos para adivinarlo.");
        System.out.println("\nPistas:");
        System.out.println("  > = Tu cifra es MENOR que la del número secreto");
        System.out.println("  < = Tu cifra es MAYOR que la del número secreto");
        System.out.println(" numero = Has acertado esa cifra");
    }
}
