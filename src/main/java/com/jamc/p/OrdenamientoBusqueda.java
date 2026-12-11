
package com.jamc.p;


public class OrdenamientoBusqueda {
    

    // =========================
    // ORDENAR LISTA
    // =========================

    public void ordenar(int[] numeros) {

        int auxiliar;

        for (int i = 0; i < numeros.length - 1; i++) {

            for (int j = 0; j < numeros.length - 1 - i; j++) {

                if (numeros[j] > numeros[j + 1]) {

                    auxiliar = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = auxiliar;
                }
            }
        }
    }


    // =========================
    // BUSQUEDA SECUENCIAL
    // =========================

    public int busquedaSecuencial(int[] numeros, int valor) {

        for (int i = 0; i < numeros.length; i++) {

            if (numeros[i] == valor) {
                return i;
            }
        }

        return -1;
    }


    // =========================
    // BUSQUEDA BINARIA
    // =========================

    public int busquedaBinaria(int[] numeros, int valor) {

        int inicio = 0;
        int fin = numeros.length - 1;

        while (inicio <= fin) {

            int medio = (inicio + fin) / 2;

            if (numeros[medio] == valor) {
                return medio;
            }

            if (valor < numeros[medio]) {
                fin = medio - 1;
            } else {
                inicio = medio + 1;
            }
        }

        return -1;
    }


    // =========================
    // MOSTRAR LISTA
    // =========================

    public void mostrar(int[] numeros) {

        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }

        System.out.println();
    }


    // =========================
    // MENU DE ORDENAMIENTO
    // Y BUSQUEDA
    // =========================

    public void menuOrdenamiento(java.util.Scanner op) {

        int cantidad;
        int valor;
        int resultado;
        int opcion;

        System.out.print("Cuantos numeros deseas ingresar: ");
        cantidad = op.nextInt();

        while (cantidad <= 0) {
            System.out.print("Ingresa una cantidad mayor que cero: ");
            cantidad = op.nextInt();
        }

        int[] numeros = new int[cantidad];

        for (int i = 0; i < cantidad; i++) {
            System.out.print("Ingresa el numero " + (i + 1) + ": ");
            numeros[i] = op.nextInt();
        }

        do {

            System.out.println("\n--- ORDENAMIENTO Y BUSQUEDA ---");
            System.out.println("1.- Ordenar lista de numeros");
            System.out.println("2.- Busqueda secuencial");
            System.out.println("3.- Busqueda binaria");
            System.out.println("4.- Regresar");
            System.out.print("Elige una opcion: ");

            opcion = op.nextInt();

            switch (opcion) {

                case 1:

                    ordenar(numeros);

                    System.out.println("Lista ordenada:");
                    mostrar(numeros);

                    break;

                case 2:

                    System.out.print("Numero que deseas buscar: ");
                    valor = op.nextInt();

                    resultado = busquedaSecuencial(numeros, valor);

                    if (resultado != -1) {
                        System.out.println("Numero encontrado en la posicion: " + resultado);
                    } else {
                        System.out.println("Numero no encontrado");
                    }

                    break;

                case 3:

                    // La busqueda binaria necesita
                    // que los numeros esten ordenados

                    ordenar(numeros);

                    System.out.print("Numero que deseas buscar: ");
                    valor = op.nextInt();

                    resultado = busquedaBinaria(numeros, valor);

                    if (resultado != -1) {
                        System.out.println("Numero encontrado en la posicion: " + resultado);
                    } else {
                        System.out.println("Numero no encontrado");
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
