package com.hasthdiary.app;

import com.hasthdiary.dao.TareaDao;
import com.hasthdiary.model.Tarea;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;

/** Punto de entrada demostrativo del módulo CRUD JDBC de Hasth-Diary. */
public class MainApp {

    public static void main(String[] args) {
        TareaDao tareaDao = new TareaDao();
        try {
            // 1. Insertar
            Tarea nueva = new Tarea(1, 1, 1, 3, 1, "Entregar módulo JDBC GA7",
                    "Pruebas de conexión y operaciones CRUD", LocalDate.of(2026, 11, 28),
                    LocalTime.of(8, 0), LocalTime.of(10, 0));
            int idGenerado = tareaDao.insertar(nueva);
            System.out.println("Tarea creada con ID: " + idGenerado);

            // 2. Consultar
            tareaDao.listarPorUsuario(1).forEach(System.out::println);

            // 3. Actualizar
            nueva.setIdEstado(2);
            System.out.println("Actualizada: " + tareaDao.actualizar(nueva));

            // 4. Eliminar
            System.out.println("Eliminada: " + tareaDao.eliminar(idGenerado));
        } catch (SQLException ex) {
            System.err.println("Error JDBC: " + ex.getMessage());
        }
    }
}
