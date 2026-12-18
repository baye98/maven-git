package com.exemple;

/** Calculatrice de démonstration : Jenkins la récupère depuis GitHub, la compile, la teste et produit un .jar. */
public class Calculatrice {

    public static int additionner(int a, int b) {
        return a + b;
    }

    public static int soustraire(int a, int b) {
        return a - b;
    }

    public static int multiplier(int a, int b) {
        return a * b;
    }

    /** Division entière ; refuse la division par zéro. */
    public static int diviser(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division par zéro impossible");
        }
        return a / b;
    }

    public static void main(String[] args) {
        System.out.println("Calculatrice construite par Jenkins depuis le dépôt distant");
        System.out.println("6 + 3 = " + additionner(6, 3));
        System.out.println("6 - 3 = " + soustraire(6, 3));
        System.out.println("6 x 3 = " + multiplier(6, 3));
        System.out.println("6 / 3 = " + diviser(6, 3));
    }
}
