package com.ryf.Pesca.vista;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

import com.ryf.Pesca.Helper.Validaciones;
import com.ryf.Pesca.modelo.Captura;
import com.ryf.Pesca.modelo.Participante;

import Repositorio.ConcursoRepositorio;

public class Lector {

	//Metodo para obtener nombre del concurso
	public static String obtenerNombreConcurso() {
	    String nombreConcurso;
	    do {
	        nombreConcurso = Menu.obtenerString("Ingrese el nombre del concurso: ").trim(); //Eliminar espacio al principio y alfinal del nombre 
	        if (nombreConcurso.isEmpty()) {
	            System.out.println("Error: El nombre del concurso no puede estar vacío.");
	        }
	    } while (nombreConcurso.isEmpty());//Contuara ejecutando mientras el nombre de concurso este vacio

	    return nombreConcurso;
	}
	
	//Metodo para obtener las fechas de inicio de concurso
	public static LocalDateTime leerFecha(Scanner scanner) {
	    int dia, mes, año, hora, minuto;
	    LocalDateTime fecha = null;

	    do {
	        try {
	            // Se pide el día, luego el mes y luego el año
	            System.out.print("Ingrese el día (DD): ");
	            dia = scanner.nextInt();

	            System.out.print("Ingrese el mes (MM): ");
	            mes = scanner.nextInt();

	            System.out.print("Ingrese el año (YYYY): ");
	            año = scanner.nextInt();

	            if (!Validaciones.fechaValida(dia, mes, año)) {
	                continue; // Si la fecha no es válida, vuelve a pedir los datos
	            }

	            System.out.print("Ingrese la hora (HH): ");
	            hora = scanner.nextInt();

	            System.out.print("Ingrese los minutos (MM): ");
	            minuto = scanner.nextInt();

	            // Crear la fecha validada con el nuevo orden
	            fecha = LocalDateTime.of(año, mes, dia, hora, minuto);

	        } catch (Exception e) {
	            System.out.println("Entrada inválida. Por favor, ingrese valores numéricos válidos.");
	            scanner.nextLine(); // Limpiar el buffer del scanner
	        }
	    } while (fecha == null);

	    return fecha;
	}
	
	//Metodo para obtener DNI Valido
	public static String obtenerDniValido(ArrayList<Participante> participantes) { //Recibe como parámetro una lista de objetos de tipo Participante alamcenado en un arrayList de Participantes
        String dni;

        do {
            dni = Menu.obtenerString("Ingrese el DNI del participante: ").toUpperCase();//Concierte a mayuscula el ultimo digito

            if (dni.length() == 8) {
                dni += Validaciones.calcularLetra(Integer.parseInt(dni));//Calcula la letra
                System.out.println("Letra del DNI calculada: " + dni);
            }

            if (Validaciones.dniRepetido(dni, participantes)) { // Verifica si el DNI ya está en la lista
                System.out.println("Error: El DNI ya está registrado. Inténtelo de nuevo.");
            
            }else if (!Validaciones.validarDNI(dni)) { //Verifica si DNI no es valido
                System.out.println("DNI inválido. Inténtelo de nuevo.");
            }

            //Se repite mientra no sea valido el DNI
        } while (Validaciones.dniRepetido(dni, participantes) || !Validaciones.validarDNI(dni));

        return dni;
    }
    
    public static String obtenerNombre() {
        String nombre;
        do {
            nombre = Menu.obtenerString("Ingrese el nombre: ").trim();
            if (!Validaciones.esTexto(nombre)) {
                System.out.println("Error: Nombre inválido. Solo se permiten letras y espacios.");
            }
        } while (!Validaciones.esTexto(nombre));
        
        return nombre;
    }

    public static String obtenerApellidos() { 
        String apellido1, apellido2;
        
        do {
            apellido1 = Menu.obtenerString("Ingrese el Apellido1: ").trim(); 
            
            if (apellido1.isEmpty()) { //No puedes dejar vacio el apaellido
                System.out.println("Error: No puedes dejar el Apellido1 vacío.");
            } else if (!Validaciones.esTexto(apellido1)) {
                System.out.println("Error: Apellido1 inválido. Solo se permiten letras y espacios.");
            }
        } while (apellido1.isEmpty() || !Validaciones.esTexto(apellido1));

        do {
            apellido2 = Menu.obtenerString("Ingrese el Apellido2: ").trim(); 
            
            if (apellido2.isEmpty()) {
                System.out.println("Error: No puedes dejar el Apellido2 vacío.");
            } else if (!Validaciones.esTexto(apellido2)) {
                System.out.println("Error: Apellido2 inválido. Solo se permiten letras y espacios.");
            }
        } while (apellido2.isEmpty() || !Validaciones.esTexto(apellido2));

        return apellido1 + " " + apellido2;
    }

    
    public static LocalDate obtenerFechaNacimiento() {
        LocalDate fechaNacimiento = null;
        boolean fechaValida = false;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy"); // Formato de fecha

        while (!fechaValida) {
            String fechaStr = Menu.obtenerString("Ingrese la fecha de nacimiento (dd/MM/yyyy): ").trim(); // Eliminamos espacios

            try {
                fechaNacimiento = LocalDate.parse(fechaStr, formatter);
                
                // Comprueba que el participante tiene al menos 14 años
                if (Validaciones.validarEdad(fechaNacimiento)) { 
                    fechaValida = true;
                } else {
                    System.out.println("Error: El participante debe tener al menos 14 años.");
                }
            } catch (DateTimeParseException e) {
                System.out.println("Error: Formato de fecha inválido. Use dd/MM/yyyy.");
            }
        }
        return fechaNacimiento;
    }


    
    
    public static void calcularEstadisticas() {
        ArrayList<Participante> participantes = ConcursoRepositorio.lecturaParticipantesFichero(); // Cargar participantes desde el fichero

        // Recorremos la lista de participantes
        for (Participante p : participantes) {
            System.out.println("\n Estadísticas de " + p.getNombre() + " (" + p.getDni() + ")");

            // Inicializar variables
            int pesoTotal = 0;
            Captura pezMasGrande = null;

            // Recorrer las capturas de cada participante
            for (Captura c : p.getCapturas()) {
                pesoTotal += c.getGramos(); // Sumar el peso total de las capturas

                // Determinar el pez más grande capturado por el pescador (por tamaño)
                if (pezMasGrande == null || c.getCm() > pezMasGrande.getCm()) {
                    pezMasGrande = c;
                }
            }

            // Mostrar estadísticas
            System.out.println(" Peso total de las capturas del pescador: " + p.getNombre() + " es " + pesoTotal + " gramos");

            if (pezMasGrande != null) {
                // Mostrar el pez más grande
                System.out.println(" Pez más grande capturado por el pescador: " + p.getNombre() + " es " +
                        pezMasGrande.getTipoPez() + " (" + pezMasGrande.getCm() + " cm, " + pezMasGrande.getGramos() + " gramos)" + " Puntuación del pez; " + pezMasGrande.calcularPuntuacion());

            } else {
                System.out.println(" El pescador no tiene capturas registradas.");
            }
        }

    }
    


}

