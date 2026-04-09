
package com.auditoria2.main;

import com.auditoria2.dao.EstudianteDAO;
import com.auditoria2.modelo.Estudiante;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        EstudianteDAO dao = new EstudianteDAO();

        // INSERTAR
        Estudiante e1 = new Estudiante("Andres", "12345", true);
        dao.insertar(e1);

        // CONSULTAR
        System.out.println("Lista de estudiantes:");
        List<Estudiante> lista = dao.listar();

        for (Estudiante e : lista) {
            System.out.println(e.getId() + " - " + e.getNombre());
        }

        // ACTUALIZAR (usa el primer registro si existe)
        if (!lista.isEmpty()) {
            Estudiante estudianteActualizar = lista.get(0);
            estudianteActualizar.setNombre("Andres Actualizado");
            dao.actualizar(estudianteActualizar);

            // ELIMINAR
            dao.eliminar(estudianteActualizar.getId());
        } else {
            System.out.println("No hay registros para actualizar o eliminar");
        }
    }
}