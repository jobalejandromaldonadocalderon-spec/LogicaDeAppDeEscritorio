
package com.jamc.p;

import java.util.Scanner;


public class EstructurasLineales {
    
    Scanner op = new Scanner(System.in);

    // =========================
    // METODOS DE PILAS
    // =========================

    public void pilas() {

        int[] pila = new int[5];
        int cima = -1;
        int opcion;

        do {
            System.out.println("\n--- PILAS ---");
            System.out.println("1.- Apilar");
            System.out.println("2.- Desapilar");
            System.out.println("3.- Consultar cima");
            System.out.println("4.- Mostrar pila");
            System.out.println("5.- Regresar");
            System.out.print("Elige una opcion: ");

            opcion = op.nextInt();

            switch (opcion) {

                case 1:
                    if (cima == pila.length - 1) {
                        System.out.println("Pila llena");
                    } else {
                        System.out.print("Ingresa un numero: ");
                        pila[++cima] = op.nextInt();
                        System.out.println("Elemento agregado");
                    }
                    break;

                case 2:
                    if (cima == -1) {
                        System.out.println("Pila vacia");
                    } else {
                        System.out.println("Elemento eliminado: " + pila[cima--]);
                    }
                    break;

                case 3:
                    if (cima == -1) {
                        System.out.println("Pila vacia");
                    } else {
                        System.out.println("Cima: " + pila[cima]);
                    }
                    break;

                case 4:
                    if (cima == -1) {
                        System.out.println("Pila vacia");
                    } else {
                        for (int i = cima; i >= 0; i--) {
                            System.out.println(pila[i]);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Regresando...");
                    break;

                default:
                    System.out.println("Opcion incorrecta");
            }

        } while (opcion != 5);
    }


    // =========================
    // METODOS DE COLAS
    // =========================

    public void colas() {

        int[] cola = new int[5];
        int frente = 0;
        int fin = -1;
        int opcion;

        do {
            System.out.println("\n--- COLAS ---");
            System.out.println("1.- Encolar");
            System.out.println("2.- Desencolar");
            System.out.println("3.- Consultar frente");
            System.out.println("4.- Mostrar cola");
            System.out.println("5.- Regresar");
            System.out.print("Elige una opcion: ");

            opcion = op.nextInt();

            switch (opcion) {

                case 1:
                    if (fin == cola.length - 1) {
                        System.out.println("Cola llena");
                    } else {
                        System.out.print("Ingresa un numero: ");
                        cola[++fin] = op.nextInt();
                        System.out.println("Elemento agregado");
                    }
                    break;

                case 2:
                    if (frente > fin) {
                        System.out.println("Cola vacia");
                    } else {
                        System.out.println("Elemento eliminado: " + cola[frente++]);
                    }
                    break;

                case 3:
                    if (frente > fin) {
                        System.out.println("Cola vacia");
                    } else {
                        System.out.println("Frente: " + cola[frente]);
                    }
                    break;

                case 4:
                    if (frente > fin) {
                        System.out.println("Cola vacia");
                    } else {
                        for (int i = frente; i <= fin; i++) {
                            System.out.println(cola[i]);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Regresando...");
                    break;

                default:
                    System.out.println("Opcion incorrecta");
            }

        } while (opcion != 5);
    }


    // =========================
    // METODOS DE LISTAS
    // =========================

    public void listas() {

        int[] lista = new int[10];
        int cantidad = 0;
        int opcion;
        int numero;
        int posicion;

        do {
            System.out.println("\n--- LISTAS ---");
            System.out.println("1.- Insertar");
            System.out.println("2.- Eliminar");
            System.out.println("3.- Buscar");
            System.out.println("4.- Mostrar lista");
            System.out.println("5.- Regresar");
            System.out.print("Elige una opcion: ");

            opcion = op.nextInt();

            switch (opcion) {

                case 1:
                    if (cantidad == lista.length) {
                        System.out.println("Lista llena");
                    } else {
                        System.out.print("Ingresa un numero: ");
                        numero = op.nextInt();

                        lista[cantidad] = numero;
                        cantidad++;

                        System.out.println("Elemento agregado");
                    }
                    break;

                case 2:
                    if (cantidad == 0) {
                        System.out.println("Lista vacia");
                    } else {
                        System.out.print("Posicion a eliminar (0 a "
                                + (cantidad - 1) + "): ");
                        posicion = op.nextInt();

                        if (posicion >= 0 && posicion < cantidad) {

                            for (int i = posicion; i < cantidad - 1; i++) {
                                lista[i] = lista[i + 1];
                            }

                            cantidad--;
                            System.out.println("Elemento eliminado");

                        } else {
                            System.out.println("Posicion incorrecta");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Numero que deseas buscar: ");
                    numero = op.nextInt();

                    boolean encontrado = false;

                    for (int i = 0; i < cantidad; i++) {
                        if (lista[i] == numero) {
                            System.out.println("Encontrado en posicion: " + i);
                            encontrado = true;
                            break;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Elemento no encontrado");
                    }
                    break;

                case 4:
                    if (cantidad == 0) {
                        System.out.println("Lista vacia");
                    } else {
                        for (int i = 0; i < cantidad; i++) {
                            System.out.println(lista[i]);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Regresando...");
                    break;

                default:
                    System.out.println("Opcion incorrecta");
            }

        } while (opcion != 5);
    }
}
