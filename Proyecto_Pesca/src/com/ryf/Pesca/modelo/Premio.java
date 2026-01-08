package com.ryf.Pesca.modelo;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Premio {
	//Propiedades
	private String nombre_premio;
	private String Dinero;
	
	//Contructor
	public Premio(String nombre_premio, String dinero) {
		this.nombre_premio = nombre_premio;
		this.Dinero = dinero;
	}	
	//Get y set 
	
	public String getNombre_premio() {
		return nombre_premio;
	}
	public void setNombre_premio(String nombre_premio) {
		this.nombre_premio = nombre_premio;
	}
	public String getDinero() {
		return Dinero;
	}
	public void setDinero(String dinero) {
		Dinero = dinero;
	}
	
	
	
	public static void mostrarPremios() {
        String nombreArchivo = "premios.csv";
        File archivo = new File(nombreArchivo);

        // Verificar si el archivo existe
        if (!archivo.exists()) {
            System.out.println("Error: El archivo premios.csv no existe.");
            return;
        }

        boolean hayPremios = false;

        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;

            while ((linea = br.readLine()) != null) {  
                if (!linea.trim().isEmpty()) { // Verificar que la línea no esté vacía
                    if (!hayPremios) {  
                        System.out.println("\n LISTA DE PREMIOS ");
                        System.out.println("--------------------------");
                        hayPremios = true;
                    }
                    System.out.println(linea);
                }
            }

        } catch (IOException e) {
            System.out.println("Error al leer el archivo de premios: " + e.getMessage());
            return;
        }

        // Si no se encontraron premios, mostrar el mensaje de error
        if (!hayPremios) {
            System.out.println("Error: No hay premios registrados en premios.csv.");
        }
    }
	
	public static void buscarPremiosPorNombre(String nombre) {
        String archivoPremios = "premios.csv";
        boolean tienePremios = false; // // Variable para saber si el participante tiene premios

        // Usamos BufferedReader para leer el archivo línea por línea.
        try (BufferedReader br = new BufferedReader(new FileReader(archivoPremios))) {
            String linea;
            System.out.println("\n Premios obtenidos:");
            while ((linea = br.readLine()) != null) {
                if (linea.contains(nombre)) { // Si la linea contiene el nombre con el contains  significa que tiene un premio
                    tienePremios = true;
                    System.out.println(" " + linea); // Mostrar premio
                }
            }
        } catch (IOException e) {
            System.out.println(" Error al leer el archivo de premios: " + e.getMessage());
        }

        if (!tienePremios) {
            System.out.println(" No ha ganado ningún premio.");
        }
    }
    
    
    
    public static void buscarPremiosPorDNI(String dni) {
        String archivoPremios = "premios.csv";
        boolean tienePremios = false;

        try (BufferedReader br = new BufferedReader(new FileReader(archivoPremios))) {
            String linea;
            System.out.println("\n Premios obtenidos:");
            while ((linea = br.readLine()) != null) {
                if (linea.contains(dni)) { // Si el DNI está en la línea del archivo de premios
                    tienePremios = true;
                    System.out.println(" " + linea); // Mostrar premio
                }
            }
        } catch (IOException e) {
            System.out.println(" Error al leer el archivo de premios: " + e.getMessage());
        }

        if (!tienePremios) {
            System.out.println(" No ha ganado ningún premio.");
        }
    }

}
