package com.datastructure.linkedlist.circly;

public class CirclyLinkedList<T> {
    private Node<T> tail;
    private int size;

    public CirclyLinkedList() {
        tail = null;
        size = 0;
    }

    // Añade al final (justo después del tail)
    public void add(T data) {
        Node<T> newNode = new Node<>(data);
        if (tail == null) {
            tail = newNode;
            tail.next = tail; // Apunta a sí mismo
        } else {
            newNode.next = tail.next; // Nuevo apunta al head
            tail.next = newNode;      // El antiguo tail apunta al nuevo nodo
            tail = newNode;           // Nuevo nodo es el tail
        }
        size++;
    }

    // Imprime la lista empezando desde head (tail.next)
    public void print() {
        if (tail == null) {
            System.out.println("Lista vacía");
            return;
        }
        Node<T> current = tail.next; // head
        do {
            System.out.print(current.data + " -> ");
            current = current.next;
        } while (current != tail.next);
        System.out.println("(circular)");
    }

    // Busca un elemento
    public boolean search(T data) {
        if (tail == null) return false;
        Node<T> current = tail.next;
        do {
            if (current.data.equals(data)) return true;
            current = current.next;
        } while (current != tail.next);
        return false;
    }

    // Elimina la primera ocurrencia de data
    public void delete(T data) {
        if (tail == null) {
            System.out.println("Lista vacía");
            return;
        }

        Node<T> current = tail.next;
        Node<T> prev = tail;
        boolean found = false;

        do {
            if (current.data.equals(data)) {
                found = true;
                break;
            }
            prev = current;
            current = current.next;
        } while (current != tail.next);

        if (!found) {
            System.out.println("Elemento " + data + " no encontrado.");
            return;
        }

        // Si solo hay un nodo
        if (current == tail && current.next == tail) {
            tail = null;
        } else {
            prev.next = current.next;
            if (current == tail) {
                tail = prev;
            }
        }
        size--;
        System.out.println("Elemento " + data + " eliminado.");
    }

    // Actualiza el primer nodo que tenga oldData por newData
    public void update(T oldData, T newData) {
        if (tail == null) {
            System.out.println("Lista vacía");
            return;
        }

        Node<T> current = tail.next;
        do {
            if (current.data.equals(oldData)) {
                current.data = newData;
                System.out.println("Elemento actualizado de " + oldData + " a " + newData);
                return;
            }
            current = current.next;
        } while (current != tail.next);

        System.out.println("Elemento " + oldData + " no encontrado para actualizar.");
    }

    public int size() {
        return size;
    }
}
