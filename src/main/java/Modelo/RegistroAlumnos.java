/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Modelo;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 *
 * @author pauhe
 */
public class RegistroAlumnos {

    public static final int OPCION_AGREGAR_ALUMNOS = 1;
    public static final int OPCION_MOSTRAR_ALUMNOS = 2;
    public static final int OPCION_ELIMINAR_ALUMNOS = 3;
    public static final int OPCION_BUSCAR_ALUMNOS = 4;
    public static final int OPCION_SALIR = 5;
    public static final int INDICE_DNI = 4;
    public static final String RUTA_FICHERO = "C:\\Users\\pauhe\\OneDrive\\Escritorio\\registroalumnos.txt";

    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        // TODO code application logic here
        int opcionSeleccionada = 0;

        while (opcionSeleccionada != OPCION_SALIR) {
            mostraropciones();

            opcionSeleccionada = scanner.nextInt();

            switch (opcionSeleccionada) {
                case OPCION_AGREGAR_ALUMNOS:
                    agregarAlumno(scanner);
                    break;
                case OPCION_MOSTRAR_ALUMNOS:
                    mostrarAlumno();
                    break;

                case OPCION_BUSCAR_ALUMNOS:
                    buscarAlumno(scanner.next());
                    break;
                case OPCION_ELIMINAR_ALUMNOS:
                    eliminarAlumno(scanner.next());
                    break;
            }
        }

    }

    public static void mostraropciones() {

        System.out.println("Elige tu opción: ");

        System.out.println("1.Agregar Alumno: ");

        System.out.println("2.Mostrar Alumno:");

        System.out.println("3.Eliminar Alumno:");

        System.out.println("4.Buscar Alumno:");

        System.out.println("5.Salir");

    }

    public static void agregarAlumno(Scanner scanner) throws IOException {
       
        System.out.println("Introduce tus datos: ");

        System.out.println("Introduce tu nombre: ");
        String nombre = scanner.next();
        System.out.println("Introduce tus apellidos: ");
        String apellido = scanner.next();
        System.out.println("Introduce tu edad: ");
        int edad = scanner.nextInt();
        System.out.println("Introduce tus cursos: ");
        String curso = scanner.next();
        System.out.println("Introduce tus dni: ");
        String dni = scanner.next();
        
         Alumnos alumno = new Alumnos(nombre, apellido, edad, curso, dni);
        agregarAlumno(alumno);
    }
    
    public static void agregarAlumno(Alumnos alumno) throws IOException {
       
        System.out.println(alumno);
        FileWriter fichero = new FileWriter(RUTA_FICHERO, true);
        fichero.write(alumno.toString() + "\n");
        fichero.close();
    }

    public static void mostrarAlumno() throws FileNotFoundException, IOException {

        FileReader fichero = new FileReader(RUTA_FICHERO);
        BufferedReader br = new BufferedReader(fichero);
        String linea;
        while ((linea = br.readLine()) != null) {
            System.out.println(linea);
        }
        br.close();
        fichero.close();
    }

    public static void eliminarAlumno(String dni) throws FileNotFoundException, IOException {
        ArrayList<String> alumnos = new ArrayList<>();

        FileReader fichero = new FileReader(RUTA_FICHERO);
        //For each para buscar alumnos
        BufferedReader br = new BufferedReader(fichero);
        String linea;
        while ((linea = br.readLine()) != null) {
            String[] datos = linea.split(Alumnos.SEPARADOR);

            if (!datos[INDICE_DNI].equalsIgnoreCase(dni)) {
                alumnos.add(linea);
            }

        }

        br.close();
        fichero.close();
        // para guardar alumnos
        FileWriter ficheroescritura = new FileWriter(RUTA_FICHERO, false);
        for (String a : alumnos) {
            ficheroescritura.write(a);
        }

        ficheroescritura.close();
    }

    public static void buscarAlumno(String dni) {

        FileReader fichero = null;
          BufferedReader br = null;
        try {
            fichero = new FileReader(RUTA_FICHERO);
           br = new BufferedReader(fichero);
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(Alumnos.SEPARADOR);

                if (datos[INDICE_DNI].equalsIgnoreCase(dni)) {
                    System.out.println(linea);
                }

            }

            br.close();
            fichero.close();
        } catch (FileNotFoundException ex) {
         System.getLogger(RegistroAlumnos.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (IOException ex) {
            System.getLogger(RegistroAlumnos.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }finally{
            if(br !=null){
                try {
                    br.close();
                } catch (IOException ex) {
                    System.getLogger(RegistroAlumnos.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }
            }
        if(fichero !=null){
            try {
                fichero.close();
            } catch (IOException ex) {
                System.getLogger(RegistroAlumnos.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
        }

    }
}
