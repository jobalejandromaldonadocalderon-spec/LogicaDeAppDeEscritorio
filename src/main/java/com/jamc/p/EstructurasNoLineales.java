
package com.jamc.p;


public class EstructurasNoLineales {
    
    // Nodo del arbol
    class Nodo {
        int dato;
        Nodo izquierdo;
        Nodo derecho;

        public Nodo(int dato) {
            this.dato = dato;
            izquierdo = null;
            derecho = null;
        }
    }

    // Raiz del arbol
    Nodo raiz = null;


    // =========================
    // INSERTAR
    // =========================

    public Nodo insertar(Nodo actual, int valor) {

        if (actual == null) {
            return new Nodo(valor);
        }

        if (valor < actual.dato) {
            actual.izquierdo = insertar(actual.izquierdo, valor);
        } else if (valor > actual.dato) {
            actual.derecho = insertar(actual.derecho, valor);
        } else {
            System.out.println("El valor ya existe");
        }

        return actual;
    }


    // =========================
    // BUSCAR
    // =========================

    public boolean buscar(Nodo actual, int valor) {

        if (actual == null) {
            return false;
        }

        if (actual.dato == valor) {
            return true;
        }

        if (valor < actual.dato) {
            return buscar(actual.izquierdo, valor);
        } else {
            return buscar(actual.derecho, valor);
        }
    }


    // =========================
    // RECORRIDO INORDEN
    // =========================

    public void inorden(Nodo actual) {

        if (actual != null) {
            inorden(actual.izquierdo);
            System.out.print(actual.dato + " ");
            inorden(actual.derecho);
        }
    }


    // =========================
    // RECORRIDO PREORDEN
    // =========================

    public void preorden(Nodo actual) {

        if (actual != null) {
            System.out.print(actual.dato + " ");
            preorden(actual.izquierdo);
            preorden(actual.derecho);
        }
    }


    // =========================
    // RECORRIDO POSTORDEN
    // =========================

    public void postorden(Nodo actual) {

        if (actual != null) {
            postorden(actual.izquierdo);
            postorden(actual.derecho);
            System.out.print(actual.dato + " ");
        }
    }


    // =========================
    // MENU DE ARBOLES
    // =========================

    public void arboles(java.util.Scanner op) {

        int opcion;
        int valor;

        do {

            System.out.println("\n--- ARBOLES BINARIOS ---");
            System.out.println("1.- Insertar valor");
            System.out.println("2.- Buscar valor");
            System.out.println("3.- Mostrar recorridos");
            System.out.println("4.- Regresar");
            System.out.print("Elige una opcion: ");

            opcion = op.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Ingresa el valor: ");
                    valor = op.nextInt();

                    raiz = insertar(raiz, valor);

                    System.out.println("Operacion terminada");
                    break;

                case 2:
                    System.out.print("Ingresa el valor a buscar: ");
                    valor = op.nextInt();

                    if (buscar(raiz, valor)) {
                        System.out.println("Valor encontrado");
                    } else {
                        System.out.println("Valor no encontrado");
                    }
                    break;

                case 3:
                    if (raiz == null) {
                        System.out.println("El arbol esta vacio");
                    } else {

                        System.out.print("Inorden: ");
                        inorden(raiz);

                        System.out.print("\nPreorden: ");
                        preorden(raiz);

                        System.out.print("\nPostorden: ");
                        postorden(raiz);

                        System.out.println();
                    }
                    break;

                case 4:
                    System.out.println("Regresando al menu anterior...");
                    break;

                default:
                    System.out.println("Opcion incorrecta");
            }

        } while (opcion != 4);
    }
}
