package com.datastructure.linkedlist.stack;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Menú general estructuras ---");
            System.out.println("1. Lista Simple");
            System.out.println("2. Lista Doble");
            System.out.println("3. Lista Circular");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    com.datastructure.linkedlist.singly.Main.menuSingly();
                    break;
                case 2:
                    com.datastructure.linkedlist.doubly.Main.menuDoubly();
                    break;
                case 3:
                    com.datastructure.linkedlist.circly.Main.menuCircly();
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (choice != 0);

        sc.close();
    }
}
