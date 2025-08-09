package com.datastructure.linkedlist.doubly;

public class DoublyLinkedList<T> {
    private Node<T> head;
    private Node<T> tail;
    private int size;

    public DoublyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    // Añade al final de la lista
    public void add(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }

    // Imprime la lista desde head hasta tail
    public void print() {
        Node<T> current = head;
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }
        System.out.println("null");
    }

    // Busca si data existe en la lista
    public boolean search(T data) {
        Node<T> current = head;
        while (current != null) {
            if (current.data.equals(data)) return true;
            current = current.next;
        }
        return false;
    }

    // Elimina la primera ocurrencia de data
    public void delete(T data) {
        Node<T> current = head;
        while (current != null) {
            if (current.data.equals(data)) {
                if (current == head) {
                    head = head.next;
                    if (head != null) head.prev = null;
                    else tail = null; // lista quedó vacía
                } else if (current == tail) {
                    tail = tail.prev;
                    tail.next = null;
                } else {
                    current.prev.next = current.next;
                    current.next.prev = current.prev;
                }
                size--;
                System.out.println("Elemento " + data + " eliminado.");
                return;
            }
            current = current.next;
        }
        System.out.println("Elemento " + data + " no encontrado.");
    }

    // Actualiza el primer nodo que tenga oldData por newData
    public void update(T oldData, T newData) {
        Node<T> current = head;
        while (current != null) {
            if (current.data.equals(oldData)) {
                current.data = newData;
                System.out.println("Elemento actualizado de " + oldData + " a " + newData);
                return;
            }
            current = current.next;
        }
        System.out.println("Elemento " + oldData + " no encontrado para actualizar.");
    }

    // Retorna el tamaño actual de la lista
    public int size() {
        return size;
    }
}
