package com.ryf.Pesca.modelo;

import java.time.LocalDate;
import java.time.Period;

public class Categoria {
	
	 public static String determinarCategoria(LocalDate fechaNacimiento) {
	     //Calcula la diferencia entre los periodos de las dos fechas la de nacimineto y la fecha actual.   
		 int edad = Period.between(fechaNacimiento, LocalDate.now()).getYears();
		 //Una vez calculada la edad, se utiliza condicionales para determinar la categoría:
	        if (edad >= 14 && edad < 18) {
	            return "INFANTIL";
	        } else if (edad >= 18 && edad <= 25) {
	            return "JUVENIL";
	        } else {
	            return "ADULTO";
	        }
	    }
}


