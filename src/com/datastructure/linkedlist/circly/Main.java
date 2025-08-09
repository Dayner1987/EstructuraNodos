package com.datastructure.linkedlist.circly;

import java.util.Scanner;

public class Main {
    public static void menuCircly() {
        {
            CirclyLinkedList<Integer> list = new CirclyLinkedList<>();
            Scanner sc = new Scanner(System.in);
            int option;

            do {
                System.out.println("\n--- Menú Lista Circular (Cricly) ---");
                System.out.println("1. Agregar elemento");
                System.out.println("2. Imprimir lista");
                System.out.println("3. Buscar elemento");
                System.out.println("4. Eliminar elemento");
                System.out.println("5. Actualizar elemento");
                System.out.println("0. Salir");
                System.out.print("Selecciona una opción: ");

                option = sc.nextInt();

                switch (option) {
                    case 1:
                        System.out.print("Ingresa número a agregar: ");
                        int addData = sc.nextInt();
                        list.add(addData);
                        System.out.println("Elemento agregado.");
                        break;
                    case 2:
                        System.out.println("Lista actual:");
                        list.print();
                        break;
                    case 3:
                        System.out.print("Número a buscar: ");
                        int searchData = sc.nextInt();
                        boolean found = list.search(searchData);
                        System.out.println(found ? "Elemento encontrado." : "Elemento no encontrado.");
                        break;
                    case 4:
                        System.out.print("Número a eliminar: ");
                        int delData = sc.nextInt();
                        list.delete(delData);
                        break;
                    case 5:
                        System.out.print("Número a actualizar (viejo): ");
                        int oldData = sc.nextInt();
                        System.out.print("Nuevo número: ");
                        int newData = sc.nextInt();
                        list.update(oldData, newData);
                        break;
                    case 0:
                        System.out.println("Saliendo...");
                        break;
                    default:
                        System.out.println("Opción inválida. Intenta otra vez.");
                }
            } while (option != 0);

            sc.close();
        }
    }
}
