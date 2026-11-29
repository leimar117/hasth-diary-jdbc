package com.hasthdiary.dao;

import com.hasthdiary.config.DatabaseConnection;
import com.hasthdiary.model.Tarea;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * DAO JDBC con operaciones CRUD completas (Insertar, Consultar, Actualizar y Eliminar)
 * sobre la tabla tarea de hasth_diary_db usando PreparedStatement contra inyección SQL.
 */
public class TareaDao {

    private static final String SQL_INSERT =
            "INSERT INTO tarea (id_usuario, id_calendario, id_categoria, id_prioridad, id_estado, " +
            "titulo, descripcion, fecha_programada, hora_inicio, hora_fin) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String SQL_SELECT_BY_USER =
            "SELECT id_tarea, id_usuario, id_calendario, id_categoria, id_prioridad, id_estado, " +
            "titulo, descripcion, fecha_programada, hora_inicio, hora_fin " +
            "FROM tarea WHERE id_usuario = ? ORDER BY fecha_programada ASC";

    private static final String SQL_SELECT_BY_ID =
            "SELECT id_tarea, id_usuario, id_calendario, id_categoria, id_prioridad, id_estado, " +
            "titulo, descripcion, fecha_programada, hora_inicio, hora_fin FROM tarea WHERE id_tarea = ?";

    private static final String SQL_UPDATE =
            "UPDATE tarea SET titulo = ?, descripcion = ?, id_prioridad = ?, id_estado = ?, " +
            "fecha_programada = ? WHERE id_tarea = ?";

    private static final String SQL_DELETE = "DELETE FROM tarea WHERE id_tarea = ?";

    /** CREATE: Inserta una nueva tarea y asigna el ID autogenerado. */
    public int insertar(Tarea tarea) throws SQLException {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, tarea.getIdUsuario());
            ps.setInt(2, tarea.getIdCalendario());
            if (tarea.getIdCategoria() != null) {
                ps.setInt(3, tarea.getIdCategoria());
            } else {
                ps.setNull(3, Types.INTEGER);
            }
            ps.setInt(4, tarea.getIdPrioridad());
            ps.setInt(5, tarea.getIdEstado());
            ps.setString(6, tarea.getTitulo());
            ps.setString(7, tarea.getDescripcion());
            ps.setDate(8, Date.valueOf(tarea.getFechaProgramada()));
            ps.setTime(9, tarea.getHoraInicio() != null ? Time.valueOf(tarea.getHoraInicio()) : null);
            ps.setTime(10, tarea.getHoraFin() != null ? Time.valueOf(tarea.getHoraFin()) : null);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int generatedId = keys.getInt(1);
                    tarea.setIdTarea(generatedId);
                    return generatedId;
                }
            }
        }
        return -1;
    }

    /** READ: Lista todas las tareas de un usuario. */
    public List<Tarea> listarPorUsuario(int idUsuario) throws SQLException {
        List<Tarea> lista = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_BY_USER)) {
            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapRow(rs));
                }
            }
        }
        return lista;
    }

    /** READ: Consulta una tarea puntual por su llave primaria. */
    public Optional<Tarea> buscarPorId(int idTarea) throws SQLException {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_BY_ID)) {
            ps.setInt(1, idTarea);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        }
        return Optional.empty();
    }

    /** UPDATE: Actualiza los campos editables de una tarea existente. */
    public boolean actualizar(Tarea tarea) throws SQLException {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {
            ps.setString(1, tarea.getTitulo());
            ps.setString(2, tarea.getDescripcion());
            ps.setInt(3, tarea.getIdPrioridad());
            ps.setInt(4, tarea.getIdEstado());
            ps.setDate(5, Date.valueOf(tarea.getFechaProgramada()));
            ps.setInt(6, tarea.getIdTarea());
            return ps.executeUpdate() > 0;
        }
    }

    /** DELETE: Elimina una tarea por su ID. */
    public boolean eliminar(int idTarea) throws SQLException {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_DELETE)) {
            ps.setInt(1, idTarea);
            return ps.executeUpdate() > 0;
        }
    }

    private Tarea mapRow(ResultSet rs) throws SQLException {
        Tarea t = new Tarea();
        t.setIdTarea(rs.getInt("id_tarea"));
        t.setIdUsuario(rs.getInt("id_usuario"));
        t.setIdCalendario(rs.getInt("id_calendario"));
        int cat = rs.getInt("id_categoria");
        t.setIdCategoria(rs.wasNull() ? null : cat);
        t.setIdPrioridad(rs.getInt("id_prioridad"));
        t.setIdEstado(rs.getInt("id_estado"));
        t.setTitulo(rs.getString("titulo"));
        t.setDescripcion(rs.getString("descripcion"));
        Date fp = rs.getDate("fecha_programada");
        if (fp != null) t.setFechaProgramada(fp.toLocalDate());
        Time hi = rs.getTime("hora_inicio");
        if (hi != null) t.setHoraInicio(hi.toLocalTime());
        Time hf = rs.getTime("hora_fin");
        if (hf != null) t.setHoraFin(hf.toLocalTime());
        return t;
    }
}
