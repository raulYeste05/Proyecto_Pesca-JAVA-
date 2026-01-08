package Repositorio;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

import com.ryf.Pesca.modelo.Captura;
import com.ryf.Pesca.modelo.Categoria;
import com.ryf.Pesca.modelo.Concurso;
import com.ryf.Pesca.modelo.Participante;

public class ConcursoRepositorio {

	//---------Archivos concursos--------------
	//Guarda el atchivo del concurso
	public static void guardarEnArchivo(Concurso concurso) {
        String ruta = "InicioConcurso.csv"; // Ruta del archivo CSV

        try (FileWriter writer = new FileWriter(ruta, true); // true para no sobrescribir
             PrintWriter pw = new PrintWriter(writer)) {

            // Escribimos cada campo seguido de su valor, separados por una coma
            pw.println("Nombre del concurso," + concurso.getNombre());
            pw.println("Fecha de inscripción," + concurso.getFechaInicioInscripcion());
            pw.println("Comienzo de pesca," + concurso.getFechaRealizacion());
            pw.println("Fecha de entrega de premios," + concurso.getFechaPremios());
            pw.println("Fecha de fin de concurso," + concurso.getFechaFinConcurso());
            pw.println("Máximo de capturas permitidas," + concurso.getMaxCapturas());
            pw.println("====================================="); // Línea separadora

            System.out.println("\nDatos guardados en " + ruta);

        } catch (IOException e) {
            System.out.println("Error al guardar en el archivo: " + e.getMessage());
        }
    }
	
	//Leer los datos del fichero .csv
	public static LocalDateTime leerFechaDesdeArchivo(String clave) { //Cada metodo tendra dos palabras clave, que hace que este metodo las busque y obtine las fechas de esas dos palabras
        String rutaArchivo = "InicioConcurso.csv"; // Ruta del archivo donde se almacenan los datos.

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            
            // Leemos el archivo línea por línea
            while ((linea = br.readLine()) != null) {
                // Verificamos si la línea contiene la palabra clave
                if (linea.contains(clave)) {
                    // Separamos la línea por coma para obtener el campo y la fecha
                    String[] partes = linea.split(",", 2); //Buscados 2 campos
                    if (partes.length > 1) {
                        String fechaStr = partes[1].trim(); // Extraemos la fecha sin espacios
                        
                        // Asegurándonos de que el formato es correcto y lo convertimos a LocalDateTime
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
                        return LocalDateTime.parse(fechaStr, formatter);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
        
        // Si no encontramos la fecha, retornamos null
        return null; 
    }
	
	
	
	//---------Archivos participantes--------------
	
	public static void cargaParticipanteFichero(ArrayList<Participante> par) { 
	    FileWriter fw = null;
	    try {
	        fw = new FileWriter("participantes.csv"); //Abrimos para escritura el fichero participantes.txt
	        PrintWriter pw = new PrintWriter(fw);

	        // Recorre la lista de participantes escribe los datos del participante en el archivo separados por ;
	        for (Participante participante : par) {
	            pw.println(participante.getDni() + ";" +
	                        participante.getNombre() + ";" +
	                        participante.getApellidos() + ";" +
	                        participante.getFechaNacimiento() + ";" +
	                        participante.getLicencia());

	         // Recorre las capturas asociadas al participante
	            for (Captura captura : participante.getCapturas()) {
	                DateTimeFormatter formateador = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"); //Formatea la fecha
	                String fechaCaptura = captura.getFecha().format(formateador);
	         //Escribe los datso de la captura
	                pw.println("Captura;" + captura.getTipoPez() + ";" +
	                            captura.getGramos() + ";" +
	                            captura.getCm() + ";" +
	                            fechaCaptura);
	            }
	            pw.println("---------------------------------");  
	        }
	    } catch (IOException ex) {
	        ex.printStackTrace();
	    } finally {
	        try {
	            if (fw != null) fw.close(); // Luego cerramos el FileWriter
	        } catch (IOException ex) {
	            ex.printStackTrace();
	        }
	    }
	}
	
	public static ArrayList<Participante> lecturaParticipantesFichero() {
    	// Crea un nuevo ArrayList vacio para almacenar los participantes leídos del archivo
    	ArrayList<Participante> participantes = new ArrayList<>();
        FileReader fr = null;

        try {
            fr = new FileReader("participantes.csv");
            BufferedReader b = new BufferedReader(fr);

            DateTimeFormatter formateador = DateTimeFormatter.ofPattern("yyyy-MM-dd");//Formatea la fecha de nacimiento
            DateTimeFormatter formateadorLectura = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");//Formatea la fecha de captura
            String cadena = null; //Variable para la lineas leidas
            Participante participante = null; //Variable para el participante

            // Leer cada línea del archivo
            while ((cadena = b.readLine()) != null) {
                String[] datos = cadena.split(";");  // El delimitador  ;

                if (datos[0].equals("Captura")) {  // Si la linea cominenza por captura, procesarla
                    String tipoPez = datos[1];
                    double gramos = Double.parseDouble(datos[2]);  // Admite decimales
                    double cm = Double.parseDouble(datos[3]);      
                    LocalDateTime fecha = LocalDateTime.parse(datos[4], formateadorLectura);

                    // Si hay un participante actual, agrega la captura a su lista de capturas
                    if (participante != null) {
                        Captura captura = new Captura(tipoPez, gramos, cm);
                        captura.setFecha(fecha);
                        participante.agregarCaptura(captura);
                    }

                } else if (datos.length >= 5) {  // Si es un participante y tiene al menos 5 campos, procesarlo
                    String dni = datos[0];
                    String nombre = datos[1];
                    String apellidos = datos[2];
                    LocalDate fechaNacimiento;
                    // Intenta convertir la fecha de nacimiento a LocalDate
                    try {
                        fechaNacimiento = LocalDate.parse(datos[3], formateador);
                    } catch (DateTimeParseException e) {
                        System.out.println("Error en la fecha de nacimiento en la línea: " + cadena);
                        continue;  // Si hay error en la fecha, saltar al siguiente
                    }
                    String licencia = datos[4];

                    // Evitar duplicados con el DNI
                    if (!Participante.existeParticipante(dni, participantes)) {
                    	// Crea un nuevo participante y lo agrega a la lista
                    	participante = new Participante(dni, nombre, apellidos, fechaNacimiento, licencia);
                        participantes.add(participante);
                    }
                }
            }

            b.close();
        } catch (FileNotFoundException ex) {
            System.err.println("Archivo no encontrado: " + ex.getMessage());
        } catch (IOException ex) {
            System.err.println("Error al leer el archivo: " + ex.getMessage());
        } finally {
            try {
                if (fr != null) fr.close();  // Asegurarse de cerrar el FileReader
            } catch (IOException ex) {
                System.err.println("Error al cerrar el archivo: " + ex.getMessage());
            }
        }

        return participantes;
    }
    
    public static void eliminarCapturasPorNombre() {
        Scanner scanner = new Scanner(System.in);

        // Leer el archivo de participantes y obtener la lista
        ArrayList<Participante> participantes = lecturaParticipantesFichero();

        //  Solicitar el DNI al usuario
        System.out.print("Ingrese el DNI del participante al que desea eliminar una captura: ");
        String dni = scanner.nextLine().toUpperCase().trim();

        //  Buscar al participante con ese DNI
        Participante participanteEncontrado = null;
        for (Participante p : participantes) {
            if (p.getDni().equalsIgnoreCase(dni)) { //Verifica si es el mimso DNI que has introducido
                participanteEncontrado = p;
            }
        }

        //  Verificar si el participante existe
        if (participanteEncontrado == null) {
            System.out.println("Error: No se encontró ningún participante con el DNI '" + dni + ". Debes de introducir Numero y letra del DNI");
            return;
        }

        //  Verificar si tiene capturas
        if (participanteEncontrado.getCapturas().isEmpty()) {
            System.out.println(" Este participante no tiene capturas registradas.");
            return;
        }

        //  Solicitar el tipo de pez a eliminar
        System.out.print(" Introduce el nombre del pez que quieres eliminar: ");
        String tipoPez = scanner.nextLine().trim();

        boolean eliminado = false; //Variable para eliminarlo
        ArrayList<Captura> nuevasCapturas = new ArrayList<>();

        //  Filtrar capturas, eliminando solo la del pez seleccionado
        for (Captura c : participanteEncontrado.getCapturas()) {
            if (!c.getTipoPez().equalsIgnoreCase(tipoPez)) {
                nuevasCapturas.add(c);
            } else {
                eliminado = true;
            }
        }

        //  Si el pez existía, actualizar lista y guardar
        if (eliminado) {
            participanteEncontrado.setCapturas(nuevasCapturas);
            cargaParticipanteFichero(participantes);  // Guardamos los cambios
            System.out.println(" Se eliminó la captura del pez '" + tipoPez + "' para el participante con DNI " + dni);
        } else {
            System.out.println(" El participante con DNI '" + dni + "' no ha pescado un '" + tipoPez + "'.");
        }
    }
	
  //---------Archivos categorias--------------
    
    public static void cargaCategoriasFichero(ArrayList<Participante> participantes) {
        FileWriter fw = null;
        try {
            fw = new FileWriter("categorias.csv"); // Abrimos para escritura 
            PrintWriter pw = new PrintWriter(fw);

            for (Participante participante : participantes) {
                // Obtener edad
                int edad = participante.getEdad();

                // Determinar la categoría
                String categoria = Categoria.determinarCategoria(participante.getFechaNacimiento());

                // Escribir datos en el archivo.
                pw.println(participante.getDni() + ";" +
                        participante.getNombre() + ";" +
                        edad + ";" +
                        categoria);
            }
            
            pw.println("------------------------------------"); 

            System.out.println("Categorías guardadas en categorias.txt");
        } catch (IOException ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (fw != null) fw.close();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }
    
    //  Metodo para mostrar todas las categorías del archivo
    
    public static void mostrarCategoriasFichero() {
        String nombreArchivo = "categorias.csv";
        File archivo = new File(nombreArchivo);

        // Verificar si el archivo existe
        if (!archivo.exists()) {
            System.out.println("Error: El archivo categorias.csv no existe.");
            return;
        }

        boolean hayCategorias = false;

        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                if (!linea.trim().isEmpty()) { // Verifica que la línea no esté vacía
                    if (!hayCategorias) {  
                        System.out.println("\n LISTA DE CATEGORÍAS ");
                        System.out.println("--------------------------");
                        hayCategorias = true;
                    }
                    System.out.println(linea);
                }
            }

        } catch (IOException ex) {
            System.out.println("Error al leer el archivo de categorías: " + ex.getMessage());
            return;
        }

        // Si no se encontraron categorías, mostrar el mensaje de error
        if (!hayCategorias) {
            System.out.println("Error: No hay categorías registradas en categorias.csv.");
        }
    }
    
    // Metodo para obtener la categoría exacta de ese participante
    public static String cargaCategoriasFichero(String nombre) {
        String categoria = "Sin categoria"; // Valor por defecto

        try (BufferedReader br = new BufferedReader(new FileReader("categorias.csv"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";"); // Separar datos por ";" 
                if (datos.length >= 4 && datos[1].equalsIgnoreCase(nombre)) { //verifica que el Array Datos  contenga los 4 datos y compara datos[1]
                															//con el nombre introducido ignorando las mayusculas y minusculas
                    categoria = datos[3]; // Obtener la categoría (posición 3)
                    break; // Salimos una vez encontrada la categoría
                }
            }
        } catch (IOException e) {
            System.out.println(" Error al leer el archivo de categorías: " + e.getMessage());
        }

        return categoria;
    }
    
    
  //---------Archivos premios--------------
	
    public static void guardarPremioPorCategoria() {
	    try (BufferedWriter writer = new BufferedWriter(new FileWriter("premios.csv"))) { 
	    	
	    	writer.write("------------------------------------\n");
	    	writer.write(" PREMIO POR CATEGORÍA\n");

	    	// Lee la lista de participantes desde un archivo usando un método.
	    	ArrayList<Participante> participantes = lecturaParticipantesFichero();
	    	// Crea ArrayList vacías para almacenar participantes por categoría
	        ArrayList<Participante> infantiles = new ArrayList<>();
	        ArrayList<Participante> juveniles = new ArrayList<>();
	        ArrayList<Participante> adultos = new ArrayList<>();

	     // Recorre la lista de participantes y los clasifica por categoría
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

	        escribirGanadorCategoria(writer, "INFANTIL", infantiles, 300);
	        escribirGanadorCategoria(writer, "JUVENIL", juveniles, 600);
	        escribirGanadorCategoria(writer, "ADULTO", adultos, 900);

	        System.out.println(" Premio por categoría guardado correctamente.");

	    } catch (IOException e) {
	        System.out.println(" Error al escribir en el archivo: " + e.getMessage());
	    }
	}


    private static void escribirGanadorCategoria(BufferedWriter writer, String categoria, ArrayList<Participante> lista, int premioDinero) throws IOException {
    	// Verifica si la lista de participantes de la categoría no está vacía
    	if (!lista.isEmpty()) {
    		// Obtiene el primer participante de la lista que sera el ganadir
            Participante ganador = lista.get(0);
            writer.write(" Categoría " + categoria + ": " + ganador.getNombre() + " (DNI: " + ganador.getDni() + ")\n");
            writer.write(" Premio: " + premioDinero + " euros\n");
        } else {
            writer.write(" No hay participantes en la categoría " + categoria + "\n");
        }
    }

    public static void guardarPremioMayorPeso() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("premios.csv", true))) {
            
        	writer.write("------------------------------------\n");
        	writer.write("\n PREMIO AL MAYOR PESO TOTAL\n");

	    	// Lee la lista de participantes desde un archivo usando un método.
        	ArrayList<Participante> participantes = lecturaParticipantesFichero();
            if (participantes.isEmpty()) {
                writer.write(" No hay participantes registrados.\n");
                return;
            }

            /// Declara variables para almacenar al ganador y el peso máximo
            Participante ganador = null;
            int maxPeso = 0;

            // Recorre la lista de participantes para encontrar al que tiene el mayor peso total de capturas
            for (Participante p : participantes) {
                int pesoTotal = 0;// Variable para almacenar el peso total de las capturas del participante actual
             // Recorre las capturas del participante actual
                for (Captura c : p.getCapturas()) {
                    pesoTotal += c.getGramos();
                }
             // Si el peso total del participante actual es mayor que el máximo registrado, actualiza el máximo y el ganador
                if (pesoTotal > maxPeso) {
                    maxPeso = pesoTotal;
                    ganador = p;
                }
            }

            if (ganador != null) {
                writer.write(" Ganador: " + ganador.getNombre() + " (DNI: " + ganador.getDni() + ")\n");
                writer.write(" Peso total de capturas: " + maxPeso + " gramos\n");
                writer.write(" Premio: 1200 euros\n");
            } else {
                writer.write(" Ningún participante tiene capturas registradas.\n");
            }

            System.out.println(" Premio al mayor peso total guardado en premios.csv");

        } catch (IOException e) {
            System.out.println(" Error al escribir en el archivo: " + e.getMessage());
        }
    }

    public static void guardarPremioPezMasGrande() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("premios.csv", true))) {
           
        	writer.write("------------------------------------\n");
        	writer.write("\n PREMIO AL PEZ MÁS GRANDE\n");
        	
	    	// Lee la lista de participantes desde un archivo usando un método.
            ArrayList<Participante> participantes = ConcursoRepositorio.lecturaParticipantesFichero();
            if (participantes.isEmpty()) {
                writer.write(" No hay participantes registrados.\n");
                return;
            }
            /// Declara variables para almacenar al ganador y el peso máximo

            Captura mejorCaptura = null;
            Participante ganador = null;

            // Recorre la lista de participantes para encontrar la captura con el pez más grande
            for (Participante p : participantes) {
            	// Recorre las capturas del participante actual
            	for (Captura c : p.getCapturas()) {
            		// Si no hay una mejor captura registrada o la captura actual es más grande, 
            		//actualiza la mejor captura y el ganador
            		if (mejorCaptura == null || c.getCm() > mejorCaptura.getCm()) {
                        mejorCaptura = c;
                        ganador = p;
                    }
                }
            }
            
         // Si se encontró un ganador y una mejor captura, escribe los detalles en el archivo

            if (ganador != null && mejorCaptura != null) {
                writer.write(" Ganador: " + ganador.getNombre() + " (DNI: " + ganador.getDni() + ")\n");
                writer.write(" Pez: " + mejorCaptura.getTipoPez() + " - " + mejorCaptura.getCm() + " cm, " + mejorCaptura.getGramos() + " g\n");
                writer.write(" Premio: 1200 euros\n");
            } else {
                writer.write(" Ningún participante tiene capturas registradas.\n");
            }

            System.out.println(" Premio al pez más grande guardado en premios.csv");

        } catch (IOException e) {
            System.out.println(" Error al escribir en el archivo: " + e.getMessage());
        }
    }
    
    
}
