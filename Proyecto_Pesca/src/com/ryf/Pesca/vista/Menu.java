package com.ryf.Pesca.vista;

import java.util.Scanner;

import com.ryf.Pesca.controlador.PescaApp;
import com.ryf.Pesca.modelo.Concurso;
import com.ryf.Pesca.modelo.Participante;
import com.ryf.Pesca.modelo.Premio;

import Repositorio.ConcursoRepositorio;

public class Menu {
	
    private static Scanner scanner = new Scanner(System.in);
    
   
    
    public static void mostrarMenuPrincipal() {
        int opcion = 0;
        
        do {
            System.out.println("\n--- GESTIÓN DEL COTO DE PESCA ---");
            System.out.println("1. Creación de concurso");
            System.out.println("2. Periodo de Inscripción");
            System.out.println("3. Periodo de Pesca");
            System.out.println("4. Periodo de Premios");
            System.out.println("5. Consultas Finales");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = scanner.nextInt();
                scanner.nextLine(); 

                switch (opcion) {
                    case 1:
                        CreacionConcurso();
                        break;
                    case 2:
                        menuIncripcion();
                        break;
                    case 3:
                        menuPesca();
                        break;
                    case 4:
                        menuPremios();
                        break;
                    case 5:
                        ConsultasFinales();
                        break;
                    case 6:
                        System.out.println("Saliendo del programa...");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (Exception e) {
                System.out.println("Error: Debes ingresar un número válido.");
                scanner.nextLine(); // Limpia la entrada incorrecta
            }

        } while (opcion != 6);
    }

    
    public static void CreacionConcurso() {
        boolean salir = false;
        
        while(!salir){
            // Muestra el menú de concurso
            System.out.println("\n--- MENÚ CONCURSO ---");
            System.out.println("1. Crear Concurso");
            System.out.println("2. Eliminar concurso");
            System.out.println("3. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            try {
            	int opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar el buffer del scanner

                switch (opcion) {
                    case 1:
                        PescaApp.InicioConcurso(); // Lógica para crear un concurso
                        break;
                    case 2:
                        Concurso.borrarArchivo(); // Lógica para eliminar un concurso
                        break;
                    case 3:
                        salir = true; // Salir del menú de concurso
                        System.out.println("Volviendo al menú principal...");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (Exception e) {
                System.out.println("Error: Debes ingresar un número válido.");
                scanner.nextLine(); // Limpiar la entrada incorrecta
            }
        }  
    }

      
    
    
    public static void menuIncripcion() {
        boolean salir = false;

        while (!salir) {
            // Muestra el menú de inscripción
            System.out.println("\n--- MENÚ DE INSCRIPCIÓN ---");
            System.out.println("1. Dar de alta participantes");
            System.out.println("2. Leer participantes del archivo");
            System.out.println("3. Mostrar la categoría del participante");
            System.out.println("4. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            try {
                int opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar el buffer del scanner

                switch (opcion) {
                    case 1:
                        PescaApp.altaParticipantes(); // Lógica para dar de alta participantes
                        break;
                    case 2:
                        Participante.lecturaParticipantes(); // Lógica para leer participantes
                        break;
                    case 3:
                    	ConcursoRepositorio.mostrarCategoriasFichero(); // Lógica para mostrar categorías
                        break;
                    case 4:
                        salir = true; // Salir del menú de inscripción
                        System.out.println("Volviendo al menú principal...");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (Exception e) {
                System.out.println("Error: Debes ingresar un número válido.");
                scanner.nextLine(); // Limpiar la entrada incorrecta
            }
        }
    }

    public static void menuPesca() {
        boolean salir = false;

        while (!salir) {
            // Muestra el menú de pesca
            System.out.println("\n--- MENÚ PESCA ---");
            System.out.println("1. Pescar");
            System.out.println("2. Liberar pez");
            System.out.println("3. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            try {
                int opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar el buffer del scanner

                switch (opcion) {
                    case 1:
                        PescaApp.iniciarPesca(); // Lógica para iniciar la pesca
                        break;
                    case 2:
                    	ConcursoRepositorio.eliminarCapturasPorNombre(); // Lógica para liberar pez
                        break;
                    case 3:
                        salir = true; // Salir del menú de pesca
                        System.out.println("Volviendo al menú principal...");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (Exception e) {
                System.out.println("Error: Debes ingresar un número válido.");
                scanner.nextLine(); // Limpiar la entrada incorrecta
            }
        }
    }
    
    
    
    
    public static void menuPremios() {
        boolean salir = false;

        while (!salir) {
            // Muestra el menú de premios
            System.out.println("\n--- MENÚ PREMIOS ---");
            System.out.println("1. Premio por categoría");
            System.out.println("2. Premio por Peso Total");
            System.out.println("3. Premio por Pieza más Grande");
            System.out.println("4. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            try {
                int opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar el buffer del scanner

                switch (opcion) {
                    case 1:
                        PescaApp.asignarPremiosCategorias(); // Lógica para asignar premios por categoría
                        break;
                    case 2:
                        PescaApp.asignarPremioMayorPeso(); // Lógica para asignar premio por mayor peso
                        break;
                    case 3:
                        PescaApp.asignarPremioPezMasGrande(); // Lógica para asignar premio por pieza más grande
                        break;
                    case 4:
                        salir = true; // Salir del menú de premios
                        System.out.println("Volviendo al menú principal...");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (Exception e) {
                System.out.println("Error: Debes ingresar un número válido.");
                scanner.nextLine(); // Limpiar la entrada incorrecta
            }
        }
    }
    
    
    public static void ConsultasFinales() {
        boolean salir = false;

        while (!salir) {
            // Muestra el menú de consultas finales
            System.out.println("\n--- CONSULTAS FINALES ---");
            System.out.println("1. Mostrar los premios");
            System.out.println("2. Opciones de Filtrado y Búsqueda");
            System.out.println("3. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            try {
                int opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar el buffer del scanner

                switch (opcion) {
                    case 1:
                        Premio.mostrarPremios(); // Lógica para mostrar los premios
                        break;
                    case 2:
                        FiltradoyBusqueda(); // Lógica para opciones de filtrado y búsqueda
                        break;
                    case 3:
                        salir = true; // Salir del menú de consultas finales
                        System.out.println("Volviendo al menú principal...");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (Exception e) {
                System.out.println("Error: Debes ingresar un número válido.");
                scanner.nextLine(); // Limpiar la entrada incorrecta
            }
        }
       
    }
    
    public static void FiltradoyBusqueda() {
        boolean salir = false;

        while (!salir) {
            // Muestra el menú de filtrado y búsqueda
            System.out.println("\n--- MENÚ DE FILTRADO Y BÚSQUEDA ---");
            System.out.println("1. Buscar por nombre");
            System.out.println("2. Buscar por DNI");
            System.out.println("3. Buscar por licencia");
            System.out.println("4. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            try {
                int opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar el buffer del scanner

                switch (opcion) {
                    case 1:
                        PescaApp.buscarParticipantePorNombre(); // Lógica para buscar por nombre
                        break;
                    case 2:
                        PescaApp.buscarParticipantePorDNI(); // Lógica para buscar por DNI
                        break;
                    case 3:
                        PescaApp.buscarParticipantePorLicencia(); // Lógica para buscar por licencia
                        break;
                    case 4:
                        salir = true; // Salir del menú de filtrado y búsqueda
                        System.out.println("Volviendo al menú principal...");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (Exception e) {
                System.out.println("Error: Debes ingresar un número válido.");
                scanner.nextLine(); // Limpiar la entrada incorrecta
            }
        }
    }
 // Muestra un mensaje al usuario y devuelve el entero que el usuario ingresa
 	public static int obtenerOpcion() {
         System.out.print("Seleccione una opción: ");
         return scanner.nextInt();// Espera que el usuario escriba un número
     }
 	
 	//Mestra un mensaje personalizado al usuario y devuelve la siguiente palabra que el usuario ingresa.

     public static String obtenerString(String mensaje) {
         System.out.print(mensaje);
         return scanner.next();
     }
     
     //Muestra un mensaje personalizado al usuario y devuelve el entero que el usuario ingresa.
     public static int obtenerInteger(String mensaje) {
         System.out.print(mensaje);
         return scanner.nextInt();
     }
    
    
   


}
