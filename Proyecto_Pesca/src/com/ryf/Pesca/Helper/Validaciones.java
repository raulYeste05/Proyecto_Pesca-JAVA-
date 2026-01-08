package com.ryf.Pesca.Helper;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.util.ArrayList;
import java.util.Scanner;

import com.ryf.Pesca.modelo.Participante;
import com.ryf.Pesca.vista.Menu;

public class Validaciones {

	//Validar que la fecha sea correcta
	public static boolean fechaValida(int dia, int mes, int año) {
	    boolean esValida = true;

	    if (mes < 1 || mes > 12) {
	        System.out.println("Mes inválido. El mes debe estar entre 1 y 12");
	        esValida = false;
	    }

	    if (dia < 1 || dia > 31) {
	        System.out.println("Día inválido. El día debe estar entre 1 y 31");
	        esValida = false;
	    }

	    if (mes == 2) {
	        if ((año % 4 == 0 && año % 100 != 0) || (año % 400 == 0)) {
	            if (dia > 29) {
	                System.out.println("Febrero solo tiene 29 días en este año.");
	                esValida = false;
	            }
	        } else {
	            if (dia > 28) {
	                System.out.println("Febrero solo tiene 28 días en este año.");
	                esValida = false;
	            }
	        }
	    } else if (mes == 4 || mes == 6 || mes == 9 || mes == 11) {
	        if (dia > 30) {
	            System.out.println("Este mes solo tiene 30 días.");
	            esValida = false;
	        }
	    }

	    return esValida;
	}

	//Validamso que el codifo de la comunidad autonoma sea valido
	
	public static boolean esCodigoComunidadValido(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            System.out.println("Error: El código no puede estar vacío.");
            return false;
        }

        codigo = codigo.trim().toUpperCase(); // Convertimos a mayúsculas y eliminamos espacios

        if (codigo.length() < 1 || codigo.length() > 3) {
            System.out.println("Error: El código debe tener entre 1 y 3 letras.");
            return false;
        }

        // Verificar que solo contenga letras
        if (!esTexto(codigo)) {
            System.out.println("Error: El código solo puede contener letras.");
            return false;
        }

        return true; // Es válido
    }
	
	//Con el period validamos la fecha de nacimiento
	public static boolean validarEdad(LocalDate fechaNacimiento) {
	    return Period.between(fechaNacimiento, LocalDate.now()).getYears() >= 14;	//Parametrizar
	}
    

    //Validamos el DNI
	public static boolean validarDNI(String dni) {
	    boolean esValido = true;

	    if (dni.length() != 9) { // Verifica si la longitud del DNI es 9 caracteres
	        esValido = false;
	    }

	    String numeroStr = dni.substring(0, 8); // Extrae los primeros 8 caracteres (número)
	    String letra = dni.substring(8);

	    if (!esEntero(numeroStr)) { // Verifica si los primeros 8 caracteres son un número entero
	        esValido = false;
	    }

	    int numero = 0;
	    if (esValido) {
	        numero = Integer.parseInt(numeroStr); // Convierte la cadena del número a un entero
	    }

	    if (!letra.equalsIgnoreCase(calcularLetra(numero))) { // Verifica si la letra coincide con la calculada
	        esValido = false;
	    }

	    return esValido;
	}



    public static String calcularLetra(int num) {
        String letrasDni = "TRWAGMYFPDXBNJZSQVHLCKE";
        return String.valueOf(letrasDni.charAt(num % 23));
    }
    
    //Verficamso que no haya ningun DNI repetido
    public static boolean dniRepetido(String dni, ArrayList<Participante> participantes) {
        boolean repetido = false;

        for (Participante p : participantes) {
            if (p.getDni().equalsIgnoreCase(dni)) {
                repetido = true;
            }
        }

        return repetido;
    }

    
    //Validamos is un numero es entero
    public static boolean esEntero(String cadena) {
        boolean esValido = true;

        if (cadena == null || cadena.isEmpty()) { // Verifica si la cadena es nula o vacía
            esValido = false;
        }

        for (int i = 0; i < cadena.length(); i++) { //El bucle continúa ejecutándose mientras i sea menor que la longitud de la cadena. cadena.length() devuelve el número total de caracteres en la cadena.
            char caracter = cadena.charAt(i);// Obtiene el carácter actual

            if (i == 0 && caracter == '-') { // Verifica si el primer carácter es un signo negativo
                esValido = false;
            }

            if (!Character.isDigit(caracter)) {// Verifica si el carácter no es un dígito
                esValido = false;
            }
        }

        return esValido;
    }



    public static boolean esDecimal(String str) {
        boolean esValido = true;

        try {
            Double.parseDouble(str); // Intenta convertir la cadena a un número decimal (double)
        } catch (NumberFormatException e) {
            esValido = false; // Si ocurre una excepción, la cadena no es un decimal
        }

        return esValido;
    }

	

	public static boolean esTexto(String str) {
	    str = str.trim();
	    boolean esValido = true; // Asumimos que es válido al inicio

	    for (char c : str.toCharArray()) {
	        if (!Character.isLetter(c)) {
	            esValido = false; // Marcamos como falso si hay un error
	        }
	    }
	    return esValido; // Retornamos el resultado final
	}


    
   


}
