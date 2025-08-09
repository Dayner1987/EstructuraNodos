package com.datastructure.linkedlist.singly;

import java.util.Scanner;

public class Main {
    public static void menuSingly() {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        Scanner sc = new Scanner(System.in);
        int option;

        do {
            System.out.println("\n--- Menú Lista Simple ---");
            System.out.println("1. Agregar");
            System.out.println("2. Imprimir");
            System.out.println("3. Buscar");
            System.out.println("4. Eliminar");
            System.out.println("5. Actualizar");
            System.out.println("0. Volver");
            System.out.print("Elige una opción: ");

            option = sc.nextInt();

            switch(option) {
                case 1:
                    System.out.print("Número a agregar: ");
                    int data = sc.nextInt();
                    list.add(data);
                    System.out.println("Agregado.");
                    break;
                case 2:
                    list.print();
                    break;
                case 3:
                    System.out.print("Número a buscar: ");
                    int buscar = sc.nextInt();
                    System.out.println(list.search(buscar) ? "Encontrado" : "No encontrado");
                    break;
                case 4:
                    System.out.print("Número a eliminar: ");
                    int eliminar = sc.nextInt();
                    list.delete(eliminar);
                    break;
                case 5:
                    System.out.print("Número a actualizar (viejo): ");
                    int viejo = sc.nextInt();
                    System.out.print("Nuevo número: ");
                    int nuevo = sc.nextInt();
                    list.update(viejo, nuevo);
                    break;
                case 0:
                    System.out.println("Volviendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (option != 0);
    }
}
