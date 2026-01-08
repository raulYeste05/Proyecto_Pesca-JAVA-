package com.ryf.Pesca.modelo;

import java.time.LocalDateTime;

import java.time.LocalDateTime;

public class Captura {
	

	//Propiedades
	private double gramos;
    private double cm;
    private String tipoPez;
    private LocalDateTime fecha;

  //Constructor
    public Captura(String tipoPez, double gramos, double cm) {
        this.tipoPez = tipoPez;
        this.gramos = gramos;
        this.cm = cm;
        this.fecha = LocalDateTime.now(); // Registra el momento de la captura
    }
    
    
    public double getGramos() {
		return gramos;
	}


	public void setGramos(double gramos) {
		this.gramos = gramos;
	}


	public double getCm() {
		return cm;
	}


	public void setCm(double cm) {
		this.cm = cm;
	}


	public String getTipoPez() {
		return tipoPez;
	}


	public void setTipoPez(String tipoPez) {
		this.tipoPez = tipoPez;
	}


	public LocalDateTime getFecha() {
		return fecha;
	}


	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

    
    //Solo puede calcular un premio con esto solo voy a tener un premio
	public double calcularPuntuacion() {
	    double puntos = 0.0;

	    // Puntuación por peso (decimales incluidos)
	    if (gramos <= 5) {
	        puntos += 2.5;  //gramos <= 5: 2.5 puntos.
	    } else if (gramos <= 10) {
	        puntos += 5;	//gramos <= 10: 5 puntos.
	    } else if (gramos <= 15) {
	        puntos += 10;	//gramos <= 15: 10 puntos.
	    } else {
	        puntos += 15;  // Base para >15g
	        double extraPuntos = (gramos - 15);  
	        puntos += extraPuntos;
	      //Calcula cuántos gramos de diferencia hay entre los 15 gramos de base.
	      //Ejp; (20gramos - 15) = 5 puntos.
	      //  Total: 15 + 5 = 20 puntos.
	        
	        if (gramos > 150) {
	            puntos += 10; // Bonus si pesa más de 150g
	        }
	    }

	    // Puntuación por tamaño (decimales incluidos)
	    if (cm <= 2.5) {
	        puntos += 1.5;
	    } else if (cm <= 5) {
	        puntos += 3;
	    } else {
	        puntos += 3;  // Base para >5cm
	        double extraPuntos = ((cm - 5) / 5.0) * 3.0;  // Sumamos de 3 en 3 por cada 5cm extra
	        puntos += extraPuntos;
	        //Ejp; (10 - 5) / 5.0 * 3.0 = 3 puntos.
	        //Total: 3 + 3 = 6 puntos.
	        
	        if (cm > 100) {
	            puntos += 5; // Bonus si mide más de 100cm
	        }
	    }

	    return puntos;  // Ahora devuelve un valor con decimales
	}



    @Override
    public String toString() {
        return tipoPez + " - " + gramos + "g, " + cm + "cm (Puntos: " + calcularPuntuacion() + ")";
    }
}

