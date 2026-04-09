package com.auditoria2.dao;

import com.auditoria2.conexion.Conexion;
import com.auditoria2.modelo.Estudiante;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstudianteDAO {

    // INSERTAR
    public void insertar(Estudiante e) {
        try (Connection con = Conexion.getConexion()) {
            String sql = "INSERT INTO estudiantes(nombre, documento, asistencia) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getDocumento());
            ps.setBoolean(3, e.isAsistencia());
            ps.executeUpdate();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    // LISTAR
    public List<Estudiante> listar() {
        List<Estudiante> lista = new ArrayList<>();

        try (Connection con = Conexion.getConexion()) {
            String sql = "SELECT * FROM estudiantes";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                Estudiante e = new Estudiante();
                e.setId(rs.getInt("id"));
                e.setNombre(rs.getString("nombre"));
                e.setDocumento(rs.getString("documento"));
                e.setAsistencia(rs.getBoolean("asistencia"));
                lista.add(e);
            }

        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }

        return lista;
    }

    // ACTUALIZAR
    public void actualizar(Estudiante e) {
        try (Connection con = Conexion.getConexion()) {
            String sql = "UPDATE estudiantes SET nombre=?, documento=?, asistencia=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getDocumento());
            ps.setBoolean(3, e.isAsistencia());
            ps.setInt(4, e.getId());
            ps.executeUpdate();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    // ELIMINAR
    public void eliminar(int id) {
        try (Connection con = Conexion.getConexion()) {
            String sql = "DELETE FROM estudiantes WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }
}