/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author pauhe
 */
public class Alumnos {

    public static final String SEPARADOR = ",";
    String nombre;
    String apellido;
    int edad;
    String curso;
    String dni;

    public Alumnos(String nombre, String apellido, int edad, String curso, String dni) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.curso = curso;
        this.dni = dni;
    }

    @Override
    public String toString() {

        return nombre + SEPARADOR + apellido + SEPARADOR + edad + SEPARADOR + curso + SEPARADOR + dni;
    }

}
