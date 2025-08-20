package com.devsenior.cgil;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ejemplo2();
    }

    public static void ejemplo1() {
        Scanner scanner = new Scanner(System.in);
        boolean lecturaExitosa = false;

        do {
            try {

                System.out.println("Ingrese un numerador: ");
                int numerador = scanner.nextInt();

                System.out.println("Ingrese un denominador: ");
                int denominador = scanner.nextInt();

                int resultado = numerador / denominador;
                System.out.println("El resultado de la division es: " + resultado);
                lecturaExitosa = true;
            } catch (ArithmeticException e) {
                System.out.println("Error: La division por cero no es posible");
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Error: Entrada no valida, Por favor, ingrese numeros enteros.");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
            }
        } while (!lecturaExitosa);

        scanner.close();
    }

    public static void ejemplo2() throws DivisionInvalidaException {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese un numerador: ");
        int numerador = scanner.nextInt();

        System.out.println("Ingrese un denominador: ");
        int denominador = scanner.nextInt();

        if (denominador == 0) {
            throw new DivisionInvalidaException("El denominador no puede ser cero.");
        }

        int resultado = numerador / denominador;
        System.out.println("El resultado de la division es: " + resultado);

    }
}