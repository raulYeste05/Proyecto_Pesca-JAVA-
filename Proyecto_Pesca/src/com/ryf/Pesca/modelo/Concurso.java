package com.ryf.Pesca.modelo;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Concurso {
    // Propiedades
    private String nombre;
    private LocalDateTime fechaInicioInscripcion;
    private LocalDateTime fechaRealizacion;		//LocalDateTime Para poder utilizar hora y minutos
    private LocalDateTime fechaPremios;
    private LocalDateTime fechaFinConcurso;
    public int maxCapturas;

    // Constructor 
    public Concurso(String nombre, LocalDateTime fechaInicioInscripcion, LocalDateTime fechaRealizacion,LocalDateTime fechaPremios, 
    		LocalDateTime fechaFinConcurso, int maxCapturas) {
        this.nombre = nombre;
        this.fechaInicioInscripcion = fechaInicioInscripcion;
        this.fechaRealizacion = fechaRealizacion;
        this.fechaPremios = fechaPremios;
        this.fechaFinConcurso = fechaFinConcurso;
        this.maxCapturas = maxCapturas;
    }
    
    // Metodos Get
    public String getNombre() {
        return nombre;
    }

    public LocalDateTime getFechaInicioInscripcion() {
        return fechaInicioInscripcion;
    }

    public LocalDateTime getFechaRealizacion() {
        return fechaRealizacion;
    }

    public LocalDateTime getFechaPremios() {
        return fechaPremios;
    }
    
    public LocalDateTime getFechaFinConcurso() {
        return fechaFinConcurso;
    }

    public int getMaxCapturas() {
        return maxCapturas;
    }
    
 
 // Método para verificar si el archivo está vacío
    public static boolean archivoVacio(String rutaArchivo) {
        File archivo = new File(rutaArchivo);
        if (!archivo.exists()) {
            return true; // Si el archivo no existe, lo consideramos vacío
        }
        try {
            List<String> lineas = Files.readAllLines(Paths.get(rutaArchivo)); // Lee todas las líneas del archivo ubicado en rutaArchivo y las almacena en una lista de String.
																				//Cada línea del archivo se convierte en un elemento de la lista.
																				//Si el archivo tiene 5 líneas, la lista tendrá 5 elementos.
            return lineas.isEmpty(); // Devuelve true si el archivo no tiene contenido
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
            return false; // En caso de error, asumimos que el archivo tiene datos
        }
    }
		
    
    //Metodo para eliminar el concurso
    public static void borrarArchivo() {
        String ruta = "InicioConcurso.csv"; 
        try (FileWriter writer = new FileWriter(ruta)) { 
        	// Al crear un FileWriter sin modo "true", el archivo se sobrescribe(se borra lo que habia y escribe lo nuevo).
        	System.out.println(" Contenido del archivo eliminado con éxito.");
        } catch (IOException e) {
            System.out.println(" Error al borrar el archivo: " + e.getMessage());
        }
    }


 
    
}
