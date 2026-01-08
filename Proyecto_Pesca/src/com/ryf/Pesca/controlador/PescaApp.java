package com.ryf.Pesca.controlador;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Random;
import java.util.Scanner;

import com.ryf.Pesca.modelo.Captura;
import com.ryf.Pesca.modelo.Categoria;
import com.ryf.Pesca.modelo.Concurso;
import com.ryf.Pesca.modelo.Participante;
import com.ryf.Pesca.modelo.Premio;
import com.ryf.Pesca.vista.Lector;
import com.ryf.Pesca.vista.Menu;

import Repositorio.ConcursoRepositorio;

import com.ryf.Pesca.Helper.*;



public class PescaApp {
	 private static Scanner scanner = new Scanner(System.in);
	 private static ArrayList<Concurso> concursos = new ArrayList<>(); // Lista de concursos
	 private static ArrayList<Participante> participantes = new ArrayList<>(); // Lista global de participantes

   
  //----------------------
        
    // Mostramos el menu principal 
	 public static void run() {
		    Menu.mostrarMenuPrincipal();
	    }
	 
    
	 //------------Crear un nuevo concurso  -----------------   
	 public static void InicioConcurso() {
		    String archivoConcurso = "InicioConcurso.csv"; 

		    // Verificar si el archivo ya contiene un concurso
		    if (!Concurso.archivoVacio(archivoConcurso)) { //archivoConcurso se pasa como parametro a archivo vacio para verificar si esta vacio o no 
		        System.out.println("Error: Ya existe un concurso creado. No puedes crear otro.");
		        
		    }

		    // Pedimos el nombre del concurso
		    String nombreConcurso = Lector.obtenerNombreConcurso();


		    // Fecha actual del sistema
		    LocalDateTime fechaActual = LocalDateTime.now();
		    LocalDateTime fechaInicioInscripcion;
		    LocalDateTime fechaRealizacion;
		    LocalDateTime fechaPremios;
		    LocalDateTime fechaFinConcurso;

		    // Obtener fecha de inicio de inscripción
		    do {
		        System.out.println("\nIngrese la fecha de inicio de inscripción:");
		        fechaInicioInscripcion = Lector.leerFecha(scanner);
		        //Si la fecha ingresada es anterior a la fecha actual (fechaActual), muestra un mensaje de error.
		        if (fechaInicioInscripcion.isBefore(fechaActual)) {
		            System.out.println("Error: La fecha de inicio de inscripción no puede ser menor a la fecha actual.");
		        }
		        //Asi hasta que la fecha sea valida
		    } while (fechaInicioInscripcion.isBefore(fechaActual));
		    

		    // Obtener fecha de realización
		    do {
		        System.out.println("\nIngrese la fecha de realización del concurso:");
		        fechaRealizacion = Lector.leerFecha(scanner);
		        if (fechaRealizacion.isBefore(fechaInicioInscripcion)) {
		            System.out.println("Error: La fecha de realización no puede ser menor que la fecha de inicio de inscripción.");
		        }
		    } while (fechaRealizacion.isBefore(fechaInicioInscripcion));

		    // Obtener fecha de premios
		    do {
		        System.out.println("\nIngrese la fecha de entrega de premios:");
		        fechaPremios = Lector.leerFecha(scanner);
		        if (fechaPremios.isBefore(fechaRealizacion)) {
		            System.out.println("Error: La fecha de premios no puede ser menor que la fecha de realización.");
		        }
		    } while (fechaPremios.isBefore(fechaRealizacion));

		 // Obtener de fin del concurso
		    do {
		        System.out.println("\nIngrese la fecha de fin del concurso:");
		        fechaFinConcurso = Lector.leerFecha(scanner);
		        if (fechaFinConcurso.isBefore(fechaPremios)) {
		            System.out.println("Error: La fecha de fin del conccurso no puede ser menor que la fecha de premios.");
		        }
		    } while (fechaFinConcurso.isBefore(fechaPremios)); 
		    
		    
		    int maxCapturas = 3;

		    // Crear el concurso
	        //Ejp; Concurso raul = new Concurso2(nombreConcurso, fechaInicioInscripcion, fechaRealizacion, fechaPremios,fechaFinConcurso, 3)
		    Concurso concursoActual = new Concurso(nombreConcurso, fechaInicioInscripcion, fechaRealizacion, fechaPremios,fechaFinConcurso, maxCapturas);

		    // Guardamos el concurso en el Array Concurso y en el archivo
		    concursos.add(concursoActual);
		    ConcursoRepositorio.guardarEnArchivo(concursoActual);

		    System.out.println("\n Concurso creado exitosamente:");
		    System.out.println(" Fecha de inscripción: " + fechaInicioInscripcion);
		    System.out.println(" Comienzo de Pesca: " + fechaRealizacion);
		    System.out.println(" Entrega de premios: " + fechaPremios);
		    System.out.println(" Fecha Fin del Concurso: " + fechaFinConcurso);
		} 
	 
		 
	    
	    //--------------Dar de alta a participantes------------------------
	 
	 
	 public static void altaParticipantes() {
		 
		 //La hora actual del sistema
		 	LocalDateTime ahora = LocalDateTime.now();

		    // Obtener fechas desde el archivo
		    LocalDateTime fechaInicioInscripcion = ConcursoRepositorio.leerFechaDesdeArchivo("Fecha de inscripción");
		    LocalDateTime fechaRealizacion = ConcursoRepositorio.leerFechaDesdeArchivo("Comienzo de pesca");

		    if (fechaInicioInscripcion == null || fechaRealizacion == null) {
		        System.out.println("Error: No se pudieron obtener las fechas del archivo.");
		        
		    }


		    // Verificar si estamos dentro del periodo de inscripción
		    if (ahora.isBefore(fechaInicioInscripcion) || ahora.isAfter(fechaRealizacion)) {
		        System.out.println("Error: No estás en el periodo de inscripción. Solo puedes inscribirte entre " + fechaInicioInscripcion + " y " + fechaRealizacion);
		        
		    }


		    System.out.println("Inscripción permitida.");
		 
		 // Bucle para agregar participantes
		    do {
		    	 
		    	// Obtener el DNI usando la clase Lector
		    	 participantes = ConcursoRepositorio.lecturaParticipantesFichero();// Cargo el Array de participantes del archivo antes de registrar los datos

		        //Introducir DNI
		    	String dni = Lector.obtenerDniValido(participantes);
		    

		        // Introducir Nombre
		        
		    	String nombre = Lector.obtenerNombre();
		    	
		        // Introducir Apellidos
		        
		    	String apellidos = Lector.obtenerApellidos();

		        //Pedir la fecha de nacimiento

		    	LocalDate fechaNacimiento = Lector.obtenerFechaNacimiento();

		     // Determinar la categoría.
		        String categoria = Categoria.determinarCategoria(fechaNacimiento);
		        System.out.println("La categoría asignada es: " + categoria);
		     

		        // Generación de licencia
		        String licencia = generarLicencia(dni);
		        System.out.println("Licencia generada: " + licencia);

		        // Agregar nuevo participante
		        //Ejp; Participante raul = new Participante("26532797C", "Raul", "Yeste Fernandez", LocalDate.of(2005, 10, 5), "ARA-2025-2653279");
		        Participante participante = new Participante(dni, nombre, apellidos, fechaNacimiento, licencia);
		        participantes.add(participante);

		        System.out.println("Participante inscrito correctamente.");
		        
		        
		     // Guardar participantes en el archivo
		        ConcursoRepositorio.cargaParticipanteFichero(participantes);
			 // Guardar las categorías de los participantes en el archivo categorias.txt
		        ConcursoRepositorio.cargaCategoriasFichero(participantes);

		        
			    // Preguntar si desea agregar otro participante
		        String continuar = Menu.obtenerString("¿Desea inscribir otro participante? (S/N): ").toUpperCase();
		        if (!continuar.equals("S")) {
		            
		        }

		    } while (true); // Continuar el bucle hasta que el usuario decida salir

		}


		//Generamos la licencia

	 private static String generarLicencia(String dni) {
		    Scanner scanner = new Scanner(System.in);
		    String codigoComunidad;

		    do {
		        System.out.print("Ingrese el código de su comunidad autónoma (máximo 3 letras): ");
		        codigoComunidad = scanner.nextLine().toUpperCase().trim();
		    } while (!Validaciones.esCodigoComunidadValido(codigoComunidad)); // Llamamos al validador

		    String numDni = dni.substring(0, 7);

		    return codigoComunidad + "-" + java.time.LocalDate.now().getYear() + "-" + numDni;
		}



    
    
//    //------------------Iniar Pesca--------------------------  
	 
	 public static void iniciarPesca() { 
		// Obtener la fecha y hora actual
		    LocalDateTime ahora = LocalDateTime.now();

		    // Obtener fechas desde el archivo
		    LocalDateTime fechaComienzoPesca = ConcursoRepositorio.leerFechaDesdeArchivo("Comienzo de pesca");
		    LocalDateTime fechaEntregaPremios = ConcursoRepositorio.leerFechaDesdeArchivo("Fecha de entrega de premios");

		    // Verificar si las fechas fueron leídas correctamente
		    if (fechaComienzoPesca == null || fechaEntregaPremios == null) {
		        System.out.println("Error: No se pudieron obtener las fechas del archivo.");
		        
		    }

		    // Verificar si estamos en el periodo de pesca permitido
		    if (ahora.isBefore(fechaComienzoPesca) || ahora.isAfter(fechaEntregaPremios)) {
		        System.out.println("Error: No puedes pescar en este momento. Solo puedes pescar entre " + fechaComienzoPesca + " y " + fechaEntregaPremios);
		        
		    }

		    System.out.println("Pesca permitida. ¡Comienza la pesca!");
		 
		 
		 participantes = ConcursoRepositorio.lecturaParticipantesFichero(); // Carga los participantes desde el archivo

		 // Recorremos la lista de participantes
		    for (Participante participante : participantes) {
		        // Verificar si el participante ya ha alcanzado el límite de 3 capturas
		        if (participante.getCapturas().size() >= 3) {
		            System.out.println(" " + participante.getNombre() + " ya ha alcanzado el límite de 3 capturas y no puede volver a pescar.");
		            
		        }

		        // Mostrar el mensaje solo si el participante todavía no tiene las 3 capturas
		        System.out.println("¡Comienza la pesca para " + participante.getNombre() + ". Capturaras hasta 3 peces");
	
		    
		     // Permitir al usuario ingresar capturas
		        while (participante.getCapturas().size() < 3) {
		            System.out.println("\nIntroduce los datos de la captura " + (participante.getCapturas().size() + 1) + ":"); //Cuantas capturas llevas +1

		            // Validar el nombre del pez
		            String tipoPez;
		            do {
		                System.out.print("Tipo de pez: ");
		                tipoPez = scanner.nextLine().trim();
		                if (!Validaciones.esTexto(tipoPez)) {
		                    System.out.println("Error: El nombre del pez solo puede contener letras y espacios.");
		                }
		            } while (!Validaciones.esTexto(tipoPez));

		            
		         // Pedir el peso en gramos (double)
		            double gramos;
		            do {
		                System.out.print("Peso en gramos: ");
		                String peso = scanner.nextLine();
		                
		                if (Validaciones.esDecimal(peso)) {
		                    gramos = Double.parseDouble(peso);
		                    if (gramos > 0) break; // Asegurar que sea positivo
		                }
		                System.out.println("Error: Ingrese un número decimal válido mayor a 0.");
		            } while (true);

		            // Pedir el tamaño en cm (double)
		            double cm;
		            do {
		                System.out.print("Tamaño en cm: ");
		                String cmString = scanner.nextLine();
		                
		                if (Validaciones.esDecimal(cmString)) {
		                    cm = Double.parseDouble(cmString);
		                    if (cm > 0) break; // Asegurar que sea positivo
		                }
		                System.out.println("Error: Ingrese un número decimal válido mayor a 0.");
		            } while (true);
		            
		            // Crear la captura y añadirla al participante
		            Captura captura = new Captura(tipoPez, gramos, cm);
		            participante.agregarCaptura(captura);

		            System.out.println(" Captura añadida: " + captura);

		            // Preguntar si quiere seguir agregando (si no ha alcanzado el límite)
		            if (participante.getCapturas().size() < 3) {
		                System.out.print("¿Quieres agregar otra captura? (s/n): ");
		                String respuesta = scanner.nextLine();
		                if (!respuesta.equalsIgnoreCase("s")) {
		                   
		                }
		            }
		        } 
		    }
		    // Guardar la lista de participantes con sus capturas en el archivo
		    ConcursoRepositorio.cargaParticipanteFichero(participantes);
		    
		    //Mostrar el peso total de capturas del cada participante y el pez mas grande
		    Lector.calcularEstadisticas(); 
		}

	 //----------------------Premios----------------------------------------
	 
	 
	 public static void asignarPremiosCategorias() {
	     
		// Obtener la fecha y hora actual
		    LocalDateTime ahora = LocalDateTime.now();

		    // Obtener fechas desde el archivo
		    LocalDateTime fechaEntregaPremios = ConcursoRepositorio.leerFechaDesdeArchivo("Fecha de entrega de premios");
		    LocalDateTime fechaFinConcurso = ConcursoRepositorio.leerFechaDesdeArchivo("Fecha de fin de concurso");

		    // Verificar si las fechas fueron leídas correctamente
		    if (fechaEntregaPremios == null || fechaFinConcurso == null) {
		        System.out.println("Error: No se pudieron obtener las fechas del archivo.");
		        
		    }

		    // Verificar si estamos en el periodo de entrega de premios permitido
		    if (ahora.isBefore(fechaEntregaPremios) || ahora.isAfter(fechaFinConcurso)) {
		        System.out.println(" Error: No puedes asignar premios en este momento. Solo se pueden asignar entre " + fechaEntregaPremios + " y " + fechaFinConcurso);
		       
		    }

		    System.out.println("Asignación de premios permitida.");
		    
		    //Llama a lecturaParticipnatesFichero, si la lista está vacía, muestra un mensaje y finaliza el método.
		    participantes = ConcursoRepositorio.lecturaParticipantesFichero(); 

		 
		 // Crear 3 arrayList vacio en memoria para almacenar las categorias segun la edad de nacimiento
	        ArrayList<Participante> infantiles = new ArrayList<>(); //Infantil almacena objetos de tipo Participante que pertenece a la categoria infnatil
	        ArrayList<Participante> juveniles = new ArrayList<>();
	        ArrayList<Participante> adultos = new ArrayList<>();

	        // Clasificar participantes
	        for (Participante p : participantes) {
	            String categoria = Categoria.determinarCategoria(p.getFechaNacimiento());
	            if (categoria.equals("INFANTIL")) {
	                infantiles.add(p);
	            } else if (categoria.equals("JUVENIL")) {
	                juveniles.add(p);
	            } else {
	                adultos.add(p);
	            }
	        }

	        // Determinar ganadores
	        mostrarGanadorCategoria("INFANTIL", infantiles, 300);
	        mostrarGanadorCategoria("JUVENIL", juveniles, 600);
	        mostrarGanadorCategoria("ADULTO", adultos, 900);
	    }

	 
	 private static void mostrarGanadorCategoria(String categoria, ArrayList<Participante> lista, int premioDinero) {
		 
		 if (!lista.isEmpty()) {
		        Participante ganador = lista.get(0); // Tomamos el primer participante como ganador
		        System.out.println("------------------------------------");
		        System.out.println("Ganador categoría " + categoria + ": " + ganador.getNombre() +" (DNI: " + ganador.getDni() + ")");
		        System.out.println(" Dinero ganado: " + premioDinero + " euros");
		        
		    } else {
		        System.out.println(" No hay participantes en la categoría " + categoria);
		    }
		 ConcursoRepositorio.guardarPremioPorCategoria();
		}
	 
	 
		 public static void asignarPremioMayorPeso() {
			 
			// Obtener la fecha y hora actual
			    LocalDateTime ahora = LocalDateTime.now();

			    // Obtener fechas desde el archivo
			    LocalDateTime fechaEntregaPremios = ConcursoRepositorio.leerFechaDesdeArchivo("Fecha de entrega de premios");
			    LocalDateTime fechaFinConcurso = ConcursoRepositorio.leerFechaDesdeArchivo("Fecha de fin de concurso");

			    // Verificar si las fechas fueron leídas correctamente
			    if (fechaEntregaPremios == null || fechaFinConcurso == null) {
			        System.out.println("Error: No se pudieron obtener las fechas del archivo.");
			        
			    }

			    // Verificar si estamos en el periodo de entrega de premios permitido
			    if (ahora.isBefore(fechaEntregaPremios) || ahora.isAfter(fechaFinConcurso)) {
			        System.out.println("Error: No puedes asignar premios en este momento. Solo se pueden asignar entre " + fechaEntregaPremios + " y " + fechaFinConcurso);
			       
			    }

			    System.out.println("Asignación de premios permitida.");
			 
			    //Llama a lecturaParticipnatesFichero, si la lista está vacía, muestra un mensaje y finaliza el método.
			    participantes = ConcursoRepositorio.lecturaParticipantesFichero(); 
			    
			    if (participantes.isEmpty()) {
			        System.out.println("No hay participantes registrados.");
			        
			    }

			    Participante ganador = null;
			    int maxPeso = 0;

			    //Recorre cada participante y suma el peso de todas sus capturas
			    for (Participante participante : participantes) {
			        int pesoTotal = 0;
			        for (Captura captura : participante.getCapturas()) {   //Recorre las capturas de participantes
			            pesoTotal += captura.getGramos();
			        }

			        //Si el pesoTotal es mayor al maxPeso lo guarda como el ganador
			        if (pesoTotal > maxPeso) {
			            maxPeso = pesoTotal;	// Se actualiza el máximo peso registrado 
			            ganador = participante;
			        }
			    }

			    if (ganador != null) { //Si encuentra un ganador crea un premio con el nombrepremio y dinero
			        Premio premio = new Premio("Premio al mayor peso total", "1200 euros");
			        System.out.println("\n " + premio.getNombre_premio() + " ");
			        System.out.println(" Ganador: " + ganador.getNombre() + " (DNI: " + ganador.getDni() + ")");
			        System.out.println(" Peso total de capturas: " + maxPeso + " gramos");
			        System.out.println(" Premio: " + premio.getDinero());
			    } else {
			        System.out.println(" Ningún participante tiene capturas registradas.");
			    }
		    //Llamamos al metodo para almacenar el premio asignado
			    ConcursoRepositorio.guardarPremioMayorPeso();
		}
	 
		 
	 public static void asignarPremioPezMasGrande() {
			    
		// Obtener la fecha y hora actual
		    LocalDateTime ahora = LocalDateTime.now();

		    // Obtener fechas desde el archivo
		    LocalDateTime fechaEntregaPremios = ConcursoRepositorio.leerFechaDesdeArchivo("Fecha de entrega de premios");
		    LocalDateTime fechaFinConcurso = ConcursoRepositorio.leerFechaDesdeArchivo("Fecha de fin de concurso");

		    // Verificar si las fechas fueron leídas correctamente
		    if (fechaEntregaPremios == null || fechaFinConcurso == null) {
		        System.out.println(" Error: No se pudieron obtener las fechas del archivo.");
		        
		    }

		    // Verificar si estamos en el periodo de entrega de premios permitido
		    if (ahora.isBefore(fechaEntregaPremios) || ahora.isAfter(fechaFinConcurso)) {
		        System.out.println(" Error: No puedes asignar premios en este momento. Solo se pueden asignar entre " + fechaEntregaPremios + " y " + fechaFinConcurso);
		        
		    }

		    System.out.println(" Asignación de premios permitida.");
		 
		    //Obtener la lista de participantes desde el archivo
		    participantes = ConcursoRepositorio.lecturaParticipantesFichero();

			    if (participantes.isEmpty()) {
			        System.out.println(" No hay participantes registrados.");
			        
			    }

			    //Creamos dos varibles para liego alamcenar la mejor captura y el ganador
			    Captura mejorCaptura = null;
			    Participante ganador = null;

			    //Se recorre cada participante y sus capturas:
			    for (Participante participante : participantes) {
			        for (Captura captura : participante.getCapturas()) {
			            
			        	//Verficar si la captura actual tiene más puntuación que la mejor captura encontrada hasta ahora:
			        	if (mejorCaptura == null || captura.calcularPuntuacion() > mejorCaptura.calcularPuntuacion()) {
			                mejorCaptura = captura;
			                ganador = participante;
			            }
			        }
			    }

			    // Si ganador o mejorCaptura son null, significa que no hay capturas registradas, por lo que se muestra un mensaje indicando eso.
			    if (ganador != null && mejorCaptura != null) {
			        Premio premio = new Premio("Premio al pez más grande", "1200 euros");
			        System.out.println("\n " + premio.getNombre_premio() + " ");
			        System.out.println(" Ganador: " + ganador.getNombre() + " (DNI: " + ganador.getDni() + ")");
			        System.out.println(" Pez: " + mejorCaptura + " ⭐ Puntuación obtenida: " + mejorCaptura.calcularPuntuacion() + " puntos");
			        System.out.println(" Premio: " + premio.getDinero());
			    } else {
			        System.out.println(" Ningún participante tiene capturas registradas.");
			    }

		    //Guarda la información del premio en el archivo
			    ConcursoRepositorio.guardarPremioPezMasGrande();
		}

	 
	 
	 //-----------------Consultas Finales-----------------------------
	 //Buscar Premios por Nombre
	 
	 public static void buscarParticipantePorNombre() {
	        //Solicita al usuario que ingrese el nombre del participante que desea buscar.
		 	Scanner scanner = new Scanner(System.in);
	        System.out.print("Ingrese el nombre del participante que desea buscar: ");
	        String nombreBuscado = scanner.nextLine().trim(); // Lee el nombre ingresado y elimina espacios en blanco extra.

	        //Nombre del archivo donde están almacenados los participantes.
	        String archivoParticipantes = "participantes.csv";
	        boolean encontrado = false; //Variable para verificar si encontro el participante
	        String categoria = "Sin categoria"; // Inicializamos la categoría con un nombre por defecto

	        // Utilizamos de archivos con BufferedReader para leer el archivo de participantes.
	        try (BufferedReader br = new BufferedReader(new FileReader(archivoParticipantes))) {
	            String linea; //Creamos una variable para leugo leer el archivo
	            System.out.println("\n Datos del Participante:");
	           
	            // Leer cada línea del archivo hasta encontrar el nombre buscado.
	            while ((linea = br.readLine()) != null) {
	                
		             // Verificamos que la línea tenga al menos 5 campos y que el nombre coincida.

	                String[] datos = linea.split(";");
	                if (datos.length >= 5 && datos[1].equalsIgnoreCase(nombreBuscado)) { //equalIgnoreCase; iganora si lo introduce Mayuscula o Minuscula el nombre
	                    encontrado = true;

	                    // Mostrar datos personales
	                    System.out.println("DNI: " + datos[0]);
	                    System.out.println("Nombre: " + datos[1]);
	                    System.out.println("Apellido 1: " + datos[2]);
	                    System.out.println("Fecha de Nacimiento: " + datos[3]);
	                    System.out.println("Número de Licencia: " + datos[4]);

	                    // Obtener la categoría desde categorias.txt
	                    categoria = ConcursoRepositorio.cargaCategoriasFichero(datos[1]);
	                    System.out.println("Categoría: " + categoria);
	                    System.out.println("\n Capturas:");
	                    
		                 // Si la línea comienza con "Captura", extraemos los datos.
	                    while ((linea = br.readLine()) != null && linea.startsWith("Captura")) {
	                        String[] capturaDatos = linea.split(";");
	                        if (capturaDatos.length >= 5) {
	                            System.out.println(" Tipo: " + capturaDatos[1] +
	                                    " | Peso: " + capturaDatos[2] + "g" +
	                                    " | Tamaño: " + capturaDatos[3] + "cm" +
	                                    " | Fecha: " + capturaDatos[4]);
	                        }
	                    }
	                   
	                }
	            }
	        } catch (IOException e) {
	            System.out.println(" Error al leer el archivo: " + e.getMessage());
	        }
	        
	        //Si el participante existe, busca en el archivo premios.csv si ha ganado algún premio con la función

	        if (encontrado) {
	            Premio.buscarPremiosPorNombre(nombreBuscado); // Mostrar premios si existen
	        } else {
	            System.out.println(" Error: No se encontró ningún participante con el nombre " + nombreBuscado);
	        }
	    }


	 //Buscar premios por DNI 
	    public static void buscarParticipantePorDNI() {
	        
	        //Solicita al usuario que ingrese el DNI del participante que desea buscar.
	    	Scanner scanner = new Scanner(System.in);
	        System.out.print("Ingrese el DNI del participante que desea buscar: ");
	        String dniBuscado = scanner.nextLine().trim(); // Lee el DNI ingresado y elimina espacios en blanco extra.

	        //Nombre del archivo donde están almacenados los participantes.
	        String archivoParticipantes = "participantes.csv";
	        boolean encontrado = false;// Variable para verificar si se encontró el participante
	        String categoria = "Sin categoria"; // Inicializamos la categoría por defecto

	        // Utilizamos de archivos con BufferedReader para leer el archivo de participantes.

	        try (BufferedReader br = new BufferedReader(new FileReader(archivoParticipantes))) {
	            String linea;
	            System.out.println("\n Datos del Participante:");

	            // Leer cada línea del archivo hasta encontrar el DNI buscado.
	            while ((linea = br.readLine()) != null) {
	                // Separar datos por ";" que es el que utiliza en el archivo
	                String[] datos = linea.split(";");
	                
	             // Verificamos que la línea tenga al menos 5 campos y que el DNI coincida.
	                if (datos.length >= 5 && datos[0].equalsIgnoreCase(dniBuscado)) { // Buscamos por DNI
	                    encontrado = true;

	                    // Mostrar datos personales
	                    System.out.println("DNI: " + datos[0]);
	                    System.out.println("Nombre: " + datos[1]);
	                    System.out.println("Apellido 1: " + datos[2]);
	                    System.out.println("Fecha de Nacimiento: " + datos[3]);
	                    System.out.println("Número de Licencia: " + datos[4]);

	                    // Obtener la categoría desde el archivo de categorías usando el DNI.
	                    categoria = ConcursoRepositorio.cargaCategoriasFichero(datos[1]);
	                    System.out.println("Categoría: " + categoria);

	                    // Leer y mostrar capturas asociadas
	                    System.out.println("\n Capturas:");
	                 // Si la línea comienza con "Captura", extraemos los datos.
	                    while ((linea = br.readLine()) != null && linea.startsWith("Captura")) {
	                        String[] capturaDatos = linea.split(";");
	                        if (capturaDatos.length >= 5) {
	                            System.out.println("Tipo: " + capturaDatos[1] +
	                                    " | Peso: " + capturaDatos[2] + "g" +
	                                    " | Tamaño: " + capturaDatos[3] + "cm" +
	                                    " | Fecha: " + capturaDatos[4]);
	                        }
	                    }
	                    
	                }
	            }
	        } catch (IOException e) {
	            System.out.println(" Error al leer el archivo: " + e.getMessage());
	        }

	        // Si se encontró el participante, se buscan los premios asociados por DNI.
	        if (encontrado) {
	            Premio.buscarPremiosPorDNI(dniBuscado); // Mostrar premios si existen
	        } else { // Sino mensaje de errir
	            System.out.println("Error: No se encontró ningún participante con el DNI " + dniBuscado + ". Debes de introducir Numero y letra del DNI");
	        }
	    }
	    
	    
	    
	    //Buscar Premios por Licencia
	    
	    public static void buscarParticipantePorLicencia() {
	        
	        //Solicita al usuario que ingrese el numero de licencia del participante que desea buscar.
	    	Scanner scanner = new Scanner(System.in);
	        System.out.print("Ingrese el número de licencia del participante que desea buscar: ");
	        String licenciaBuscada = scanner.nextLine().trim(); // Lee el numero de licencia ingresado y elimina espacios en blanco extra.

	        //Nombre del archivo donde están almacenados los participantes.
	        String archivoParticipantes = "participantes.csv";
	        boolean encontrado = false; // Variable para verificar si se encontró el participante
	        String dni = ""; //Variable vacia para luego alamacenar el DNI
	        String categoria = "Sin categoria";  //Variable por defecto de la categoria

	        // Utilizamos de archivos con BufferedReader para leer el archivo de participantes.
	        try (BufferedReader br = new BufferedReader(new FileReader(archivoParticipantes))) {
	            String linea;
	            System.out.println("\n Datos del Participante:");

	         // Leer cada línea del archivo hasta encontrar el Numero de licencia buscado.
	            while ((linea = br.readLine()) != null) {
	            	// Separar los datos de la línea usando ";" como delimitador.
	            	String[] datos = linea.split(";");
	            	
	                // Verificamos que la línea tenga al menos 5 campos y que la licencia coincida.
	                if (datos.length >= 5 && datos[4].equalsIgnoreCase(licenciaBuscada)) { // Buscamos por licencia
	                    encontrado = true;
	                    dni = datos[0]; // Guardamos el DNI para buscar luego la categoría y  por el DNI 

	                    // Mostrar datos personales
	                    System.out.println("DNI: " + dni);
	                    System.out.println("Nombre: " + datos[1]);
	                    System.out.println("Apellido 1: " + datos[2]);
	                    System.out.println("Fecha de Nacimiento: " + datos[3]);
	                    System.out.println("Número de Licencia: " + datos[4]);

	                    // Obtener la categoría desde el archivo de categorías usando el DNI.

	                    categoria = ConcursoRepositorio.cargaCategoriasFichero(dni);
	                    System.out.println("Categoría: " + categoria);

	                    // Mostrar capturas asociadas
	                    System.out.println("\n Capturas:");
	                 // Si la línea comienza con "Captura", extraemos los datos.
	                    while ((linea = br.readLine()) != null && linea.startsWith("Captura")) {
	                        String[] capturaDatos = linea.split(";");
	                        if (capturaDatos.length >= 5) {
	                            System.out.println(" Tipo: " + capturaDatos[1] +
	                                    " | Peso: " + capturaDatos[2] + "g" +
	                                    " | Tamaño: " + capturaDatos[3] + "cm" +
	                                    " | Fecha: " + capturaDatos[4]);
	                        }
	                    }
	                    
	                }
	            }
	        } catch (IOException e) {
	            System.out.println(" Error al leer el archivo: " + e.getMessage());
	        }

	        // Si se encontró el participante, se buscan los premios asociados por DNI.

	        if (encontrado) {
	            Premio.buscarPremiosPorDNI(dni); // Llamar al metodo que buscar premios en el repositorio usando el DNI
	        } else {
	            System.out.println(" Error: No se encontró ningún participante con la licencia " + licenciaBuscada);
	        }
	    }



    
}
