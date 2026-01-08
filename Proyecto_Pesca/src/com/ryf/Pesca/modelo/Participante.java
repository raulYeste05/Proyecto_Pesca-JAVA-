package com.ryf.Pesca.modelo;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import Repositorio.ConcursoRepositorio;

public class Participante {
	//Propiedades
    private String dni;
    private String nombre;
    private String apellidos;
    private LocalDate fechaNacimiento;
    private String licencia;
    private ArrayList<Captura> capturas; //En los contructores

  //Constructor
    public Participante(String dni, String nombre, String apellidos, LocalDate fechaNacimiento, String licencia) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.fechaNacimiento = fechaNacimiento;
        this.licencia = licencia;
        this.capturas = new ArrayList<>();
    }    

    //Si tiene menos de 3 capturas, se agrega la nueva captura a la lista de capturas 
    public void agregarCaptura(Captura captura) {
        if (capturas.size() < 3 ) { //Agregar un maximo de 3 capturas.
            capturas.add(captura);
        } 
    }
    
  //Equal para comparar el DNI del participante
    public boolean equals(Object o){
        Participante otro=(Participante)o;
        return this.dni.equals(otro.dni);
    }
    
    
 // Getters y setters

    public int getEdad() {
        return Period.between(this.fechaNacimiento, LocalDate.now()).getYears();
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getLicencia() {
        return licencia;
    }

    public void setLicencia(String licencia) {
        this.licencia = licencia;
    }

    public ArrayList<Captura> getCapturas() {
        return capturas;
    }
    
    public void setCapturas(ArrayList<Captura> capturas) {
        this.capturas = capturas;
    }
    
 // Método que verifica si el participante ya existe
    public static boolean existeParticipante(String dni, ArrayList<Participante> participantes) {
    	// Compara el DNI del participante actual con el DNI proporcionado
    	for (Participante p : participantes) {
            if (p.getDni().equals(dni)) {
                return true;
            }
        }
        return false;
    }
    
    //Metodo para leer los participantes

    public static void lecturaParticipantes() {
	    
    	ArrayList<Participante> participantes = ConcursoRepositorio.lecturaParticipantesFichero();

	    // Verificar si la lista está vacía
	    if (participantes.isEmpty()) {
	        System.out.println("Error: No hay participantes registrados en participantes.csv.");
	        return;
	    }

	    // Mostrar los datos de los participantes
	    for (Participante p : participantes) {
	        System.out.println("DNI: " + p.getDni());
	        System.out.println("Nombre: " + p.getNombre());
	        System.out.println("Apellidos: " + p.getApellidos());
	        System.out.println("Fecha de nacimiento: " + p.getFechaNacimiento());
	        System.out.println("Licencia: " + p.getLicencia());
	        System.out.println("------------------------");
	    }
	}

}
