/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author pauhe
 */
public class RegistroCursos {

    private static List<Curso> cursos= new ArrayList<Curso>();

    public static List<Curso> verCursos() {
        return cursos;
    }

    public static void crearCurso(Curso curso) {
        cursos.add(curso);
    }

    public static void eliminarCurso(Curso curso) {

        for (int c = 0; c < cursos.size(); c++) {

            if (cursos.get(c).getNombre().equals(curso.getNombre())) {
                cursos.remove(c);
            }

        }

    }

    public static Curso abrirCurso(Curso curso) {

        for (int c = 0; c < cursos.size(); c++) {

            if (cursos.get(c).getNombre().equals(curso.getNombre())) {
                return cursos.get(c);
            }

        }
        return null;
    }

    public static int mostrarNumeroAlumnos() {
        int countalumnos = 0;

        for (int c = 0; c < cursos.size(); c++) {
            Curso curso = cursos.get(c);
            List<Alumnos> alumnos = curso.getAlumnos();
            countalumnos += alumnos.size();

        }
       return(countalumnos);
    }


}
