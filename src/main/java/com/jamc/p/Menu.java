

package com.jamc.p;

import java.util.Scanner;


public class Menu {
    public static void main(String[] args) {
        Scanner op=new Scanner(System.in);
        EstructurasLineales es=new EstructurasLineales();
        EstructurasNoLineales no=new EstructurasNoLineales();
        OrdenamientoBusqueda or=new OrdenamientoBusqueda();
        
        boolean salir=false;
        boolean regresar=false;
        int opcion;
        
        while (!salir) {
            System.out.println("BIENBENIDO");
            System.out.println("Ingrese una opcion");
            System.out.println("1.-Estructuras Lineales");
            System.out.println("2.-Estructuras No Lineales");
            System.out.println("3.-Ordenamiento y Busquesa");
            System.out.println("4.-Salir");
            opcion=op.nextInt();
            op.nextLine();
            
            switch (opcion) {
                //Estructuras Lineales
                case 1:
                    while (!regresar) {
                        System.out.println("-------------------");
                        System.out.println("Estructuras Lineales");
                        System.out.println("Ingrese una Opccion");
                        System.out.println("1.-Pilas");
                        System.out.println("2.-Colas");
                        System.out.println("3.-Listas");
                        System.out.println("4.-Salir");
                        
                        opcion=op.nextInt();
                        switch (opcion) {
                            case 1:
                                System.out.println("--------------------");
                                es.pilas();
                                break;
                                
                            case 2:
                                System.out.println("---------------------");
                                es.colas();
                                break;
                                
                            case 3:
                                System.out.println("---------------------");
                                es.listas();
                                break;
                                
                            case 4:
                                regresar=true;
                                System.out.println("REGRESANDO AL MENU PRINCIPAL...");
                                break;
                                
                            default:
                                System.out.println("Incorrecto Ingrese una opcion correcta");
                        }
                        
                    }
                    break;
                    
                    //Estructuras No Lineales
                case 2:
                   no.arboles(op);
                    break;
                    
                case 3:
                    or.menuOrdenamiento(op);
                    break;
                    
                case 4:
                    salir=true;
                    System.out.println("SALIENDO...");
                    break;
                default:
                    System.out.println("Icorrecto Ingrese lo que se indica");
            }
        }
    }
}
